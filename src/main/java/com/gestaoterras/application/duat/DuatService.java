package com.gestaoterras.application.duat;

import com.gestaoterras.application.common.Actor;
import com.gestaoterras.domain.audit.AuditAction;
import com.gestaoterras.domain.audit.AuditEntry;
import com.gestaoterras.domain.audit.AuditEntryRepository;
import com.gestaoterras.domain.blockchain.BlockchainCommand;
import com.gestaoterras.domain.blockchain.BlockchainPort;
import com.gestaoterras.domain.citizen.Citizen;
import com.gestaoterras.domain.citizen.CitizenRepository;
import com.gestaoterras.domain.duat.*;
import com.gestaoterras.domain.exception.CitizenNotFoundException;
import com.gestaoterras.domain.exception.DuatNotFoundException;
import com.gestaoterras.domain.exception.ForbiddenOperationException;
import com.gestaoterras.domain.exception.UnauthorizedStateChangeException;
import com.gestaoterras.domain.exception.UniqueFieldConflictException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class DuatService {

    private final DuatRepository duatRepository;
    private final CitizenRepository citizenRepository;
    private final AuditEntryRepository auditEntryRepository;
    private final BlockchainPort blockchainPort;
    private final DuatStateMachine duatStateMachine;

    @PreAuthorize("hasAnyRole('TECNICO','SUPER_ADMIN')")
    public Duat submit(SubmitDuatCommand command, Actor actor) {
        Citizen citizen = loadCitizen(command.citizenId());
        ensureDuatNumberAvailable(command.duatNumber(), null);
        Duat duat = Duat.submit(
                command.duatNumber(),
                citizen,
                command.province(),
                command.district(),
                command.neighborhood(),
                command.block(),
                command.landPlotNumber(),
                command.area(),
                command.coordinates(),
                actor.id()
        );
        Duat saved = duatRepository.save(duat);
        record(saved, actor, AuditAction.SUBMIT, null, saved.getStatus(), "DUAT submetido", true);
        log.info("DUAT {} submitted by actor {} with status {}", saved.getId(), actor.id(), saved.getStatus());
        return saved;
    }

    @PreAuthorize("hasAnyRole('TECNICO','SUPER_ADMIN')")
    public Duat update(UUID duatId, UpdateDuatCommand command, Actor actor) {
        Duat duat = loadDuat(duatId);
        Citizen citizen = loadCitizen(command.citizenId());
        validateUpdatePermission(duat, actor);
        DuatStatus previousStatus = duat.getStatus();
        boolean ownerChanged = duat.hasCitizenChanged(command.citizenId());
        duat.updateDetails(
                citizen,
                command.province(),
                command.district(),
                command.neighborhood(),
                command.block(),
                command.landPlotNumber(),
                command.area(),
                command.coordinates()
        );

        DuatStatus newStatus = previousStatus;
        if (previousStatus == DuatStatus.PENDENTE_DE_CORRECCAO) {
            newStatus = duatStateMachine.transition(previousStatus, DuatAction.RESUBMIT);
            duat.changeStatus(newStatus);
        } else if (ownerChanged && duatStateMachine.canTransition(previousStatus, DuatAction.OWNER_CHANGE)) {
            newStatus = duatStateMachine.transition(previousStatus, DuatAction.OWNER_CHANGE);
            duat.changeStatus(newStatus);
        }

        Duat saved = duatRepository.save(duat);
        record(saved, actor, AuditAction.UPDATE, previousStatus, newStatus, "DUAT actualizado", true);
        log.info("DUAT {} updated by actor {} from {} to {}", saved.getId(), actor.id(), previousStatus, newStatus);
        return saved;
    }

    @PreAuthorize("hasAnyRole('SUPERVISOR','SUPER_ADMIN')")
    public Duat startAnalysis(UUID duatId, ChangeDuatStateCommand command, Actor actor) {
        return changeState(duatId, actor, DuatAction.START_ANALYSIS, AuditAction.START_ANALYSIS, command.details(), false);
    }

    @PreAuthorize("hasAnyRole('SUPERVISOR','SUPER_ADMIN')")
    public Duat approve(UUID duatId, ChangeDuatStateCommand command, Actor actor) {
        return changeState(duatId, actor, DuatAction.APPROVE, AuditAction.APPROVE, command.details(), true);
    }

    @PreAuthorize("hasAnyRole('SUPERVISOR','SUPER_ADMIN')")
    public Duat reject(UUID duatId, ChangeDuatStateCommand command, Actor actor) {
        return changeState(duatId, actor, DuatAction.REJECT, AuditAction.REJECT, command.details(), true);
    }

    @PreAuthorize("hasAnyRole('SUPERVISOR','SUPER_ADMIN')")
    public Duat requestCorrection(UUID duatId, ChangeDuatStateCommand command, Actor actor) {
        return changeState(duatId, actor, DuatAction.REQUEST_CORRECTION, AuditAction.REQUEST_CORRECTION, command.details(), true);
    }

    @PreAuthorize("hasAnyRole('SUPERVISOR','SUPER_ADMIN')")
    public Duat finalizeProcess(UUID duatId, ChangeDuatStateCommand command, Actor actor) {
        return changeState(duatId, actor, DuatAction.FINALIZE, AuditAction.FINALIZE, command.details(), true);
    }

    @Transactional(readOnly = true)
    public Duat getById(UUID duatId) {
        return loadDuat(duatId);
    }

    @Transactional(readOnly = true)
    public Page<Duat> search(DuatSearchCriteria criteria) {
        log.debug("Searching DUAT records with filters ownerName={}, duatNumber={}, citizenId={}, status={}, publicOnly={}", criteria.ownerName(), criteria.duatNumber(), criteria.citizenId(), criteria.status(), criteria.publicOnly());
        return duatRepository.search(criteria);
    }

    @Transactional(readOnly = true)
    public List<AuditEntry> history(UUID duatId) {
        loadDuat(duatId);
        return auditEntryRepository.findByDuatId(duatId);
    }

    @Transactional(readOnly = true)
    public List<Duat> findByStatus(DuatStatus status) {
        return duatRepository.findByStatus(status);
    }

    @Transactional(readOnly = true)
    public boolean isDuatNumberAvailable(String duatNumber, UUID excludeId) {
        return excludeId == null
                ? !duatRepository.existsByDuatNumber(duatNumber)
                : !duatRepository.existsByDuatNumberAndIdNot(duatNumber, excludeId);
    }

    private void ensureDuatNumberAvailable(String duatNumber, UUID excludeId) {
        if (!isDuatNumberAvailable(duatNumber, excludeId)) {
            throw new UniqueFieldConflictException("duatNumber", duatNumber);
        }
    }

    private Duat changeState(UUID duatId,
                             Actor actor,
                             DuatAction action,
                             AuditAction auditAction,
                             String details,
                             boolean recordOnBlockchain) {
        Duat duat = loadDuat(duatId);
        DuatStatus previousStatus = duat.getStatus();
        DuatStatus newStatus = duatStateMachine.transition(previousStatus, action);
        duat.changeStatus(newStatus);
        Duat saved = duatRepository.save(duat);
        record(saved, actor, auditAction, previousStatus, newStatus, details, recordOnBlockchain);
        log.info("DUAT {} transitioned by actor {} from {} to {} through {}", saved.getId(), actor.id(), previousStatus, newStatus, action);
        return saved;
    }

    private void validateUpdatePermission(Duat duat, Actor actor) {
        if (actor.isSuperAdmin()) {
            return;
        }
        if (!actor.isTecnico()) {
            throw new UnauthorizedStateChangeException("Only TECNICO or SUPER_ADMIN can update DUAT data");
        }
        if (!duat.isOwnedBy(actor.id())) {
            throw new ForbiddenOperationException("TECNICO can only update their own DUAT processes");
        }
        if (duat.getStatus() != DuatStatus.SUBMETIDO && duat.getStatus() != DuatStatus.PENDENTE_DE_CORRECCAO) {
            throw new UnauthorizedStateChangeException("DUAT can only be updated while SUBMETIDO or PENDENTE_DE_CORRECCAO");
        }
    }

    private void record(Duat duat,
                        Actor actor,
                        AuditAction action,
                        DuatStatus previousState,
                        DuatStatus newState,
                        String details,
                        boolean recordOnBlockchain) {
        auditEntryRepository.save(AuditEntry.create(duat.getId(), actor.id(), action, previousState, newState, details));
        if (recordOnBlockchain) {
            blockchainPort.append(BlockchainCommand.create(action.name(), duat.getId(), actor.id()));
        }
    }

    private Duat loadDuat(UUID duatId) {
        return duatRepository.findById(duatId).orElseThrow(() -> new DuatNotFoundException(duatId));
    }

    private Citizen loadCitizen(UUID citizenId) {
        return citizenRepository.findById(citizenId).orElseThrow(() -> new CitizenNotFoundException(citizenId));
    }
}

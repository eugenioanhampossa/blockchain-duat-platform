package com.gestaoterras.application.citizen;

import com.gestaoterras.domain.citizen.Citizen;
import com.gestaoterras.domain.citizen.CitizenRepository;
import com.gestaoterras.domain.citizen.CitizenSearchCriteria;
import com.gestaoterras.domain.exception.CitizenNotFoundException;
import com.gestaoterras.domain.exception.UniqueFieldConflictException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class CitizenService {

    private final CitizenRepository citizenRepository;

    @PreAuthorize("hasAnyRole('TECNICO','SUPERVISOR','SUPER_ADMIN')")
    public Citizen create(CreateCitizenCommand command) {
        ensureUniqueFields(command.nuit(), command.identityCard(), null);
        Citizen citizen = citizenRepository.save(Citizen.create(command.fullName(), command.nuit(), command.identityCard()));
        log.info("Citizen {} created with nuit {}", citizen.getId(), citizen.getNuit());
        return citizen;
    }

    @PreAuthorize("hasAnyRole('TECNICO','SUPERVISOR','SUPER_ADMIN')")
    public Citizen update(UUID citizenId, UpdateCitizenCommand command) {
        Citizen citizen = getById(citizenId);
        ensureUniqueFields(command.nuit(), command.identityCard(), citizenId);
        citizen.updateDetails(command.fullName(), command.nuit(), command.identityCard());
        Citizen saved = citizenRepository.save(citizen);
        log.info("Citizen {} updated", saved.getId());
        return saved;
    }

    @Transactional(readOnly = true)
    @PreAuthorize("hasAnyRole('TECNICO','SUPERVISOR','SUPER_ADMIN')")
    public Citizen getById(UUID citizenId) {
        return citizenRepository.findById(citizenId).orElseThrow(() -> new CitizenNotFoundException(citizenId));
    }

    @Transactional(readOnly = true)
    @PreAuthorize("hasAnyRole('TECNICO','SUPERVISOR','SUPER_ADMIN')")
    public Page<Citizen> search(CitizenSearchCriteria criteria) {
        log.debug("Searching citizens with fullName={} nuit={} identityCard={}", criteria.fullName(), criteria.nuit(), criteria.identityCard());
        return citizenRepository.search(criteria);
    }

    @Transactional(readOnly = true)
    @PreAuthorize("hasAnyRole('TECNICO','SUPERVISOR','SUPER_ADMIN')")
    public boolean isNuitAvailable(String nuit, UUID excludeId) {
        return excludeId == null
                ? !citizenRepository.existsByNuit(nuit)
                : !citizenRepository.existsByNuitAndIdNot(nuit, excludeId);
    }

    @Transactional(readOnly = true)
    @PreAuthorize("hasAnyRole('TECNICO','SUPERVISOR','SUPER_ADMIN')")
    public boolean isIdentityCardAvailable(String identityCard, UUID excludeId) {
        return excludeId == null
                ? !citizenRepository.existsByIdentityCard(identityCard)
                : !citizenRepository.existsByIdentityCardAndIdNot(identityCard, excludeId);
    }

    private void ensureUniqueFields(String nuit, String identityCard, UUID excludeId) {
        if (!isNuitAvailable(nuit, excludeId)) {
            throw new UniqueFieldConflictException("nuit", nuit);
        }
        if (!isIdentityCardAvailable(identityCard, excludeId)) {
            throw new UniqueFieldConflictException("identityCard", identityCard);
        }
    }
}

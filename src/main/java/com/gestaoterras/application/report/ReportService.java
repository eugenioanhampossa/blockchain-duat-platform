package com.gestaoterras.application.report;

import com.gestaoterras.domain.audit.AuditEntry;
import com.gestaoterras.domain.audit.AuditEntryRepository;
import com.gestaoterras.domain.duat.Duat;
import com.gestaoterras.domain.duat.DuatRepository;
import com.gestaoterras.domain.duat.DuatStatus;
import com.gestaoterras.domain.exception.DuatNotFoundException;
import com.gestaoterras.domain.report.ActivityReportRow;
import com.gestaoterras.domain.report.DuatReportRow;
import com.gestaoterras.domain.report.ReportContent;
import com.gestaoterras.domain.report.ReportFormat;
import com.gestaoterras.domain.report.ReportGeneratorPort;
import com.gestaoterras.domain.report.ReportType;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class ReportService {

    private final DuatRepository duatRepository;
    private final AuditEntryRepository auditEntryRepository;
    private final Map<ReportFormat, ReportGeneratorPort> generators;

    public ReportService(DuatRepository duatRepository,
                         AuditEntryRepository auditEntryRepository,
                         List<ReportGeneratorPort> reportGenerators) {
        this.duatRepository = duatRepository;
        this.auditEntryRepository = auditEntryRepository;
        this.generators = new EnumMap<>(ReportFormat.class);
        reportGenerators.forEach(generator -> this.generators.put(generator.format(), generator));
    }

    @PreAuthorize("hasAnyRole('SUPERVISOR','SUPER_ADMIN')")
    public ReportContent generate(ReportType reportType, ReportFormat format, UUID duatId) {
        ReportGeneratorPort generator = generators.get(format);
        if (generator == null) {
            throw new IllegalArgumentException("Unsupported report format: " + format);
        }

        return switch (reportType) {
            case APPROVED -> generator.generate(reportType, mapDuatRows(List.of(DuatStatus.APROVADO, DuatStatus.FINALIZADO)));
            case REJECTED -> generator.generate(reportType, mapDuatRows(List.of(DuatStatus.REJEITADO)));
            case PENDING -> generator.generate(reportType, mapDuatRows(List.of(DuatStatus.SUBMETIDO, DuatStatus.EM_ANALISE, DuatStatus.PENDENTE_DE_CORRECCAO, DuatStatus.ACTUALIZADO)));
            case ACTIVITY_HISTORY -> generator.generate(reportType, mapActivityRows(duatId));
        };
    }

    private List<DuatReportRow> mapDuatRows(List<DuatStatus> statuses) {
        return statuses.stream()
                .flatMap(status -> duatRepository.findByStatus(status).stream())
                .map(this::toDuatReportRow)
                .toList();
    }

    private List<ActivityReportRow> mapActivityRows(UUID duatId) {
        List<AuditEntry> entries = duatId == null ? auditEntryRepository.findAll() : auditEntryRepository.findByDuatId(duatId);
        return entries.stream()
                .map(entry -> {
                    Duat duat = duatRepository.findById(entry.getDuatId()).orElseThrow(() -> new DuatNotFoundException(entry.getDuatId()));
                    return new ActivityReportRow(
                            duat.getNumeroDuat(),
                            entry.getAction().name(),
                            entry.getPreviousState() == null ? null : entry.getPreviousState().name(),
                            entry.getNewState() == null ? null : entry.getNewState().name(),
                            entry.getActorId().toString(),
                            entry.getDetails(),
                            entry.getTimestamp()
                    );
                })
                .toList();
    }

    private DuatReportRow toDuatReportRow(Duat duat) {
        return new DuatReportRow(
                duat.getNumeroDuat(),
                duat.getNomeTitular(),
                duat.getProvincia(),
                duat.getDistrito(),
                duat.getBairro(),
                duat.getNumeroTerreno(),
                duat.getArea(),
                duat.getStatus().name(),
                duat.getCreatedAt(),
                duat.getUpdatedAt()
        );
    }
}


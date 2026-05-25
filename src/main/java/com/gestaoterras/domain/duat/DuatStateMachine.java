package com.gestaoterras.domain.duat;

import com.gestaoterras.domain.exception.InvalidStateTransitionException;

import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Map;

public class DuatStateMachine {

    private final Map<DuatStatus, Map<DuatAction, DuatStatus>> transitions = new EnumMap<>(DuatStatus.class);

    public DuatStateMachine() {
        register(DuatStatus.SUBMETIDO, DuatAction.START_ANALYSIS, DuatStatus.EM_ANALISE);
        register(DuatStatus.SUBMETIDO, DuatAction.APPROVE, DuatStatus.APROVADO);
        register(DuatStatus.SUBMETIDO, DuatAction.REJECT, DuatStatus.REJEITADO);
        register(DuatStatus.SUBMETIDO, DuatAction.REQUEST_CORRECTION, DuatStatus.PENDENTE_DE_CORRECCAO);

        register(DuatStatus.EM_ANALISE, DuatAction.APPROVE, DuatStatus.APROVADO);
        register(DuatStatus.EM_ANALISE, DuatAction.REJECT, DuatStatus.REJEITADO);
        register(DuatStatus.EM_ANALISE, DuatAction.REQUEST_CORRECTION, DuatStatus.PENDENTE_DE_CORRECCAO);

        register(DuatStatus.PENDENTE_DE_CORRECCAO, DuatAction.RESUBMIT, DuatStatus.SUBMETIDO);
        register(DuatStatus.PENDENTE_DE_CORRECCAO, DuatAction.REJECT, DuatStatus.REJEITADO);

        register(DuatStatus.APROVADO, DuatAction.OWNER_CHANGE, DuatStatus.ACTUALIZADO);
        register(DuatStatus.APROVADO, DuatAction.FINALIZE, DuatStatus.FINALIZADO);

        register(DuatStatus.FINALIZADO, DuatAction.OWNER_CHANGE, DuatStatus.ACTUALIZADO);

        register(DuatStatus.ACTUALIZADO, DuatAction.FINALIZE, DuatStatus.FINALIZADO);
    }

    public DuatStatus transition(DuatStatus currentStatus, DuatAction action) {
        Map<DuatAction, DuatStatus> actionMap = transitions.getOrDefault(currentStatus, Map.of());
        DuatStatus nextStatus = actionMap.get(action);
        if (nextStatus == null) {
            throw new InvalidStateTransitionException(currentStatus, action);
        }
        return nextStatus;
    }

    public boolean canTransition(DuatStatus currentStatus, DuatAction action) {
        return transitions.getOrDefault(currentStatus, Map.of()).containsKey(action);
    }

    public EnumSet<DuatAction> allowedActions(DuatStatus currentStatus) {
        return transitions.containsKey(currentStatus)
                ? EnumSet.copyOf(transitions.get(currentStatus).keySet())
                : EnumSet.noneOf(DuatAction.class);
    }

    private void register(DuatStatus source, DuatAction action, DuatStatus target) {
        transitions.computeIfAbsent(source, ignored -> new EnumMap<>(DuatAction.class)).put(action, target);
    }
}


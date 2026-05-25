package com.gestaoterras.domain.duat;

import com.gestaoterras.domain.exception.InvalidStateTransitionException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DuatStateMachineTest {

    private final DuatStateMachine stateMachine = new DuatStateMachine();

    @Test
    void shouldAllowApprovalFromSubmitted() {
        assertEquals(DuatStatus.APROVADO, stateMachine.transition(DuatStatus.SUBMETIDO, DuatAction.APPROVE));
    }

    @Test
    void shouldAllowResubmissionFromPendingCorrection() {
        assertEquals(DuatStatus.SUBMETIDO, stateMachine.transition(DuatStatus.PENDENTE_DE_CORRECCAO, DuatAction.RESUBMIT));
    }

    @Test
    void shouldAllowOwnerChangeAfterFinalization() {
        assertEquals(DuatStatus.ACTUALIZADO, stateMachine.transition(DuatStatus.FINALIZADO, DuatAction.OWNER_CHANGE));
    }

    @Test
    void shouldRejectInvalidTransition() {
        assertThrows(InvalidStateTransitionException.class,
                () -> stateMachine.transition(DuatStatus.REJEITADO, DuatAction.APPROVE));
    }

    @Test
    void shouldExposeAllowedActions() {
        assertTrue(stateMachine.allowedActions(DuatStatus.SUBMETIDO).contains(DuatAction.REQUEST_CORRECTION));
    }
}


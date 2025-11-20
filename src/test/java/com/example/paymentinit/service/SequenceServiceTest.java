package com.example.paymentinit.service;

import com.example.paymentinit.repository.SequenceRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InOrder;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SequenceServiceTest {

    @Mock
    private SequenceRepository repo;

    @InjectMocks
    private SequenceService service;

    @Test
    void testNextVal_returnsSequenceInOrder() {
        // GIVEN
        String seqName = "payment_order_seq";

        // Simulamos que después de incrementar, el valor actual es 10
        when(repo.getValue(seqName)).thenReturn(10L);

        // WHEN
        Long result = service.nextVal(seqName);

        // THEN
        assertEquals(10L, result, "Debe retornar el valor actual de la secuencia");

        // Verificar orden: primero increment, luego getValue
        InOrder inOrder = inOrder(repo);
        inOrder.verify(repo).increment(seqName);
        inOrder.verify(repo).getValue(seqName);

        verifyNoMoreInteractions(repo);
    }

    @Test
    void testNextVal_withDifferentSequence() {
        // GIVEN
        String seqName = "custom_seq";

        when(repo.getValue(seqName)).thenReturn(42L);

        // WHEN
        Long result = service.nextVal(seqName);

        // THEN
        assertEquals(42L, result);

        InOrder inOrder = inOrder(repo);
        inOrder.verify(repo).increment(seqName);
        inOrder.verify(repo).getValue(seqName);
    }
}

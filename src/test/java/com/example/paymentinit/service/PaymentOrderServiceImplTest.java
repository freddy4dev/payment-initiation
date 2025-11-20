package com.example.paymentinit.service;

import com.example.paymentinit.domain.PaymentOrderEntity;
import com.example.paymentinit.domain.PaymentOrderRepository;
import com.example.paymentinit.openapi.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PaymentOrderServiceImplTest {

    private SequenceService sequenceService;
    private PaymentOrderRepository repository;
    private PaymentOrderServiceImpl service;

    @BeforeEach
    void setUp() {
        sequenceService = mock(SequenceService.class);
        repository = mock(PaymentOrderRepository.class);
        service = new PaymentOrderServiceImpl(sequenceService, repository);
    }

    @Test
    void testCreatePaymentOrder() {
        // GIVEN
        when(sequenceService.nextVal("payment_order_seq")).thenReturn(1L);

        PaymentOrderRequest request = new PaymentOrderRequest();
        request.setExternalReference("EXT123");
        request.setDebtorAccount(new AccountRef().iban("DEBTOR_IBAN"));
        request.setCreditorAccount(new AccountRef().iban("CREDITOR_IBAN"));
        request.setInstructedAmount(new Amount().amount(100.50).currency("EUR"));
        request.setRequestedExecutionDate(LocalDate.of(2025, 1, 10));

        ArgumentCaptor<PaymentOrderEntity> captor = ArgumentCaptor.forClass(PaymentOrderEntity.class);

        // WHEN
        PaymentOrderResponse response = service.createPaymentOrder(request);

        // THEN
        verify(repository).save(captor.capture());
        PaymentOrderEntity saved = captor.getValue();

        assertEquals("PO-0001", saved.getPaymentOrderId());
        assertEquals("EXT123", saved.getExternalReference());
        assertEquals("DEBTOR_IBAN", saved.getDebtorIban());
        assertEquals("CREDITOR_IBAN", saved.getCreditorIban());
        assertEquals(100.50, saved.getAmount());
        assertEquals("EUR", saved.getCurrency());
        assertEquals("ACCEPTED", saved.getStatus());
        assertEquals(LocalDate.of(2025, 1, 10), saved.getRequestedExecutionDate());

        assertEquals("PO-0001", response.getPaymentOrderId());
        assertEquals("ACCEPTED", response.getStatus());
    }

    @Test
    void testFindPaymentOrder() {
        // GIVEN
        PaymentOrderEntity entity = new PaymentOrderEntity();
        entity.setPaymentOrderId("PO-0005");
        entity.setExternalReference("EXT999");
        entity.setDebtorIban("DEBTOR5");
        entity.setCreditorIban("CREDITOR5");
        entity.setAmount(200.0);
        entity.setCurrency("USD");
        entity.setStatus("ACCEPTED");
        entity.setRequestedExecutionDate(LocalDate.of(2026, 5, 20));

        when(repository.findByPaymentOrderId("PO-0005")).thenReturn(Optional.of(entity));

        // WHEN
        Optional<PaymentOrderDetails> result = service.findPaymentOrder("PO-0005");

        // THEN
        assertTrue(result.isPresent());
        PaymentOrderDetails details = result.get();

        assertEquals("PO-0005", details.getPaymentOrderId());
        assertEquals("EXT999", details.getExternalReference());
        assertEquals("DEBTOR5", details.getDebtorAccount().getIban());
        assertEquals("CREDITOR5", details.getCreditorAccount().getIban());
        assertEquals(200.0, details.getInstructedAmount().getAmount());
        assertEquals("USD", details.getInstructedAmount().getCurrency());
        assertEquals(LocalDate.of(2026, 5, 20), details.getRequestedExecutionDate());
        assertEquals("ACCEPTED", details.getStatus());
    }

    @Test
    void testFindPaymentOrderStatus() {
        // GIVEN
        PaymentOrderEntity entity = new PaymentOrderEntity();
        entity.setPaymentOrderId("PO-0033");
        entity.setStatus("ACCEPTED");

        when(repository.findByPaymentOrderId("PO-0033"))
                .thenReturn(Optional.of(entity));

        // WHEN
        Optional<PaymentOrderStatusResponse> result =
                service.findPaymentOrderStatus("PO-0033");

        // THEN
        assertTrue(result.isPresent());
        assertEquals("PO-0033", result.get().getPaymentOrderId());
        assertEquals("ACCEPTED", result.get().getStatus());
    }
}

package com.example.paymentinit.service;

import com.example.paymentinit.domain.PaymentOrderEntity;
import com.example.paymentinit.domain.PaymentOrderRepository;
import com.example.paymentinit.openapi.model.*;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PaymentOrderServiceImpl implements PaymentOrderService {

    private final SequenceService sequenceService;

    private final PaymentOrderRepository repository;

    public PaymentOrderServiceImpl(SequenceService sequenceService, PaymentOrderRepository repository) {
        this.sequenceService = sequenceService;
        this.repository = repository;
    }

    public PaymentOrderResponse createPaymentOrder(PaymentOrderRequest request) {
        Long nextId = sequenceService.nextVal("payment_order_seq");
        String formattedId = String.format("PO-%04d", nextId);

        PaymentOrderEntity entity = getPaymentOrderEntity(request, formattedId);

        repository.save(entity);

        PaymentOrderResponse response = new PaymentOrderResponse();
        response.setPaymentOrderId(entity.getPaymentOrderId());
        response.setStatus(entity.getStatus());
        return response;
    }

    private static PaymentOrderEntity getPaymentOrderEntity(PaymentOrderRequest request, String formattedId) {
        PaymentOrderEntity entity = new PaymentOrderEntity();
        entity.setPaymentOrderId(formattedId);
        entity.setExternalReference(request.getExternalReference());
        entity.setDebtorIban(request.getDebtorAccount().getIban());
        entity.setCreditorIban(request.getCreditorAccount().getIban());
        Amount amount = request.getInstructedAmount();
        entity.setAmount(amount.getAmount());
        entity.setCurrency(amount.getCurrency());
        entity.setStatus("ACCEPTED");
        entity.setRequestedExecutionDate(request.getRequestedExecutionDate());
        return entity;
    }

    public Optional<PaymentOrderDetails> findPaymentOrder(String id) {
        return repository.findByPaymentOrderId(id)
                .map(entity -> {
                    PaymentOrderDetails details = new PaymentOrderDetails();
                    details.setPaymentOrderId(entity.getPaymentOrderId());
                    details.setExternalReference(entity.getExternalReference());
                    details.setDebtorAccount(new com.example.paymentinit.openapi.model.AccountRef().iban(entity.getDebtorIban()));
                    details.setCreditorAccount(new com.example.paymentinit.openapi.model.AccountRef().iban(entity.getCreditorIban()));
                    details.setInstructedAmount(new Amount().amount(entity.getAmount()).currency(entity.getCurrency()));
                    details.setRequestedExecutionDate(entity.getRequestedExecutionDate());
                    details.setStatus(entity.getStatus());
                    return details;
                });
    }

    public Optional<PaymentOrderStatusResponse> findPaymentOrderStatus(String id) {
        return repository.findByPaymentOrderId(id)
                .map(entity -> {
                    PaymentOrderStatusResponse status = new PaymentOrderStatusResponse();
                    status.setPaymentOrderId(entity.getPaymentOrderId());
                    status.setStatus(entity.getStatus());
                    return status;
                });
    }
}

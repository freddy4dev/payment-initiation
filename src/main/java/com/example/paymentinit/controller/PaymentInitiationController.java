package com.example.paymentinit.controller;

import com.example.paymentinit.openapi.api.DefaultApi;
import com.example.paymentinit.openapi.model.*;
import com.example.paymentinit.service.PaymentOrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

import java.util.Optional;

@RestController
public class PaymentInitiationController implements DefaultApi {

    private final PaymentOrderService service;

    public PaymentInitiationController(PaymentOrderService service) {
        this.service = service;
    }

    @Override
    public ResponseEntity<PaymentOrderResponse> submitPaymentOrder(@Valid PaymentOrderRequest paymentOrderRequest) {
        PaymentOrderResponse response = service.createPaymentOrder(paymentOrderRequest);
        return ResponseEntity.status(201).body(response);
    }

    @Override
    public ResponseEntity<PaymentOrderDetails> getPaymentOrder(String id) {
        Optional<PaymentOrderDetails> details = service.findPaymentOrder(id);
        return details.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(404).body(null));
    }

    @Override
    public ResponseEntity<PaymentOrderStatusResponse> getPaymentOrderStatus(String id) {
        Optional<PaymentOrderStatusResponse> status = service.findPaymentOrderStatus(id);
        return status.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(404).body(null));
    }
}

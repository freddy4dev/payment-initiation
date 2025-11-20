package com.example.paymentinit.service;

import com.example.paymentinit.openapi.model.*;

import java.util.Optional;

public interface PaymentOrderService {
    PaymentOrderResponse createPaymentOrder(PaymentOrderRequest request);
    Optional<com.example.paymentinit.openapi.model.PaymentOrderDetails> findPaymentOrder(String id);
    Optional<com.example.paymentinit.openapi.model.PaymentOrderStatusResponse> findPaymentOrderStatus(String id);
}

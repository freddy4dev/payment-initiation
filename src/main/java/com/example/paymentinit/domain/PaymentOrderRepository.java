package com.example.paymentinit.domain;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PaymentOrderRepository extends JpaRepository<PaymentOrderEntity, Long> {
    Optional<PaymentOrderEntity> findByPaymentOrderId(String paymentOrderId);
}

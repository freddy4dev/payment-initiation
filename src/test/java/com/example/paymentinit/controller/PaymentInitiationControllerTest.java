package com.example.paymentinit.controller;

import com.example.paymentinit.openapi.model.PaymentOrderDetails;
import com.example.paymentinit.openapi.model.PaymentOrderRequest;
import com.example.paymentinit.openapi.model.PaymentOrderResponse;
import com.example.paymentinit.openapi.model.PaymentOrderStatusResponse;
import com.example.paymentinit.service.PaymentOrderService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.OffsetDateTime;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(PaymentInitiationController.class)
class PaymentInitiationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PaymentOrderService service;

    private PaymentOrderRequest request;

    @BeforeEach
    void setup() {
        request = new PaymentOrderRequest()
                .externalReference("EXT-001");
    }

    @Test
    void testSubmitPaymentOrder_Returns201() throws Exception {

        PaymentOrderResponse response = new PaymentOrderResponse()
                .paymentOrderId("PO-123")
                .status("ACCEPTED");

        Mockito.when(service.createPaymentOrder(any(PaymentOrderRequest.class)))
                .thenReturn(response);

        mockMvc.perform(post("/payment-initiation/payment-orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "externalReference": "EXT-001",
                                  "debtorAccount": { "iban": "EC12DEBTOR" },
                                  "creditorAccount": { "iban": "EC12CREDITOR" },
                                  "instructedAmount": { "amount": 10.50, "currency": "USD" },
                                  "requestedExecutionDate": "2025-11-20"
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.paymentOrderId").value("PO-123"))
                .andExpect(jsonPath("$.status").value("ACCEPTED"));

    }

    @Test
    void testGetPaymentOrder_Returns200() throws Exception {

        PaymentOrderDetails details = new PaymentOrderDetails()
                .paymentOrderId("PO-555")
                .status("SETTLED")
                .lastUpdate(OffsetDateTime.now());

        Mockito.when(service.findPaymentOrder(eq("PO-555")))
                .thenReturn(Optional.of(details));

        mockMvc.perform(get("/payment-initiation/payment-orders/PO-555"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.paymentOrderId").value("PO-555"))
                .andExpect(jsonPath("$.status").value("SETTLED"));
    }

    @Test
    void testGetPaymentOrder_Returns404() throws Exception {

        Mockito.when(service.findPaymentOrder(eq("PO-404")))
                .thenReturn(Optional.empty());

        mockMvc.perform(get("/payment-initiation/payment-orders/PO-404"))
                .andExpect(status().isNotFound());
    }

    @Test
    void testGetPaymentOrderStatus_Returns200() throws Exception {

        PaymentOrderStatusResponse status = new PaymentOrderStatusResponse()
                .paymentOrderId("PO-888")
                .status("PROCESSING")
                .lastUpdate(OffsetDateTime.now());

        Mockito.when(service.findPaymentOrderStatus(eq("PO-888")))
                .thenReturn(Optional.of(status));

        mockMvc.perform(get("/payment-initiation/payment-orders/PO-888/status"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.paymentOrderId").value("PO-888"))
                .andExpect(jsonPath("$.status").value("PROCESSING"));
    }

    @Test
    void testGetPaymentOrderStatus_Returns404() throws Exception {

        Mockito.when(service.findPaymentOrderStatus(eq("PO-000")))
                .thenReturn(Optional.empty());

        mockMvc.perform(get("/payment-initiation/payment-orders/PO-000/status"))
                .andExpect(status().isNotFound());
    }
}

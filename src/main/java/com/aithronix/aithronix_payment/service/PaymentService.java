package com.aithronix.aithronix_payment.service;

import com.aithronix.aithronix_payment.dto.request.PaymentRequest;
import com.aithronix.aithronix_payment.dto.response.PaymentResponse;

import java.util.UUID;

public interface PaymentService {

    public PaymentResponse processPayment(PaymentRequest request);
    public PaymentResponse getPaymentStatus(UUID id);
}

package com.aithronix.aithronix_payment.service.impl;

import com.aithronix.aithronix_payment.dto.request.PaymentRequest;
import com.aithronix.aithronix_payment.dto.response.PaymentResponse;
import com.aithronix.aithronix_payment.events.PaymentEvent;
import com.aithronix.aithronix_payment.mapper.PaymentEventMapper;
import com.aithronix.aithronix_payment.mapper.PaymentMapper;
import com.aithronix.aithronix_payment.model.Payment;
import com.aithronix.aithronix_payment.repository.PaymentRepository;
import com.aithronix.aithronix_payment.service.PaymentEventPublisher;
import com.aithronix.aithronix_payment.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentMapper paymentMapper;
    private final PaymentEventMapper paymentEventMapper;
    private final PaymentRepository paymentRepository;
    private final PaymentEventPublisher eventPublisher;

    @Override
    public PaymentResponse processPayment(PaymentRequest request) {
        Payment payment = paymentMapper.toEntity(request);

        // Simulate payment gateway call
        payment.setStatus("SUCCESS");
        payment.setTransactionId("TXN-" + System.currentTimeMillis());

        Payment savedPayment = paymentRepository.save(payment);
        PaymentEvent event = paymentEventMapper.toEvent(savedPayment);

        eventPublisher.publishPaymentEvent(event);

        return paymentMapper.toResponse(savedPayment);

    }

    public PaymentResponse getPaymentStatus(UUID id) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        return paymentMapper.toResponse(payment);
    }
}

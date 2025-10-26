package com.aithronix.aithronix_payment.controller;

import com.aithronix.aithronix_payment.dto.request.PaymentRequest;
import com.aithronix.aithronix_payment.dto.response.PaymentResponse;
import com.aithronix.aithronix_payment.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/initiate")
    public PaymentResponse processPayment(@RequestBody PaymentRequest request) {
        return paymentService.processPayment(request);
    }

    @GetMapping("/{id}/staus")
    public PaymentResponse getPaymentStatus(@PathVariable UUID id) {
        return paymentService.getPaymentStatus(id);
    }
}

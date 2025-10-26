package com.aithronix.aithronix_payment.dto.request;

import java.util.UUID;

public record PaymentRequest(UUID orderId,
                             UUID userId,
                             Double amount,
                             String paymentMethod) {
}

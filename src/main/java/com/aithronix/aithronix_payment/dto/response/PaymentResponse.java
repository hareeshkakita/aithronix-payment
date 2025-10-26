package com.aithronix.aithronix_payment.dto.response;

import java.util.UUID;

public record PaymentResponse(UUID paymentId,
                              String status,
                              String transactionId,
                              String message) {
}

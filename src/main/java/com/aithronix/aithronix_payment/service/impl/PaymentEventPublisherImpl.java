package com.aithronix.aithronix_payment.service.impl;

import com.aithronix.aithronix_payment.events.PaymentEvent;
import com.aithronix.aithronix_payment.service.PaymentEventPublisher;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentEventPublisherImpl implements PaymentEventPublisher {

    private final KafkaTemplate<String, PaymentEvent> kafkaTemplate;
    private static final String TOPIC = "payment-events";

    @Override
    public void publishPaymentEvent(PaymentEvent event) {
        kafkaTemplate.send(TOPIC, event.getPaymentId().toString(), event);
    }
}

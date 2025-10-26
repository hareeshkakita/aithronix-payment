package com.aithronix.aithronix_payment.service;


import com.aithronix.aithronix_payment.events.PaymentEvent;

public interface PaymentEventPublisher {

    void publishPaymentEvent(PaymentEvent event);

}

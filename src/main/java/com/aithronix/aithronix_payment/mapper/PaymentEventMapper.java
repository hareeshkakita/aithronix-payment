package com.aithronix.aithronix_payment.mapper;

import com.aithronix.aithronix_payment.events.PaymentEvent;
import com.aithronix.aithronix_payment.model.Payment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface PaymentEventMapper {

    PaymentEventMapper INSTANCE = Mappers.getMapper(PaymentEventMapper.class);

    @Mapping(target = "paymentId", source = "id", qualifiedByName = "toString")
    @Mapping(target = "orderId", source = "orderId", qualifiedByName = "toString")
    @Mapping(target = "userId", source = "userId", qualifiedByName = "toString")
    @Mapping(target = "timestamp", expression = "java(java.time.Instant.now().toString())")
    PaymentEvent toEvent(Payment payment);

    @Named("toString")
    default String toString(Object value) {
        return value != null ? value.toString() : null;
    }
}

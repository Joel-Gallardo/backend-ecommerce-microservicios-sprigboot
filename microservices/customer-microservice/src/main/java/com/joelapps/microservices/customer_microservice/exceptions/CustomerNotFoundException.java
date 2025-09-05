package com.joelapps.microservices.customer_microservice.exceptions;

import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true) // para que compare tambien con la clase padre RuntimeException
@Data // genera getters, setters, toString, equals y hashCode
public class CustomerNotFoundException extends RuntimeException {
    private final String message;
}

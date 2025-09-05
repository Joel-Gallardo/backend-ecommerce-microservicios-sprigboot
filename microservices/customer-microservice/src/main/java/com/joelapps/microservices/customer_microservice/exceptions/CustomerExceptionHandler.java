package com.joelapps.microservices.customer_microservice.exceptions;

import java.util.HashMap;

import org.springframework.context.annotation.Primary;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.joelapps.microservices.common_exceptions.ErrorResponse;
import com.joelapps.microservices.common_exceptions.GlobalExceptionHandler;

@RestControllerAdvice(basePackages = "com.joelapps.microservices.customer_microservice") // se usa para capturar excepciones globales en controladores REST
@Primary // indica que esta clase es la principal cuando hay multiples beans del mismo tipo, entra primero aqui y despues va al padre GlobalExceptionHandler
public class CustomerExceptionHandler extends GlobalExceptionHandler{

    @ExceptionHandler(CustomerNotFoundException.class) // captura cualquier excepcion del tipo CustomerNotFoundException
    public ResponseEntity<ErrorResponse> handle(CustomerNotFoundException ex) {

        var errors = new HashMap<String, String>();
        var fieldName = "customer";
        errors.put(fieldName, ex.getMessage());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ErrorResponse(errors));
    }

}
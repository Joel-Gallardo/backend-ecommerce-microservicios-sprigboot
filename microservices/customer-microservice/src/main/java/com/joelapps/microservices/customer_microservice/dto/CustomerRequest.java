package com.joelapps.microservices.customer_microservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CustomerRequest(
    String id,
    @NotNull(message = "First name is required")
    @NotBlank(message = "First name cannot be blank")
    String firstName,
    @NotNull(message = "Last name is required")
    @NotBlank(message = "Last name cannot be blank")
    String lastName,
    @NotNull(message = "Email is required")
    @Email(message = "Email should be valid")
    @NotBlank(message = "Email cannot be blank")
    String email,
    String phone,
    String address,
    String city
) {
}

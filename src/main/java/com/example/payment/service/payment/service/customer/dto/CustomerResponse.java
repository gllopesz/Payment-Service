package com.example.payment.service.payment.service.customer.dto;

public record CustomerResponse(Long   id,
                               String name,
                               String cpf,
                               String email,
                               String phone,
                               Boolean active) {
}

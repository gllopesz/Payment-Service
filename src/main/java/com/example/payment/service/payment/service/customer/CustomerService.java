package com.example.payment.service.payment.service.customer;

import com.example.payment.service.payment.service.customer.dto.CustomerRequest;
import com.example.payment.service.payment.service.customer.dto.CustomerResponse;
import com.example.payment.service.payment.service.customer.exception.CustomerAlreadyExistsException;
import com.example.payment.service.payment.service.customer.exception.CustomerNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CustomerService {

    private final CustomerRepository repository;

    public CustomerService(CustomerRepository repository){this.repository = repository;}

    @Transactional
    public CustomerResponse create(CustomerRequest request){

        if (repository.existsByEmail(request.email())) {
            throw new CustomerAlreadyExistsException(
                    "Email already registered"
            );
        }

        Customer customer = new Customer(
                request.name(),
                request.cpf(),
                request.email(),
                request.phone()
        );

        Customer saved = repository.save(customer);

        return new CustomerResponse(
                saved.getId(),
                saved.getName(),
                saved.getCpf(),
                saved.getEmail(),
                saved.getPhone(),
                true
        );

    }

    public CustomerResponse findById(Long id) {

        Customer customer = repository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException(
                        "Customer not registered"
                ));

        return new CustomerResponse(
                customer.getId(),
                customer.getName(),
                customer.getCpf(),
                customer.getEmail(),
                customer.getPhone(),
                customer.getActive()
        );
    }
}

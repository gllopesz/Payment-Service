package com.example.payment.service.payment.service.customer;

import com.example.payment.service.payment.service.customer.dto.CustomerRequest;
import com.example.payment.service.payment.service.customer.dto.CustomerResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customer")
public class CustomerController {

    private final CustomerService service;

    public CustomerController(CustomerService service){this.service = service;}

    @PostMapping("/create")
    public ResponseEntity<CustomerResponse> create(@Valid @RequestBody CustomerRequest request){

        CustomerResponse response = service.create(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerResponse> findById(@Valid @PathVariable Long id){

        CustomerResponse response = service.findById(id);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }


}
package by.parakhnevich.msscbrewery.web.controller;

import by.parakhnevich.msscbrewery.service.CustomerService;
import by.parakhnevich.msscbrewery.web.model.CustomerDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

/**
 * Created by agallochum on 2026-01-12
 */
@RequestMapping("/api/v1/customer")
@RestController
public class CustomerController {

    private CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping("/{customerId}")
    public ResponseEntity<CustomerDto> getCustomer(UUID customerId) {
        return new ResponseEntity<>(customerService.getCustomerById(customerId), HttpStatus.CREATED);
    }

}

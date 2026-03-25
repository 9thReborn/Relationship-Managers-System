package com.silasadinoyi.workflow_automation.controller;

import com.silasadinoyi.workflow_automation.dto.GlobalResponse;
import com.silasadinoyi.workflow_automation.dto.customer.request.UpdateCustomerRequest;
import com.silasadinoyi.workflow_automation.entity.Customer;
import com.silasadinoyi.workflow_automation.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CustomerRestController {
    private final CustomerService customerService;

    public CustomerRestController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping("/create-customer")
    public ResponseEntity<Object> createCustomer(@Valid @RequestBody Customer customer) {
        String status = customerService.save(customer);
        return ResponseEntity.ok(status);
    }

    @GetMapping("/customers")
    public ResponseEntity<Object> findAllCustomers() {
        List<Customer> allCustomers = customerService.findAll();
        return ResponseEntity.ok(allCustomers);
    }

    @GetMapping("/customer/{id}")
    public ResponseEntity<Object> getCustomerById(@PathVariable String id) {
        GlobalResponse<Customer> byCustomerId = customerService.findByCustomerId(id);
        return ResponseEntity.ok(byCustomerId);
    }

    @PutMapping("/customer/{id}")
    public ResponseEntity<Object> updateCustomer(@PathVariable String id, @RequestBody UpdateCustomerRequest request) {
        GlobalResponse<Customer> status = customerService.updateCustomer(id, request);
        return ResponseEntity.ok(status);
    }

    @DeleteMapping("/customer/{id}")
    public ResponseEntity<Object> deleteCustomer(@PathVariable String id) {
        GlobalResponse<String> status = customerService.deleteByCustomerId(id);
        return ResponseEntity.ok(status);
    }
}

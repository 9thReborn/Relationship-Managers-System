package com.silasadinoyi.workflow_automation.service;

import com.silasadinoyi.workflow_automation.dto.GlobalResponse;
import com.silasadinoyi.workflow_automation.dto.customer.request.UpdateCustomerRequest;
import com.silasadinoyi.workflow_automation.dto.subscriber.request.FetchDetailsRequest;
import com.silasadinoyi.workflow_automation.dto.subscriber.response.FetchDetailsResponse;
import com.silasadinoyi.workflow_automation.entity.Customer;

import java.util.List;

public interface CustomerService {
    String save(Customer customer);

    List<Customer> findAll();
    List<Customer> findAllByRmCode(String rmCode);

    void updateStatusToValidated(String accountNumber);

    GlobalResponse<List<FetchDetailsResponse>> fetchCustomerDetails(FetchDetailsRequest fetchDetailsRequest);

    GlobalResponse<Customer> findByCustomerId(String customerId);

    GlobalResponse<Customer> updateCustomer(String customerId, UpdateCustomerRequest updateCustomerRequest);

    GlobalResponse<String> deleteByCustomerId(String customerId);

}

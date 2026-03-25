package com.silasadinoyi.workflow_automation.service.impl;

import com.silasadinoyi.workflow_automation.context.TenantContext;
import com.silasadinoyi.workflow_automation.dto.GlobalResponse;
import com.silasadinoyi.workflow_automation.dto.HostHeaderInfo;
import com.silasadinoyi.workflow_automation.dto.customer.request.UpdateCustomerRequest;
import com.silasadinoyi.workflow_automation.dto.subscriber.request.FetchDetailsRequest;
import com.silasadinoyi.workflow_automation.dto.subscriber.response.FetchDetailsResponse;
import com.silasadinoyi.workflow_automation.entity.CoreBanking;
import com.silasadinoyi.workflow_automation.entity.Customer;
import com.silasadinoyi.workflow_automation.repository.CoreBankingRepository;
import com.silasadinoyi.workflow_automation.repository.CustomerRepository;
import com.silasadinoyi.workflow_automation.service.CustomerService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CustomerServiceImpl implements CustomerService {
    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private CoreBankingRepository coreBankingRepository;
    @Autowired
    private HttpServletRequest httpServletRequest;

    @Override
    public String save(Customer customer) {
        Customer byCustomerId = customerRepository.findByCustomerId(customer.getCustomerId());

        if(byCustomerId == null) {
            Customer newCustomer = new Customer();
            newCustomer.setFirstName(customer.getFirstName());
            newCustomer.setLastName(customer.getLastName());
            newCustomer.setEmail(customer.getEmail());
            newCustomer.setCustomerType(customer.getCustomerType());
            newCustomer.setBvn(customer.getBvn());
            newCustomer.setCustomerId(customer.getCustomerId());
            newCustomer.setClassification(customer.getClassification());
            newCustomer.setDateOfBirth(customer.getDateOfBirth());
            newCustomer.setAddress(customer.getAddress());
            newCustomer.setWorkSector(customer.getWorkSector());
            newCustomer.setStatus("Pending");
            newCustomer.setRmCode(TenantContext.getCurrentRm());
            newCustomer.setCreatedAt(LocalDate.now());

             customerRepository.save(newCustomer);
            return "Customer created successfully";

        }else{
            return "Customer already exists";
        }

    }

    @Override
    public List<Customer> findAll() {
        return customerRepository.findAll();
    }

    @Override
    public List<Customer> findAllByRmCode(String rmCode) {
        return customerRepository.findAllByRmCode(TenantContext.getCurrentRm());
    }

    @Override
    public void updateStatusToValidated(String customerId) {
        Customer customer = customerRepository.findByCustomerId(customerId);
        List<CoreBanking> byCustomerId = coreBankingRepository.findByCustomerId(customerId);
        customer.setStatus("Validated");
        customer.setFirstName(byCustomerId.get(0).getFirstName());
        customer.setLastName(byCustomerId.get(0).getLastName());
        customerRepository.save(customer);
    }

    @Override
    public GlobalResponse<List<FetchDetailsResponse>> fetchCustomerDetails(FetchDetailsRequest fetchDetailsRequest) {

        HostHeaderInfo headerInfo = (HostHeaderInfo) httpServletRequest.getAttribute("hostHeaderInfo");

        // Query the database
        List<Customer> customers = customerRepository.findByCustomerTypeAndClassification(
                fetchDetailsRequest.getCustomerType(),
                fetchDetailsRequest.getClassification()
        );

        if (customers.isEmpty()) {
            return GlobalResponse.<List<FetchDetailsResponse>>builder()
                    .status("error")
                    .message("No Customer detail found for "
                            + fetchDetailsRequest.getCustomerType() + " "
                            + fetchDetailsRequest.getClassification())
                    .data(null)
                    .hostHeaderInfo(headerInfo)
                    .build();
        }

        // Transform customers -> responses
        List<FetchDetailsResponse> responses = customers.stream().map(customer -> {
            FetchDetailsResponse response = new FetchDetailsResponse();
            response.setFirstName(customer.getFirstName());
            response.setLastName(customer.getLastName());
            response.setEmail(customer.getEmail());
            response.setCustomerType(customer.getCustomerType());
            response.setClassification(customer.getClassification());

            if ("Validated".equalsIgnoreCase(customer.getStatus())) {
                List<CoreBanking> coreBankingList = coreBankingRepository.findByBvn(customer.getBvn());
                CoreBanking cb = coreBankingList.isEmpty() ? null : coreBankingList.get(0);

                response.setValidated(true);
                response.setAdditionalInfo(cb);
            } else {
                response.setValidated(false);
                response.setAdditionalInfo(null);
            }
            return response;
        }).collect(Collectors.toList());

        return GlobalResponse.<List<FetchDetailsResponse>>builder()
                .status("success")
                .message("Customer details fetched successfully")
                .data(responses)
                .hostHeaderInfo(headerInfo)
                .build();
    }

    @Override
    public GlobalResponse<Customer> findByCustomerId(String customerId) {
        HostHeaderInfo headerInfo = (HostHeaderInfo) httpServletRequest.getAttribute("hostHeaderInfo");
        Customer byCustomerId = customerRepository.findByCustomerId(customerId);
        if (byCustomerId == null) {
            return GlobalResponse.<Customer>builder()
                    .status("error")
                    .message("Customer not found")
                    .data(null)
                    .hostHeaderInfo(headerInfo)
                    .build();
        }
        return GlobalResponse.<Customer>builder()
                .status("success")
                .message("Customer details fetched successfully")
                .data(byCustomerId)
                .hostHeaderInfo(headerInfo)
                .build();
    }

    @Override
    @Transactional
    public GlobalResponse<Customer> updateCustomer(String customerId, UpdateCustomerRequest request) {
        HostHeaderInfo headerInfo = (HostHeaderInfo) httpServletRequest.getAttribute("hostHeaderInfo");

        return Optional.ofNullable(customerRepository.findByCustomerId(customerId))
                .map(customer -> {
                    if (request.getFirstName() != null) customer.setFirstName(request.getFirstName());
                    if (request.getLastName() != null) customer.setLastName(request.getLastName());
                    if (request.getAddress() != null) customer.setAddress(request.getAddress());
                    if (request.getDateOfBirth() != null) customer.setDateOfBirth(request.getDateOfBirth());
                    if (request.getWorkSector() != null) customer.setWorkSector(request.getWorkSector());
                    customer.setUpdatedAt(LocalDate.now());
                    customerRepository.save(customer);

                    return GlobalResponse.<Customer>builder()
                            .status("success")
                            .message("Customer details updated successfully")
                            .data(customer)
                            .hostHeaderInfo(headerInfo)
                            .build();
                })
                .orElseGet(() -> GlobalResponse.<Customer>builder()
                        .status("error")
                        .message("Customer not found")
                        .data(null)
                        .hostHeaderInfo(headerInfo)
                        .build());
    }

//    @Override
//    @Transactional
//    public GlobalResponse<Customer> updateCustomer(String customerId, UpdateCustomerRequest request) {
//        HostHeaderInfo headerInfo = (HostHeaderInfo) httpServletRequest.getAttribute("hostHeaderInfo");
//        Customer customer = customerRepository.findByCustomerId(customerId);
//
//        if (customer == null) {
//            return GlobalResponse.<Customer>builder()
//                    .status("error")
//                    .message("Customer not found")
//                    .data(null)
//                    .hostHeaderInfo(headerInfo)
//                    .build();
//        }
//
//        Optional.ofNullable(request.getFirstName()).ifPresent(customer::setFirstName);
//        Optional.ofNullable(request.getLastName()).ifPresent(customer::setLastName);
//        Optional.ofNullable(request.getAddress()).ifPresent(customer::setAddress);
//        Optional.ofNullable(request.getDateOfBirth()).ifPresent(customer::setDateOfBirth);
//        Optional.ofNullable(request.getWorkSector()).ifPresent(customer::setWorkSector);
//
//        customer.setUpdatedAt(LocalDate.now());
//        customerRepository.save(customer);
//
//        return GlobalResponse.<Customer>builder()
//                .status("success")
//                .message("Customer details updated successfully")
//                .data(customer)
//                .hostHeaderInfo(headerInfo)
//                .build();
//    }


    @Override
    @Transactional
    public GlobalResponse<String> deleteByCustomerId(String customerId) {
        HostHeaderInfo headerInfo = (HostHeaderInfo) httpServletRequest.getAttribute("hostHeaderInfo");
        customerRepository.deleteByCustomerId(customerId);
        return GlobalResponse.<String>builder()
                .status("success")
                .message("Customer deleted successfully")
                .data(null)
                .hostHeaderInfo(headerInfo)
                .build();
    }


}

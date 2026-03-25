package com.silasadinoyi.workflow_automation.service.impl;

import com.silasadinoyi.workflow_automation.entity.CoreBanking;
import com.silasadinoyi.workflow_automation.entity.Customer;
import com.silasadinoyi.workflow_automation.repository.CoreBankingRepository;
import com.silasadinoyi.workflow_automation.repository.CustomerRepository;
import com.silasadinoyi.workflow_automation.service.CoreBankingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CoreBankingImpl implements CoreBankingService {

    @Autowired
    private CoreBankingRepository coreBankingRepository;
    @Autowired
    private CustomerRepository customerRepository;


    @Override
    public List<CoreBanking> validateCustomer(String customerId, String bvn, String customerType) {
        List<CoreBanking> results = List.of();

        if (customerId != null && bvn != null && customerType != null) {
            results = coreBankingRepository.findByCustomerIdAndBvnAndCustomerType(customerId, bvn, customerType);
        } else if (customerId != null) {
            results = coreBankingRepository.findByCustomerId(customerId);
        } else if (bvn != null) {
            results = coreBankingRepository.findByBvn(bvn);
        }

        // 🔹 If a match is found, update the status immediately
        if (!results.isEmpty()) {
            String custId = results.get(0).getCustomerId();

            Customer customer = customerRepository.findByCustomerId(custId);
            customer.setStatus("Validated");
            customerRepository.save(customer);

        }
        return results;
    }
}

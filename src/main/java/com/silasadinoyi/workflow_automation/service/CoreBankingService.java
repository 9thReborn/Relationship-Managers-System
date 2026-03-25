package com.silasadinoyi.workflow_automation.service;

import com.silasadinoyi.workflow_automation.entity.CoreBanking;

import java.util.List;

public interface CoreBankingService {
    List<CoreBanking> validateCustomer(String accountNumber, String bvn, String customerType);
}

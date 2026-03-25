package com.silasadinoyi.workflow_automation.repository;

import com.silasadinoyi.workflow_automation.entity.CoreBanking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CoreBankingRepository extends JpaRepository<CoreBanking, Long> {
//    List<CoreBanking> findByAccountNumber(String accountNumber);
    List<CoreBanking> findByCustomerId(String customerId);
    List<CoreBanking> findByBvn(String bvn);

    List<CoreBanking> findByCustomerIdAndBvnAndCustomerType(String customerId, String bvn, String customerType);

    List<CoreBanking> findByCustomerTypeAndClassification(String customerType, String classification);
}

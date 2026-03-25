package com.silasadinoyi.workflow_automation.repository;

import com.silasadinoyi.workflow_automation.entity.Customer;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    Customer findByEmail(String email);

    Customer findByCustomerId(String customerId);


    List<Customer> findByCustomerTypeAndClassification(@NotBlank(message = "Customer type is required") String customerType, @NotBlank(message = "Classification is required") String classification);

    List<Customer> findByRmCodeAndClassificationAndCustomerType(@NotBlank(message = "RmCode is required")String rmCode,@NotBlank(message = "Classification is required") String classification,@NotBlank(message = "Customer type is required") String customerType);

    List<Customer> findAllByRmCode(String rmCode);

    void deleteByCustomerId(String customerId);
}

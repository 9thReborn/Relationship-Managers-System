package com.silasadinoyi.workflow_automation.commandlinerunner;

import com.silasadinoyi.workflow_automation.entity.CoreBanking;
import com.silasadinoyi.workflow_automation.repository.CoreBankingRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class LoadCoreBankingData implements CommandLineRunner {

    private final CoreBankingRepository coreBankingRepository;

    public LoadCoreBankingData(CoreBankingRepository coreBankingRepository) {
        this.coreBankingRepository = coreBankingRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        String[][] coreBankingData = {
                {"John", "Doe", "john.doe@example.com", "12345678901", "NIN001", "CUST-001","0210000001", "INDIVIDUAL", "LOW_RISK", "SAVINGS", "12 Main St, Lagos", "Engineer", "Male", "1990-05-12"},
                {"Mary", "Smith", "mary.smith@example.com", "22345678901", "NIN002", "CUST-002","0210000002", "INDIVIDUAL", "MEDIUM_RISK", "CURRENT", "34 Broad St, Abuja", "Teacher", "Female", "1988-07-21"},
                {"David", "Johnson", "david.johnson@example.com", "32345678901", "NIN003", "CUST-003","0210000003", "BUSINESS", "HIGH_RISK", "CORPORATE", "56 Unity Rd, Kano", "Trader", "Male", "1985-02-10"},
                {"Grace", "Williams", "grace.williams@example.com", "42345678901", "NIN004", "CUST-004","0210000004", "INDIVIDUAL", "LOW_RISK", "SAVINGS", "78 Palm Ave, Port Harcourt", "Nurse", "Female", "1993-11-30"},
                {"Michael", "Brown", "michael.brown@example.com", "52345678901", "NIN005", "CUST-005","0210000005", "INDIVIDUAL", "MEDIUM_RISK", "CURRENT", "90 Ring Rd, Ibadan", "Lawyer", "Male", "1987-09-18"},
                {"Sarah", "Taylor", "sarah.taylor@example.com", "62345678901", "NIN006", "CUST-006","0210000006", "BUSINESS", "HIGH_RISK", "CORPORATE", "15 Airport Rd, Enugu", "Entrepreneur", "Female", "1995-04-23"},
                {"James", "Anderson", "james.anderson@example.com", "72345678901", "NIN007", "CUST-007","0210000007", "INDIVIDUAL", "LOW_RISK", "SAVINGS", "67 King St, Jos", "Banker", "Male", "1992-12-05"},
                {"Linda", "Thomas", "linda.thomas@example.com", "82345678901", "NIN008", "CUST-008","0210000008", "INDIVIDUAL", "MEDIUM_RISK", "CURRENT", "23 Market Rd, Kaduna", "Doctor", "Female", "1989-03-14"},
                {"Peter", "Harris", "peter.harris@example.com", "92345678901", "NIN009", "CUST-009","0210000009", "BUSINESS", "HIGH_RISK", "CORPORATE", "45 Government Rd, Benin", "Contractor", "Male", "1984-08-25"},
                {"Chinwe", "Okafor", "chinwe.okafor@example.com", "10345678901", "NIN010", "CUST-0010","0210000010", "INDIVIDUAL", "LOW_RISK", "SAVINGS", "101 Zik Ave, Awka", "Student", "Female", "1998-01-09"}
        };

        Arrays.stream(coreBankingData).forEach(data ->
                loadCoreBankingData(
                        data[0], data[1], data[2], data[3], data[4],
                        data[5], data[6], data[7], data[8], data[9],
                        data[10], data[11], data[12], data[13]
                )
        );
    }

    public void loadCoreBankingData(String firstName, String lastName, String email, String bvn, String nin,String customerId, String accountNumber, String customerType, String classification, String customerAccountClass, String customerAddressOne, String workSector, String customerGender, String customerDateOfBirth) {
        if (coreBankingRepository.findByCustomerIdAndBvnAndCustomerType(customerId, bvn, customerType).isEmpty()) {
            CoreBanking coreBanking = new CoreBanking();
            coreBanking.setFirstName(firstName);
            coreBanking.setLastName(lastName);
            coreBanking.setAccountNumber(accountNumber);
            coreBanking.setBvn(bvn);
            coreBanking.setCustomerType(customerType);
            coreBanking.setEmail(email);
            coreBanking.setNin(nin);
            coreBanking.setCustomerId(customerId);
            coreBanking.setCustomerType(customerType);
            coreBanking.setClassification(classification);
            coreBanking.setCustomerAccountClass(customerAccountClass);
            coreBanking.setCustomerAddressOne(customerAddressOne);
            coreBanking.setWorkSector(workSector);
            coreBanking.setCustomerGender(customerGender);
            coreBanking.setCustomerDateOfBirth(customerDateOfBirth);
            coreBankingRepository.save(coreBanking);

            System.out.println("Core banking data loaded");
        }
    }
}

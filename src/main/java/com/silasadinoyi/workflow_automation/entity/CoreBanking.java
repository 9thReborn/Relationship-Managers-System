package com.silasadinoyi.workflow_automation.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "core_banking")
public class CoreBanking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private Long id;

    @Column(name="first_name")
    private String firstName;

    @Column(name="last_name")
    private String lastName;

    @Column(name="email")
    private String email;

    @Column(name="bvn")
    private String bvn;

    @Column(name = "nin")
    private String nin;

    @Column(name="customer_id")
    private String customerId;

    @Column(name="account_number")
    private String accountNumber;

    @Column(name="customer_type")
    private String customerType;

    @Column(name="classification")
    private String classification;

    @Column(name = "customer_account_class")
    private String customerAccountClass;

    @Column(name = "customer_address_one")
    private String customerAddressOne;

    @Column(name = "work_sector")
    private String workSector;

    @Column(name = "customer_gender")
    private String customerGender;

    @Column(name = "customer_date_of_birth")
    private String customerDateOfBirth;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getBvn() {
        return bvn;
    }

    public void setBvn(String bvn) {
        this.bvn = bvn;
    }

    public String getNin() {
        return nin;
    }

    public void setNin(String nin) {
        this.nin = nin;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getCustomerType() {
        return customerType;
    }

    public void setCustomerType(String customerType) {
        this.customerType = customerType;
    }

    public String getClassification() {
        return classification;
    }

    public void setClassification(String classification) {
        this.classification = classification;
    }

    public String getCustomerAccountClass() {
        return customerAccountClass;
    }

    public void setCustomerAccountClass(String customerAccountClass) {
        this.customerAccountClass = customerAccountClass;
    }

    public String getCustomerAddressOne() {
        return customerAddressOne;
    }

    public void setCustomerAddressOne(String customerAddressOne) {
        this.customerAddressOne = customerAddressOne;
    }

    public String getWorkSector() {
        return workSector;
    }

    public void setWorkSector(String workSector) {
        this.workSector = workSector;
    }

    public String getCustomerGender() {
        return customerGender;
    }

    public void setCustomerGender(String customerGender) {
        this.customerGender = customerGender;
    }

    public String getCustomerDateOfBirth() {
        return customerDateOfBirth;
    }

    public void setCustomerDateOfBirth(String customerDateOfBirth) {
        this.customerDateOfBirth = customerDateOfBirth;
    }

    @Override
    public String toString() {
        return "CoreBanking{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", bvn='" + bvn + '\'' +
                ", nin='" + nin + '\'' +
                ", customerId=" + customerId +
                ", accountNumber='" + accountNumber + '\'' +
                ", customerType='" + customerType + '\'' +
                ", classification='" + classification + '\'' +
                ", customerAccountClass='" + customerAccountClass + '\'' +
                ", customerAddressOne='" + customerAddressOne + '\'' +
                ", workSector='" + workSector + '\'' +
                ", customerGender='" + customerGender + '\'' +
                ", customerDateOfBirth='" + customerDateOfBirth + '\'' +
                '}';
    }
}

package com.silasadinoyi.workflow_automation;

import com.silasadinoyi.workflow_automation.dto.GlobalResponse;
import com.silasadinoyi.workflow_automation.dto.HostHeaderInfo;
import com.silasadinoyi.workflow_automation.dto.subscriber.request.FetchDetailsRequest;
import com.silasadinoyi.workflow_automation.dto.subscriber.response.FetchDetailsResponse;
import com.silasadinoyi.workflow_automation.entity.CoreBanking;
import com.silasadinoyi.workflow_automation.entity.Customer;
import com.silasadinoyi.workflow_automation.repository.CoreBankingRepository;
import com.silasadinoyi.workflow_automation.repository.CustomerRepository;
import com.silasadinoyi.workflow_automation.service.impl.CustomerServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class CustomerServiceTest {
    @Mock
    private CustomerRepository customerRepository;

    @Mock
    private CoreBankingRepository coreBankingRepository;

    @Mock
    private HttpServletRequest httpServletRequest;

    @InjectMocks
    private CustomerServiceImpl customerService; // Your service class implementation

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);



//        when(httpServletRequest.getAttribute("hostHeaderInfo")).thenReturn(headerInfo);
    }

    @Test
    void shouldReturnSuccessWhenCustomersFound(){
        // Mocking header info in HttpServletRequest attribute
        HostHeaderInfo headerInfo = new HostHeaderInfo();
        headerInfo.setRequestId("localhost");
        headerInfo.setIpAddress("127.0.0.1");
        headerInfo.setSourceChannelId("JUnitTest");

        // Arrange
        FetchDetailsRequest request = new FetchDetailsRequest();
        request.setCustomerType("INDIVIDUAL");
        request.setClassification("LOW_RISK");

        Customer mockCustomer = new Customer();
        mockCustomer.setFirstName("John");
        mockCustomer.setLastName("Doe");
        mockCustomer.setEmail("john.doe@example.com");
        mockCustomer.setCustomerType("INDIVIDUAL");
        mockCustomer.setClassification("LOW_RISK");
        mockCustomer.setBvn("1234567890");
        mockCustomer.setStatus("Validated");

        CoreBanking coreBanking = new CoreBanking();
        coreBanking.setBvn("1234567890");
        coreBanking.setAccountNumber("0011223344");

        when(customerRepository.findByCustomerTypeAndClassification("INDIVIDUAL", "LOW_RISK"))
                .thenReturn(List.of(mockCustomer));
        when(coreBankingRepository.findByBvn("1234567890"))
                .thenReturn(List.of(coreBanking));

        // Act
        GlobalResponse<List<FetchDetailsResponse>> response = new GlobalResponse<>();
        response.setHostHeaderInfo(headerInfo);

        response = customerService.fetchCustomerDetails(request);

        // Assert
        assertEquals("success", response.getStatus());
        assertEquals("Customer details fetched successfully", response.getMessage());
        assertNotNull(response.getData());
        assertTrue(response.getData().get(0).isValidated());
        verify(customerRepository, times(1))
                .findByCustomerTypeAndClassification("INDIVIDUAL", "LOW_RISK");

    }

    @Test
    void shouldReturnErrorWhenNoCustomersFound() {
        // Arrange
        FetchDetailsRequest request = new FetchDetailsRequest();
        request.setCustomerType("CORPORATE");
        request.setClassification("HIGH_RISK");

        when(customerRepository.findByCustomerTypeAndClassification("CORPORATE", "HIGH_RISK"))
                .thenReturn(Collections.emptyList());

        // Act
        GlobalResponse<List<FetchDetailsResponse>> response =
                customerService.fetchCustomerDetails(request);

        // Assert
        assertEquals("error", response.getStatus());
        assertTrue(response.getMessage().contains("No Customer detail found"));
        assertNull(response.getData());
    }

}

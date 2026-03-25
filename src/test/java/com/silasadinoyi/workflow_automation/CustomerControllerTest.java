//package com.silasadinoyi.workflow_automation;
//
//import com.silasadinoyi.workflow_automation.controller.CustomerController;
//import com.silasadinoyi.workflow_automation.dto.GlobalResponse;
//import com.silasadinoyi.workflow_automation.dto.subscriber.response.FetchDetailsResponse;
//import com.silasadinoyi.workflow_automation.service.CustomerService;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
//import org.springframework.boot.test.mock.mockito.*;
//import org.springframework.test.web.servlet.MockMvc;
//
//import java.util.List;
//
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.Mockito.when;
//import static org.springframework.mock.http.server.reactive.MockServerHttpRequest.post;
//import static org.springframework.test.web.client.match.MockRestRequestMatchers.jsonPath;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
//
//@WebMvcTest(CustomerController.class)
//class CustomerControllerTest {
//
//    @Autowired
//    private MockMvc mockMvc;
//
//    @MockBean
//    private CustomerService customerService;
//
//    @Test
//    void shouldReturnOkResponseWhenFetchingDetails() throws Exception {
//        FetchDetailsResponse mockResponse = new FetchDetailsResponse();
//        mockResponse.setFirstName("John");
//        mockResponse.setLastName("Doe");
//
//        GlobalResponse<List<FetchDetailsResponse>> globalResponse =
//                GlobalResponse.<List<FetchDetailsResponse>>builder()
//                        .status("success")
//                        .data(List.of(mockResponse))
//                        .message("Customer details fetched successfully")
//                        .build();
//
//        when(customerService.fetchCustomerDetails(any()))
//                .thenReturn(globalResponse);
//
//        mockMvc.perform(post("/api/fetch-details")
//                        .contentType("application/json")
//                        .content("{\"customerType\":\"INDIVIDUAL\", \"classification\":\"LOW_RISK\"}"))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.status").value("success"))
//                .andExpect(jsonPath("$.data[0].firstName").value("John"));
//    }
//}
//

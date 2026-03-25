package com.silasadinoyi.workflow_automation.controller;

import com.silasadinoyi.workflow_automation.dto.GlobalResponse;
import com.silasadinoyi.workflow_automation.dto.subscriber.request.FetchDetailsRequest;
import com.silasadinoyi.workflow_automation.dto.subscriber.response.FetchDetailsResponse;
import com.silasadinoyi.workflow_automation.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class SubscriberApiController {

    @Autowired
    private CustomerService customerService;


    @PostMapping("/fetch-details")
    private ResponseEntity<Object> fetchCustomerDetails(@RequestBody FetchDetailsRequest fetchDetailsRequest) {

        GlobalResponse<List<FetchDetailsResponse>> fetchDetailsResponseGlobalResponse = customerService.fetchCustomerDetails(fetchDetailsRequest);

        return ResponseEntity.ok(fetchDetailsResponseGlobalResponse);
    }





}

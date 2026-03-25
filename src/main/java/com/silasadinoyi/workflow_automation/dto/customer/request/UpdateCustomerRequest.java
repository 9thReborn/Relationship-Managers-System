package com.silasadinoyi.workflow_automation.dto.customer.request;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateCustomerRequest {
    private String firstName;
    private String lastName;
    private String address;
    private String dateOfBirth;
    private String workSector;
}

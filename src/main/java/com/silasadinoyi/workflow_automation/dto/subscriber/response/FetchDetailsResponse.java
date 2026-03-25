package com.silasadinoyi.workflow_automation.dto.subscriber.response;

import com.silasadinoyi.workflow_automation.entity.CoreBanking;
import lombok.Data;

@Data
public class FetchDetailsResponse {
    private String firstName;
    private String lastName;
    private String email;
    private String customerType;
    private String classification;
    private boolean isValidated;
    private CoreBanking additionalInfo;
}

package com.silasadinoyi.workflow_automation.dto.subscriber.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CoreBankingDetails {
    private String accountNumber;
    private String bvn;
    private String nin;
    private String accountClass;
    private String address;
    private String occupation;
    private String gender;
    private String birthDate;
}

package com.silasadinoyi.workflow_automation.dto.subscriber.request;

import com.silasadinoyi.workflow_automation.dto.HostHeaderInfo;
import lombok.Data;

@Data
public class FetchDetailsRequest {
    private String customerType;
    private String classification;
}

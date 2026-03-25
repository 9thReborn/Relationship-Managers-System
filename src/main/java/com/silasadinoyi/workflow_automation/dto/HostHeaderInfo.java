package com.silasadinoyi.workflow_automation.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class HostHeaderInfo {
    private String requestId;        // generated UUID
    private String requestType;      // e.g. FETCH_CUSTOMER
    private String ipAddress;        // extracted from HttpServletRequest
    private String sourceChannelId;  // e.g. MOBILE, WEB, API_GATEWAY
    private String country;          // Nigeria, US, etc.
    private LocalDateTime timestamp; // when request came in
}
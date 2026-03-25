package com.silasadinoyi.workflow_automation.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GlobalResponse<T> {
    private HostHeaderInfo hostHeaderInfo;
    private String status;
    private String message;
    private T data;
}
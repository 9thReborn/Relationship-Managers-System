package com.silasadinoyi.workflow_automation.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.Filter;
import org.hibernate.annotations.Filters;

import java.time.LocalDateTime;

@Entity
@Table(name = "subscriber_request_log")
@Filters({@Filter(name = "tenantFilter", condition = "rm_code = :rmCode")})
public class SubscriberRequestLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String requestId;
    private String requestType;
    private String ipAddress;
    private String channelId;
    private String country;
    private String clientId;
    @Column(name = "rm_code")
    private String rmCode;
    private String role;
    private int responseStatus;
    private Long timestamp;
    private Long durationMs;

    private String status;
    private LocalDateTime createdAt;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getRequestType() {
        return requestType;
    }

    public void setRequestType(String requestType) {
        this.requestType = requestType;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    public String getChannelId() {
        return channelId;
    }

    public void setChannelId(String channelId) {
        this.channelId = channelId;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }


    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public String getClientId() {
        return clientId;
    }

    public void setClientId(String clientId) {
        this.clientId = clientId;
    }

    public String getRmCode() {
        return rmCode;
    }

    public void setRmCode(String rmCode) {
        this.rmCode = rmCode;
    }

    public int getResponseStatus() {
        return responseStatus;
    }

    public void setResponseStatus(int responseStatus) {
        this.responseStatus = responseStatus;
    }

    public Long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Long timestamp) {
        this.timestamp = timestamp;
    }

    public Long getDurationMs() {
        return durationMs;
    }

    public void setDurationMs(Long durationMs) {
        this.durationMs = durationMs;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    @Override
    public String toString() {
        return "SubscriberRequestLog{" +
                "id=" + id +
                ", requestId='" + requestId + '\'' +
                ", requestType='" + requestType + '\'' +
                ", ipAddress='" + ipAddress + '\'' +
                ", channelId='" + channelId + '\'' +
                ", country='" + country + '\'' +
                ", clientId='" + clientId + '\'' +
                ", rmCode='" + rmCode + '\'' +
                ", role='" + role + '\'' +
                ", responseStatus=" + responseStatus +
                ", timestamp=" + timestamp +
                ", durationMs=" + durationMs +
                ", status='" + status + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }
}

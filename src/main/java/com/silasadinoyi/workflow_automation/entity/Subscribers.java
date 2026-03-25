package com.silasadinoyi.workflow_automation.entity;

import jakarta.persistence.*;
import lombok.Builder;

@Entity
@Table(name = "subscribers")
public class Subscribers {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String name;   // e.g., "FinTechCo"

    @Column(name = "client_id",unique = true, nullable = false)
    private String clientId;

    @Column(name = "client_secret",unique = true, nullable = false)
    private String clientSecret;

    @Column(name = "status")
    private String status; // Active/Inactive

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getClientId() {
        return clientId;
    }

    public void setClientId(String clientId) {
        this.clientId = clientId;
    }

    public String getClientSecret() {
        return clientSecret;
    }

    public void setClientSecret(String clientSecret) {
        this.clientSecret = clientSecret;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Subscribers{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", clientId='" + clientId + '\'' +
                ", clientSecret='" + clientSecret + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}

package com.silasadinoyi.workflow_automation.repository;

import com.silasadinoyi.workflow_automation.entity.Subscribers;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SubscribersRepository extends JpaRepository<Subscribers, Long> {
    Subscribers findByClientIdAndClientSecret(String clientId, String clientSecret);

    Subscribers findByClientId(String clientId);
}

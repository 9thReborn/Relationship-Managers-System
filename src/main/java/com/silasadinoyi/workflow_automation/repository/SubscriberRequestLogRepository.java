package com.silasadinoyi.workflow_automation.repository;

import com.silasadinoyi.workflow_automation.entity.SubscriberRequestLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SubscriberRequestLogRepository extends JpaRepository<SubscriberRequestLog, Long> {
    List<SubscriberRequestLog> findAllByRmCode(String rmCode);
}

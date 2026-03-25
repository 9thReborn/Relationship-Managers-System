package com.silasadinoyi.workflow_automation.service;

import com.silasadinoyi.workflow_automation.entity.SubscriberRequestLog;
import com.silasadinoyi.workflow_automation.entity.Subscribers;

import java.util.List;

public interface SubscribersService {

    void createSubscriber(Subscribers subscribers);

    Subscribers authenticate(String clientId, String secret, String rmCode);

    Subscribers findSubscribers(String clientId);
    List<SubscriberRequestLog> findAllSubscriberRequestLogs();

    List<SubscriberRequestLog> findSubscribersRequestByRmCode();
}

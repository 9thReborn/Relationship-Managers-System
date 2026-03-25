package com.silasadinoyi.workflow_automation.service.impl;

import com.silasadinoyi.workflow_automation.entity.SubscriberRequestLog;
import com.silasadinoyi.workflow_automation.entity.Subscribers;
import com.silasadinoyi.workflow_automation.repository.RelationshipManagerRepository;
import com.silasadinoyi.workflow_automation.repository.SubscriberRequestLogRepository;
import com.silasadinoyi.workflow_automation.repository.SubscribersRepository;
import com.silasadinoyi.workflow_automation.service.SubscribersService;
import com.silasadinoyi.workflow_automation.context.TenantContext;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SubscribersServiceImpl implements SubscribersService {

    @Autowired
    private final SubscribersRepository subscribersRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private SubscriberRequestLogRepository subscriberRequestLogRepository;
    @Autowired
    private RelationshipManagerRepository relationshipManagerRepository;

    @Override
    public void createSubscriber(Subscribers subscribers) {
        subscribersRepository.save(subscribers);
    }

    @Override
    public Subscribers authenticate(String clientId, String secret, String rmCode) {
        Subscribers subscriber = subscribersRepository.findByClientId(clientId);
        if (subscriber == null || !passwordEncoder.matches(secret, subscriber.getClientSecret())) {
            return null;
        }
        if (relationshipManagerRepository.findByRmCode(rmCode).isEmpty()) {
            return null;
        }

        return subscriber;
    }

    @Override
    public Subscribers findSubscribers(String clientId) {
        return subscribersRepository.findByClientId(clientId);
    }

    @Override
    public List<SubscriberRequestLog> findAllSubscriberRequestLogs() {
        return subscriberRequestLogRepository.findAll();
    }

    @Override
    public List<SubscriberRequestLog> findSubscribersRequestByRmCode() {
        return subscriberRequestLogRepository.findAllByRmCode(TenantContext.getCurrentRm());
    }
}

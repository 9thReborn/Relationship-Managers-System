package com.silasadinoyi.workflow_automation.service.impl;

import com.silasadinoyi.workflow_automation.entity.RelationshipManager;
import com.silasadinoyi.workflow_automation.repository.RelationshipManagerRepository;
import com.silasadinoyi.workflow_automation.service.RelationshipManagerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.concurrent.ThreadLocalRandom;

@Service
public class RelationshipManagerServiceImpl implements RelationshipManagerService {

    @Autowired
    private RelationshipManagerRepository relationshipManagerRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public RelationshipManager save(RelationshipManager relationshipManager) {
        String nextCode = generateNextRmCode();
        relationshipManager.setRmCode(nextCode);
        return relationshipManagerRepository.save(relationshipManager);
    }

    @Override
    public RelationshipManager validateRelationshipManager(String email, String password) {
        RelationshipManager relationshipManager = relationshipManagerRepository.findByEmail(email);
        if(relationshipManager == null || !passwordEncoder.matches(password, relationshipManager.getPassword())) {
            return null;
        }
        return relationshipManager;

    }

    @Override
    public RelationshipManager findRelationshipManagerByEmail(String email) {
        return relationshipManagerRepository.findByEmail(email);
    }

    private String generateNextRmCode() {
        // Fetch the last code stored in DB
        String lastCode = relationshipManagerRepository.findMaxRmCode();

        int nextNumber = 1000; // default starting point
        if (lastCode != null && lastCode.startsWith("RM-")) {
            String numberPart = lastCode.substring(3); // remove "RM-"
            nextNumber = Integer.parseInt(numberPart) + 1;
        }

        return "RM-" + nextNumber;
    }
}

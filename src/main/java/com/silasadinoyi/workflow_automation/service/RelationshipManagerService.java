package com.silasadinoyi.workflow_automation.service;

import com.silasadinoyi.workflow_automation.entity.RelationshipManager;

public interface RelationshipManagerService {
    RelationshipManager save(RelationshipManager relationshipManager);
    RelationshipManager validateRelationshipManager(String email, String password);

    RelationshipManager findRelationshipManagerByEmail(String email);
}

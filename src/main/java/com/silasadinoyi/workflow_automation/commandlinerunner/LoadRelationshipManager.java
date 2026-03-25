package com.silasadinoyi.workflow_automation.commandlinerunner;

import com.silasadinoyi.workflow_automation.entity.RelationshipManager;
import com.silasadinoyi.workflow_automation.service.RelationshipManagerService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class LoadRelationshipManager implements CommandLineRunner {

    private final RelationshipManagerService relationshipManagerService;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        loadRelationshipManagers("silas","adin","silas@gmail.com","12345");
        loadRelationshipManagers("olowo","damola","dammoney@gmail.com","67890");

    }

    private void loadRelationshipManagers(String firstName, String lastName, String email, String password) {
        if (relationshipManagerService.findRelationshipManagerByEmail(email) == null) {
            RelationshipManager relationshipManager = new RelationshipManager();
            relationshipManager.setFirstName(firstName);
            relationshipManager.setLastName(lastName);
            relationshipManager.setEmail(email);
            relationshipManager.setPassword(passwordEncoder.encode(password));
            relationshipManagerService.save(relationshipManager);

            System.out.println("Relationship manager saved");
        }

    }


}

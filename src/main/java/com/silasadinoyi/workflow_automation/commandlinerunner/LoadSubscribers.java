package com.silasadinoyi.workflow_automation.commandlinerunner;

import com.silasadinoyi.workflow_automation.entity.Subscribers;
import com.silasadinoyi.workflow_automation.service.SubscribersService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
@Component
public class LoadSubscribers implements CommandLineRunner {
    private final SubscribersService subscribersService;
    private final PasswordEncoder passwordEncoder;

    public LoadSubscribers(SubscribersService subscribersService, PasswordEncoder passwordEncoder) {
        this.subscribersService = subscribersService;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        createSubscriberIfNotExists("partner-001", "my-super-secret", "First Partner");
        createSubscriberIfNotExists("partner-002", "another-secret", "Second Partner");
    }

    private void createSubscriberIfNotExists(String clientId, String rawSecret, String name) {
        if (subscribersService.findSubscribers(clientId) == null) {
            Subscribers subscriber = new Subscribers();
            subscriber.setClientId(clientId);
            subscriber.setClientSecret(passwordEncoder.encode(rawSecret)); // 🔐 hashed
            subscriber.setName(name);
            subscriber.setStatus("ACTIVE");
            subscribersService.createSubscriber(subscriber);

            System.out.println("Bootstrapped subscriber: " + clientId);
        }

    }
}

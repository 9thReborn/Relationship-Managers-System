package com.silasadinoyi.workflow_automation.controller;

import com.silasadinoyi.workflow_automation.entity.Subscribers;
import com.silasadinoyi.workflow_automation.repository.SubscribersRepository;
import com.silasadinoyi.workflow_automation.service.SubscribersService;
import com.silasadinoyi.workflow_automation.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class SubscriberAuthController {
    private final SubscribersService subscribersService;
    @Autowired
    private PasswordEncoder passwordEncoder;

    public SubscriberAuthController(SubscribersService subscribersService) {
        this.subscribersService = subscribersService;
    }

    @PostMapping("/generate-token")
    public ResponseEntity<?> login(@RequestParam String clientId,
                                   @RequestParam String clientSecret,
                                   @RequestParam String rmCode) {
        Subscribers subscriber = subscribersService.authenticate(clientId, clientSecret, rmCode);

        if (subscriber == null || !passwordEncoder.matches(clientSecret, subscriber.getClientSecret())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
        }


        // Build JWT
        String token = JwtUtil.generateToken(
                subscriber.getClientId(),
                Map.of("subscriberName", subscriber.getName(),
                        "role", "SUBSCRIBER",
                        "rmCode", rmCode)
        );

        return ResponseEntity.ok(Map.of("token", token));
    }
}

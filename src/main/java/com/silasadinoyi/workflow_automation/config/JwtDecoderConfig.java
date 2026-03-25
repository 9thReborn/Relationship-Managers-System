//package com.silasadinoyi.workflow_automation.config;
//
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.oauth2.jwt.JwtDecoder;
//import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
//
//import java.nio.charset.StandardCharsets;
//
//@Configuration
//public class JwtDecoderConfig {
//    @Value("${security.jwt.secret}")
//    private String secret;
//
//    @Bean
//    public JwtDecoder jwtDecoder() {
//        byte[] keyBytes = secret.getBytes(StandardCharsets.UTF_8);
//        javax.crypto.spec.SecretKeySpec key = new javax.crypto.spec.SecretKeySpec(keyBytes, "HmacSHA256");
//        return NimbusJwtDecoder.withSecretKey(key).build();
//    }
//}

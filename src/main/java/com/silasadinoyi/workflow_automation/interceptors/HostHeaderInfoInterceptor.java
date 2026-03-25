package com.silasadinoyi.workflow_automation.interceptors;

import com.silasadinoyi.workflow_automation.dto.HostHeaderInfo;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Component
public class HostHeaderInfoInterceptor implements HandlerInterceptor {

    static final String REQUEST_TYPE = "REQUEST-TYPE";
    static final String SOURCE_CHANNEL_ID_HEADER = "X-CHANNEL-ID";
    static final String REQUEST_ID_HEADER = "X-REQUEST-ID";
    static final String COUNTRY_HEADER = "COUNTRY";
    static final String HOST_HEADER_INFO = "hostHeaderInfo";
    private static final String API_KEY_HEADER = "X-API-KEY";

    @Value("${secret.key}")
    private String EXPECTED_API_KEY;

    @Value("${default.country.value}")
    private String defaultCountryValue;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws IOException {

        String apiKey = request.getHeader(API_KEY_HEADER);
        if (!EXPECTED_API_KEY.equals(apiKey)) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Invalid API Key");
            return false; // stop request
        }

//        String requestId = request.getHeader(REQUEST_ID_HEADER);
//        if (requestId == null || requestId.isBlank()) {
//            requestId = UUID.randomUUID().toString();
//        }
//
//        String sourceChannelId = request.getHeader(SOURCE_CHANNEL_ID_HEADER);
//        if (sourceChannelId == null || sourceChannelId.isBlank()) {
//            sourceChannelId = "API_GATEWAY";
//        }
//
//        String country = request.getHeader(COUNTRY_HEADER);
//        if (country == null || country.isBlank()) {
//            country = defaultCountryValue.toUpperCase();
//        }

        String requestId = Optional.ofNullable(request.getHeader(REQUEST_ID_HEADER))
                .filter(h -> !h.isBlank())
                .orElse(UUID.randomUUID().toString());

        String sourceChannelId = Optional.ofNullable(request.getHeader(SOURCE_CHANNEL_ID_HEADER))
                .filter(h -> !h.isBlank())
                .orElse("API_GATEWAY");

        String requestType = Optional.ofNullable(request.getHeader(REQUEST_TYPE))
                .filter(h -> !h.isBlank())
                .orElse("REQUEST");

        String country = Optional.ofNullable(request.getHeader(COUNTRY_HEADER))
                .filter(h -> !h.isBlank())
                .orElse(defaultCountryValue.toUpperCase());

        String ipAddress = request.getRemoteAddr();

        HostHeaderInfo headerInfo = HostHeaderInfo.builder()
                .requestId(requestId)
                .requestType(requestType)
                .ipAddress(ipAddress)
                .sourceChannelId(sourceChannelId)
                .country(country)
                .timestamp(LocalDateTime.now())
                .build();

        request.setAttribute(HOST_HEADER_INFO, headerInfo);

        return true;
    }
}


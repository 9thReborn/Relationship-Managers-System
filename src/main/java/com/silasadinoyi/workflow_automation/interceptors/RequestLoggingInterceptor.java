package com.silasadinoyi.workflow_automation.interceptors;

import com.silasadinoyi.workflow_automation.dto.HostHeaderInfo;
import com.silasadinoyi.workflow_automation.entity.SubscriberRequestLog;
import com.silasadinoyi.workflow_automation.repository.SubscriberRequestLogRepository;
import com.silasadinoyi.workflow_automation.util.JwtUtil;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.time.LocalDateTime;

@Component
public class RequestLoggingInterceptor implements HandlerInterceptor {
    private final SubscriberRequestLogRepository requestLogRepository;
    private static final Logger log = LoggerFactory.getLogger(RequestLoggingInterceptor.class);

    public RequestLoggingInterceptor(SubscriberRequestLogRepository requestLogRepository) {
        this.requestLogRepository = requestLogRepository;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        request.setAttribute("startTime", System.currentTimeMillis());

        String token = JwtUtil.extractToken(request);
        String clientId = null;

        Claims claims = JwtUtil.extractClaims(request);

        assert claims != null;
        String role = claims.get("role", String.class);
        String rmCode = claims.get("rmCode", String.class);

        if (token != null) {
            try {
                clientId = JwtUtil.extractClientId(token);
            } catch (Exception e) {
                log.warn("Failed to extract clientId from token", e);
            }
        }

        HostHeaderInfo headerInfo = (HostHeaderInfo) request.getAttribute("hostHeaderInfo");

        if (headerInfo != null) {
            SubscriberRequestLog log = new SubscriberRequestLog();
            log.setRequestId(headerInfo.getRequestId());
            log.setRequestType(headerInfo.getRequestType());
            log.setChannelId(headerInfo.getSourceChannelId());
            log.setCountry(headerInfo.getCountry());
            log.setIpAddress(headerInfo.getIpAddress());
            log.setClientId(clientId);
            log.setRole(role);
            log.setRmCode(rmCode);

            log.setStatus("PENDING");

            requestLogRepository.save(log);

            // Attach logId so service layer can update status later
            request.setAttribute("requestLogId", log.getId());
            request.setAttribute("clientId", clientId);
        }

        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        Object logIdAttr = request.getAttribute("requestLogId");
        Long startTime = (Long) request.getAttribute("startTime");

        long duration = (startTime != null) ? (System.currentTimeMillis() - startTime) : -1;

        if (logIdAttr != null) {
            Long logId = (Long) logIdAttr;
            requestLogRepository.findById(logId).ifPresent(log -> {
                if (ex != null || response.getStatus() == 200) {
                    log.setStatus("SUCCESS");
                } else {
                    log.setStatus("FAILED");
                }
                log.setDurationMs(duration);
                log.setResponseStatus(response.getStatus());
                log.setTimestamp(startTime != null ? startTime : System.currentTimeMillis());
                log.setCreatedAt(LocalDateTime.now());

                requestLogRepository.save(log);
            });
        }
    }
}

package com.silasadinoyi.workflow_automation.interceptors;

import com.silasadinoyi.workflow_automation.util.JwtUtil;
import com.silasadinoyi.workflow_automation.context.TenantContext;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class JwtInterceptor implements HandlerInterceptor {

    private static final Logger log = LoggerFactory.getLogger(JwtInterceptor.class);

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        String token = JwtUtil.extractToken(request);

        if (token == null) {
            log.warn("Missing Authorization header");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return false;
        }

        Claims claims = JwtUtil.validateAndExtractClaims(token);
        if (claims == null) {
            log.warn("Invalid or expired token");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return false;
        }

        // 🧠 Make claims accessible to other interceptors
        request.setAttribute("claims", claims);

        // 🎯 Set tenant context for multi-RM isolation
        String rmCode = claims.get("rmCode", String.class);
        TenantContext.setCurrentRm(rmCode);

        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        // 🧹 Always clear tenant context
        TenantContext.clear();
    }
}
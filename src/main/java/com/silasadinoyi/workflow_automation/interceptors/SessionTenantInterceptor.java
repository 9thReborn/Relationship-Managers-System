package com.silasadinoyi.workflow_automation.interceptors;

import com.silasadinoyi.workflow_automation.entity.RelationshipManager;
import com.silasadinoyi.workflow_automation.context.TenantContext;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class SessionTenantInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        RelationshipManager currentUser = (RelationshipManager) request.getSession().getAttribute("currentUser");
            if (currentUser != null) {
                TenantContext.setCurrentRm(currentUser.getRmCode());
            }
        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response,
                                Object handler, Exception ex) {
        TenantContext.clear();
    }
}

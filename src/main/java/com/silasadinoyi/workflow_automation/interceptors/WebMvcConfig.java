package com.silasadinoyi.workflow_automation.interceptors;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@RequiredArgsConstructor
@Configuration
public class WebMvcConfig implements WebMvcConfigurer {
    private final HostHeaderInfoInterceptor hostHeaderInfoInterceptor;
    private final RequestLoggingInterceptor requestLoggingInterceptor;
    private final LoginInterceptor loginInterceptor;
    private final JwtInterceptor jwtInterceptor;
    private final SessionTenantInterceptor sessionTenantInterceptor;
    private final TenantFilterInterceptor tenantFilterInterceptor;


    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // 1️⃣ JWT - for subscriber APIs
        registry.addInterceptor(jwtInterceptor)
                .addPathPatterns("/api/**")
                .order(0);

        // 2️⃣ Host info enrichment - depends on JWT
        registry.addInterceptor(hostHeaderInfoInterceptor)
                .addPathPatterns("/api/**")
                .excludePathPatterns("/h2-console/**", "/login/**")
                .order(1);

        // 3️⃣ Request logging - depends on clientId from JWT
        registry.addInterceptor(requestLoggingInterceptor)
                .addPathPatterns("/api/**")
                .excludePathPatterns("/h2-console/**", "/login/**")
                .order(2);

        // 4️⃣ Session tenant setup - RM context
        registry.addInterceptor(sessionTenantInterceptor)
                .addPathPatterns("/**")
                .order(3);

        // 5️⃣ Tenant filter - Hibernate-level data isolation
        registry.addInterceptor(tenantFilterInterceptor)
                .addPathPatterns("/dashboard/**", "/customers/**", "/subscribers/**")
                .order(4);

        // 6️⃣ Login protection for UI (RMs)
        registry.addInterceptor(loginInterceptor)
                .addPathPatterns("/**")
                .excludePathPatterns(
                        "/register/rm",
                        "/login/**",
                        "/h2-console/**",
                        "/css/**",
                        "/js/**",
                        "/api/**",
                        "/auth/**",
                        "/error"
                )
                .order(5);
    }

}

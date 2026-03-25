//package com.silasadinoyi.workflow_automation.security;
//
//import com.silasadinoyi.workflow_automation.context.TenantContext;
//import com.silasadinoyi.workflow_automation.dto.HostHeaderInfo;
//import io.jsonwebtoken.Claims;
//import io.jsonwebtoken.Jwts;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.lang.Nullable;
//import org.springframework.security.core.Authentication;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.security.oauth2.jwt.Jwt;
//import org.springframework.stereotype.Component;
//import org.springframework.web.filter.OncePerRequestFilter;
//
//import jakarta.servlet.FilterChain;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import java.io.IOException;
//import java.time.LocalDateTime;
//import java.util.Date;
//import java.util.UUID;
//
///**
// * Runs once per request after Spring Security has validated the JWT (when using oauth2ResourceServer).
// * Extracts claims, sets TenantContext (rm-code), and attaches hostHeaderInfo/request attributes for downstream interceptors.
// */
//@Component
//public class JwtRequestFilter extends OncePerRequestFilter {
//
//    private static final Logger log = LoggerFactory.getLogger(JwtRequestFilter.class);
//
//    public static final String HOST_HEADER_INFO_ATTR = "hostHeaderInfo";
//    public static final String CLAIMS_ATTR = "claims";
//
//    @Override
//    protected void doFilterInternal(HttpServletRequest request,
//                                    HttpServletResponse response,
//                                    FilterChain filterChain) throws ServletException, IOException {
//
//        try {
//            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
//
//            if (auth != null && auth.isAuthenticated() && auth.getPrincipal() instanceof Jwt jwt) {
//                // jwt is a fully validated token (signature + expiry) since Spring Security validated it
//                Claims claims = mapJwtToClaims(jwt); // helper - convert Jwt -> Claims-like map object (or use Jwt directly)
//                // Attach to request for compat with older code expecting Claims
//                request.setAttribute(CLAIMS_ATTR, claims);
//
//                // set tenant context (rm-code)
//                String rmCode = getClaimAsString(jwt, "rm-code");
//                if (rmCode != null) {
//                    TenantContext.setCurrentRm(rmCode);
//                }
//
//                // Build HostHeaderInfo (you can also keep your HostHeaderInfoInterceptor; this is optional)
//                HostHeaderInfo headerInfo = HostHeaderInfo.builder()
//                        .requestId(getClaimAsString(jwt, "x-request-id", UUID.randomUUID().toString()))
//                        .requestType("FETCH_CUSTOMER")
//                        .ipAddress(request.getRemoteAddr())
//                        .sourceChannelId(getClaimAsString(jwt, "source-channel", "API"))
//                        .country(getClaimAsString(jwt, "country", "NIGERIA"))
//                        .timestamp(LocalDateTime.now())
//                        .build();
//                request.setAttribute(HOST_HEADER_INFO_ATTR, headerInfo);
//            }
//
//            // continue filter chain (and then MVC interceptors/processors run)
//            filterChain.doFilter(request, response);
//
//        } finally {
//            // always clear tenant context at the end of request
//            TenantContext.clear();
//        }
//    }
//
//    @Nullable
//    private String getClaimAsString(Jwt jwt, String name) {
//        return getClaimAsString(jwt, name, null);
//    }
//
//    @Nullable
//    private String getClaimAsString(Jwt jwt, String name, @Nullable String defaultValue) {
//        Object val = jwt.getClaim(name);
//        if (val == null) return defaultValue;
//        return String.valueOf(val);
//    }
//
//    /**
//     * Convert org.springframework.security.oauth2.jwt.Jwt into io.jsonwebtoken.Claims-like structure or a simple wrapper.
//     * If you prefer, attach the Jwt object directly:
//     * request.setAttribute("jwt", jwt);
//     * But older code expecting io.jsonwebtoken.Claims will need adaptation.
//     */
//    private Claims mapJwtToClaims(Jwt jwt) {
//        Claims claims = Jwts.claims();
//        claims.putAll(jwt.getClaims());
//        claims.setSubject(jwt.getSubject());
//        claims.setIssuedAt(Date.from(jwt.getIssuedAt()));
//        claims.setExpiration(Date.from(jwt.getExpiresAt()));
//        return claims;
//    }
//
//
//    @Override
//    protected boolean shouldNotFilter(HttpServletRequest request) {
//        // If you want to skip this filter for certain paths (login, h2 console, etc.) you can do so here.
//        String path = request.getRequestURI();
//        // example: skip for h2-console and login endpoints
//        return path.startsWith("/h2-console") || path.startsWith("/login") || path.startsWith("/register");
//    }
//}

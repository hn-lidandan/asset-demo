package com.it.asset.infra.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletRequestWrapper;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;
import java.util.Enumeration;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.UUID;

@Component
//@Profile("local")
public class MockPermissionHeaderFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {
        Map<String, String> mockHeaders = new LinkedHashMap<>();
        mockHeaders.put("X-Tenant-Id", "tenant-001");
        mockHeaders.put("X-User-Id", "mock-user-001");
        mockHeaders.put("X-Dept-Id", "dept-001");
        mockHeaders.put("X-Role-Id", "role-admin");
        mockHeaders.put("X-Trace-Id", UUID.randomUUID().toString());
        mockHeaders.put("X-Client-App", "asset-demo");

        HttpServletRequest wrappedRequest = new MockHeaderRequestWrapper(request, mockHeaders);
        filterChain.doFilter(wrappedRequest, response);
    }

    private static class MockHeaderRequestWrapper extends HttpServletRequestWrapper {

        private final Map<String, String> mockHeaders;

        MockHeaderRequestWrapper(HttpServletRequest request, Map<String, String> mockHeaders) {
            super(request);
            this.mockHeaders = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
            this.mockHeaders.putAll(mockHeaders);
        }

        @Override
        public String getHeader(String name) {
            String original = super.getHeader(name);
            if (original != null && !original.isBlank()) {
                return original;
            }
            return mockHeaders.get(name);
        }

        @Override
        public Enumeration<String> getHeaders(String name) {
            String value = getHeader(name);
            if (value == null) {
                return Collections.emptyEnumeration();
            }
            return Collections.enumeration(List.of(value));
        }

        @Override
        public Enumeration<String> getHeaderNames() {
            Set<String> names = new LinkedHashSet<>();
            Enumeration<String> originalNames = super.getHeaderNames();
            while (originalNames.hasMoreElements()) {
                names.add(originalNames.nextElement());
            }
            names.addAll(mockHeaders.keySet());
            return Collections.enumeration(names);
        }
    }
}

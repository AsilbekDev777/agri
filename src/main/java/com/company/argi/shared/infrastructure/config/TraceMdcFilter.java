package com.company.argi.shared.infrastructure.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class TraceMdcFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        // OTel agent W3C trace context bilan span yaratadi. MDC'ga qo'yish:
        String traceId = io.opentelemetry.api.trace.Span.current().getSpanContext().getTraceId();
        String spanId  = io.opentelemetry.api.trace.Span.current().getSpanContext().getSpanId();

        if (traceId != null && !traceId.isBlank() && !"00000000000000000000000000000000".equals(traceId)) {
            MDC.put("traceId", traceId);
        }
        if (spanId != null && !spanId.isBlank() && !"0000000000000000".equals(spanId)) {
            MDC.put("spanId", spanId);
        }

        try {
            filterChain.doFilter(request, response);
        } finally {
            MDC.remove("traceId");
            MDC.remove("spanId");
        }
    }
}

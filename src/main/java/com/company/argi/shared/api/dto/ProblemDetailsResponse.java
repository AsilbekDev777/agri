package com.company.argi.shared.api.dto;

import java.time.Instant;
import java.util.List;

public record ProblemDetailsResponse(
        String type,
        String title,
        Integer status,
        String detail,
        String instance,
        String errorCode,
        String traceId,
        String requestId,
        Instant timestamp,
        List<Violation> violations
) {
    public record Violation(String field, String message) {}
}

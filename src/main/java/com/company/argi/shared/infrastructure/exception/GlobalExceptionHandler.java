package com.company.argi.shared.infrastructure.exception;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;
import com.company.argi.shared.api.dto.ProblemDetailsResponse;
import com.company.argi.shared.api.dto.ProblemDetailsResponse.Violation;
import org.slf4j.MDC;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.time.Instant;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ProblemDetailsResponse> handleValidation(MethodArgumentNotValidException ex, HttpServletRequest req) {
        List<Violation> violations = ex.getBindingResult().getFieldErrors().stream()
                .map(this::toViolation)
                .toList();

        return problem(req, HttpStatus.BAD_REQUEST,
                "Validation failed",
                "Request validation failed",
                "SRV-400-VAL",
                violations);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ProblemDetailsResponse> handleConstraint(ConstraintViolationException ex, HttpServletRequest req) {
        List<Violation> violations = ex.getConstraintViolations().stream()
                .map(v -> new Violation(v.getPropertyPath().toString(), v.getMessage()))
                .toList();

        return problem(req, HttpStatus.BAD_REQUEST,
                "Validation failed",
                "Request validation failed",
                "SRV-400-VAL",
                violations);
    }

    @ExceptionHandler({HttpMessageNotReadableException.class, MethodArgumentTypeMismatchException.class})
    public ResponseEntity<ProblemDetailsResponse> handleBadRequest(Exception ex, HttpServletRequest req) {
        return problem(req, HttpStatus.BAD_REQUEST,
                "Bad request",
                "Malformed request",
                "SRV-400-REQ",
                null);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ProblemDetailsResponse> handleGeneric(Exception ex, HttpServletRequest req) {
        return problem(req, HttpStatus.INTERNAL_SERVER_ERROR,
                "Internal error",
                "Unexpected error",
                "SRV-500-INT",
                null);
    }

    private Violation toViolation(FieldError fe) {
        return new Violation(fe.getField(), fe.getDefaultMessage());
    }

    private ResponseEntity<ProblemDetailsResponse> problem(
            HttpServletRequest req,
            HttpStatus status,
            String title,
            String detail,
            String errorCode,
            List<Violation> violations
    ) {
        String requestId = MDC.get("requestId"); // RequestIdFilter MDC qo‘ygan bo‘ladi

        ProblemDetailsResponse body = new ProblemDetailsResponse(
                "about:blank",
                title,
                status.value(),
                detail,
                req.getRequestURI(),
                errorCode,
                null,          // traceId keyingi bosqichda (OTel) qo‘shiladi
                requestId,
                Instant.now(),
                violations
        );

        return ResponseEntity.status(status)
                .contentType(MediaType.valueOf("application/problem+json"))
                .body(body);
    }
}

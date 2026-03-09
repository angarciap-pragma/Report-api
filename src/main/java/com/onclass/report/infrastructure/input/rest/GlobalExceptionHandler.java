package com.onclass.report.infrastructure.input.rest;

import com.onclass.report.domain.exception.ConflictException;
import com.onclass.report.domain.exception.ErrorCode;
import com.onclass.report.domain.exception.NotFoundException;
import com.onclass.report.domain.exception.ValidationException;
import com.onclass.report.infrastructure.input.rest.dto.response.ErrorResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.support.WebExchangeBindException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ServerWebExchange;

import java.time.Instant;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(
            ValidationException exception,
            ServerWebExchange exchange
    ) {
        log.warn("Validation error on path='{}': {}", exchange.getRequest().getPath().value(), exception.getMessage());
        ErrorResponse response = new ErrorResponse(
                Instant.now(),
                HttpStatus.BAD_REQUEST.value(),
                exception.getErrorCode().name(),
                exception.getMessage(),
                exchange.getRequest().getPath().value()
        );
        return ResponseEntity.badRequest().body(response);
    }

    @ExceptionHandler(ConflictException.class)
    public ResponseEntity<ErrorResponse> handleConflictException(
            ConflictException exception,
            ServerWebExchange exchange
    ) {
        log.warn("Conflict error on path='{}': {}", exchange.getRequest().getPath().value(), exception.getMessage());
        ErrorResponse response = new ErrorResponse(
                Instant.now(),
                HttpStatus.CONFLICT.value(),
                exception.getErrorCode().name(),
                exception.getMessage(),
                exchange.getRequest().getPath().value()
        );
        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFoundException(
            NotFoundException exception,
            ServerWebExchange exchange
    ) {
        log.warn("Not found error on path='{}': {}", exchange.getRequest().getPath().value(), exception.getMessage());
        ErrorResponse response = new ErrorResponse(
                Instant.now(),
                HttpStatus.NOT_FOUND.value(),
                exception.getErrorCode().name(),
                exception.getMessage(),
                exchange.getRequest().getPath().value()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    @ExceptionHandler(WebExchangeBindException.class)
    public ResponseEntity<ErrorResponse> handleWebExchangeBindException(
            WebExchangeBindException exception,
            ServerWebExchange exchange
    ) {
        String message = exception.getFieldErrors().isEmpty()
                ? "Invalid request payload"
                : exception.getFieldErrors().get(0).getDefaultMessage();

        log.warn("Request payload validation error on path='{}': {}", exchange.getRequest().getPath().value(), message);

        ErrorResponse response = new ErrorResponse(
                Instant.now(),
                HttpStatus.BAD_REQUEST.value(),
                ErrorCode.INVALID_REQUEST_PAYLOAD.name(),
                message,
                exchange.getRequest().getPath().value()
        );
        return ResponseEntity.badRequest().body(response);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleUnexpectedException(
            Exception exception,
            ServerWebExchange exchange
    ) {
        log.error("Unexpected error on path='{}': {}", exchange.getRequest().getPath().value(), exception.getMessage(), exception);

        ErrorResponse response = new ErrorResponse(
                Instant.now(),
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "INTERNAL_SERVER_ERROR",
                "Unexpected server error",
                exchange.getRequest().getPath().value()
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }
}

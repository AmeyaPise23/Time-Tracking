package com.example.demo.exception;

import com.example.demo.dto.ApiResponse;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.BadSqlGrammarException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.dao.QueryTimeoutException;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessResourceFailureException;

import java.util.List;
import java.util.stream.Collectors;

import jakarta.servlet.http.HttpServletRequest;

import lombok.extern.slf4j.Slf4j;

//exception/GlobalExceptionHandler.java
@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

	private static final org.slf4j.Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<?>> handleValidationErrors(MethodArgumentNotValidException ex) {
        List<String> errors = ex.getBindingResult().getFieldErrors().stream()
                .map(err -> err.getField() + ": " + err.getDefaultMessage()).toList();

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(ApiResponse.error("Validation Failed", errors));
    }

	// ── 404 ──
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ApiResponse<Void>> handleNotFound(ResourceNotFoundException ex) {
		log.warn("Resource not found: {}", ex.getMessage());
		return ResponseEntity.status(HttpStatus.NOT_FOUND)
				.body(ApiResponse.error(ex.getMessage(), "RESOURCE_NOT_FOUND"));
	}

	// ── 503 — DB is down ──
	@ExceptionHandler(DataAccessResourceFailureException.class)
	public ResponseEntity<ApiResponse<Void>> handleDbDown(DataAccessResourceFailureException ex) {
		log.error("Database unreachable", ex);
		return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
				.body(ApiResponse.error("Database temporarily unavailable. Try again shortly.", "DB_UNAVAILABLE"));
	}

	// ── 409 — Duplicate key / constraint violation ──
	@ExceptionHandler(DuplicateKeyException.class)
	public ResponseEntity<ApiResponse<Void>> handleDuplicate(DuplicateKeyException ex) {
		log.warn("Duplicate key violation: {}", ex.getMessage());
		return ResponseEntity.status(HttpStatus.CONFLICT)
				.body(ApiResponse.error("Record already exists.", "DUPLICATE_RECORD"));
	}

	// ── Query timed out ──
	@ExceptionHandler(QueryTimeoutException.class)
	public ResponseEntity<ApiResponse<Void>> handleTimeout(QueryTimeoutException ex) {
		log.error("Query timed out: {}", ex.getMessage());
		return ResponseEntity.status(HttpStatus.GATEWAY_TIMEOUT)
				.body(ApiResponse.error("Request took too long. Please try again.", "QUERY_TIMEOUT"));
	}

	// ── Bad SQL (developer mistake) — caught so it doesn't leak ──
	@ExceptionHandler(BadSqlGrammarException.class)
	public ResponseEntity<ApiResponse<Void>> handleBadSql(BadSqlGrammarException ex) {
		log.error("Bad SQL Grammar — FIX IMMEDIATELY: {}", ex.getSql(), ex);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.body(ApiResponse.error("Internal error. Our team has been notified.", "INTERNAL_ERROR"));
	}

	// ── Custom DB exception ──
	@ExceptionHandler(DatabaseException.class)
	public ResponseEntity<ApiResponse<Void>> handleDatabaseException(DatabaseException ex) {
		log.error("Database error during operation [{}]: {}", ex.getOperation(), ex.getMessage(), ex);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.body(ApiResponse.error("A database error occurred.", "DB_ERROR"));
	}

	// ── Catch-all — NEVER let a raw 500 reach the client ──
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ApiResponse<Void>> handleAll(Exception ex, HttpServletRequest req) {
		log.error("Unhandled exception at [{}]: ", req.getRequestURI(), ex);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.body(ApiResponse.error("Unexpected error. Our team has been notified.", "INTERNAL_ERROR"));
	}

}

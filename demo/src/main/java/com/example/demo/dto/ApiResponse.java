package com.example.demo.dto;

import java.time.Instant;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;   // ✅ add this
import lombok.Builder;
import lombok.Data;

@Data
@Builder(toBuilder = true)
@NoArgsConstructor   
@AllArgsConstructor   
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {

    private boolean success;
    private String message;
    private String errorCode;
    private T data;
    private PageMeta pagination;
    private Instant timestamp;
    private String errorDetail;
    private List<String> validationErrors;

    public static <T> ApiResponse<T> ok(T data) {
        return ApiResponse.<T>builder()
            .success(true)
            .data(data)
            .timestamp(Instant.now())
            .build();
    }

    public static <T> ApiResponse<T> ok(T data, PageMeta pagination) {
        return ApiResponse.<T>builder()
            .success(true)
            .data(data)
            .pagination(pagination)
            .timestamp(Instant.now())
            .build();
    }

 // For standard string errors
    public static <T> ApiResponse<T> error(String message, String errorDetail) {
        ApiResponse<T> response = new ApiResponse<>();
        response.message = message;
        response.errorDetail = errorDetail;
        return response;
    }

    // For validation lists
    public static <T> ApiResponse<T> error(String message, List<String> errorDetails) {
        ApiResponse<T> response = new ApiResponse<>();
        response.message = message;
        response.validationErrors = errorDetails;
        return response;
    }

    @Data
    @Builder
    @NoArgsConstructor   // ✅ add here too
    @AllArgsConstructor
    public static class PageMeta {
        private int page;
        private int size;
        private long totalElements;
        private int totalPages;
    }
}
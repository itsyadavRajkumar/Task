package com.task.payload;

import org.springframework.http.HttpStatus;

import java.time.Instant;

public final class ResponseBuilder {

    private ResponseBuilder() {
    }

    private static String nowTimestamp() {
        return Instant.now().toString(); // ISO-8601 timestamp, used as referenceId
    }

    public static <T> ResponseDto<T> success(T data, String message) {
        return ResponseDto.<T>builder()
                .data(data)
                .status("SUCCESS")
                .statusCode(String.valueOf(HttpStatus.OK.value()))
                .statusMessage(message)
                .referenceId(nowTimestamp())
                .build();
    }

    public static <T> ResponseDto<T> created(T data, String message) {
        return ResponseDto.<T>builder()
                .data(data)
                .status("SUCCESS")
                .statusCode(String.valueOf(HttpStatus.CREATED.value()))
                .statusMessage(message)
                .referenceId(nowTimestamp())
                .build();
    }

    public static ResponseDto<?> failure(HttpStatus httpStatus, String message) {
        return ResponseDto.builder()
                .status("FAILURE")
                .statusCode(String.valueOf(httpStatus.value()))
                .statusMessage(message)
                .referenceId(nowTimestamp())
                .build();
    }

    // Generic wrapper so we can set status/message depending on returned HttpStatus
    public static <T> ResponseDto<T> wrapWithStatus(T data, HttpStatus status, String message) {
        return ResponseDto.<T>builder()
                .data(data)
                .status(status.is2xxSuccessful() ? "SUCCESS" : "FAILURE")
                .statusCode(String.valueOf(status.value()))
                .statusMessage(message == null ? status.getReasonPhrase() : message)
                .referenceId(nowTimestamp())
                .build();
    }
}
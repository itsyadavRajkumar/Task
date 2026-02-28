package com.task.payload;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ResponseDto<T> {
    private T data;
    private String status;         // e.g. "SUCCESS" / "FAILURE"
    private String statusCode;     // HTTP status code as string, e.g. "200"
    private String statusMessage;
    private String referenceId;    // ISO instant string, e.g. 2026-02-28T12:34:55.123Z
}
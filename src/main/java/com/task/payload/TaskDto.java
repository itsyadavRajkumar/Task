package com.task.payload;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class TaskDto {
    private Long id;
    @NotBlank(message = "Subject is required!")
    @Size(max = 100, message = "Subject must not exceed 100 characters")
    private String subject;
    @NotBlank(message = "Message is required!")
    @Size(max = 500, message = "Message must not exceed 500 characters")
    private String message;
    private Long version;
}

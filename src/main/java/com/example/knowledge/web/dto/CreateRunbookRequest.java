package com.example.knowledge.web.dto;


import javax.validation.constraints.NotBlank;
import lombok.Data;


@Data
public class CreateRunbookRequest {
    private Long serviceId;
    @NotBlank
    private String title;
    private String markdown;
    private String severity;
}
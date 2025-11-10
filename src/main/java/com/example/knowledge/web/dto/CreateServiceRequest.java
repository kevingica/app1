package com.example.knowledge.web.dto;


import javax.validation.constraints.NotBlank;
import lombok.Data;


@Data
public class CreateServiceRequest {
    @NotBlank
    private String name;
    private String owner;
    private String description;
}
package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;

public record JobDto(
    Long id,
    @NotBlank(message = "Job title is required")
    String title,
    @NotBlank(message = "Company is required")
    String company,
    @NotBlank(message = "Location is required")
    String location,
    String salary,
    String experience,
    String skills,
    String description,
    String originalUrl,
    LocalDateTime postedDate
) {}

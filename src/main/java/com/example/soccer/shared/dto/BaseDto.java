package com.example.soccer.shared.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class BaseDto {
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

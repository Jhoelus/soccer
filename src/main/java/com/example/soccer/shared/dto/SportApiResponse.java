package com.example.soccer.shared.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SportApiResponse<T> {
    private Long success;
    private T result;
}

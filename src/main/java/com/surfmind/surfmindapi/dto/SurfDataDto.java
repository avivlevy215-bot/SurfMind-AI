package com.surfmind.surfmindapi.dto;

import lombok.Data;

@Data
public class SurfDataDto {
    private double waveHeight;
    private double windSpeed;
    private String swellDirection;
}

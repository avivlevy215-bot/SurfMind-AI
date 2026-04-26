package com.surfmind.surfmindapi.dto;

import lombok.Data;

@Data
public class LocationRequest {
    private double lat;
    private double lng;
    private String spotName;
}

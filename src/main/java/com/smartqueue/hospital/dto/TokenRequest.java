package com.smartqueue.hospital.dto;

import lombok.Data;

@Data
public class TokenRequest {
    private String patientName;
    private boolean emergency;
}
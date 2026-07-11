package com.smartqueue.hospital.dto;

import lombok.Data;

@Data
public class LoginRequest {
    private String email;
    private String password;
}
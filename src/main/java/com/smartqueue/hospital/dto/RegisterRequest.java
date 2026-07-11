package com.smartqueue.hospital.dto;

import com.smartqueue.hospital.entity.Role;
import lombok.Data;

@Data
public class RegisterRequest {
    private String email;
    private String password;
    private String fullName;
    private Role role;
}
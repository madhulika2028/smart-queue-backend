package com.smartqueue.hospital.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "tokens")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Token {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String tokenNumber;

    private String patientName;

    private boolean isEmergency = false;

    @Enumerated(EnumType.STRING)
    private TokenStatus status;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;

    private LocalDateTime createdAt;

    private LocalDateTime servedAt;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    public String getHospitalName() {
        return department != null && department.getHospital() != null
                ? department.getHospital().getName() : null;
    }

    public String getDepartmentName() {
        return department != null ? department.getName() : null;
    }
}
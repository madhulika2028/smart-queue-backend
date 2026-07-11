package com.smartqueue.hospital.repository;

import com.smartqueue.hospital.entity.User;
import com.smartqueue.hospital.entity.Department;
import com.smartqueue.hospital.entity.Token;
import com.smartqueue.hospital.entity.TokenStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TokenRepository extends JpaRepository<Token, Long> {

    List<Token> findByDepartmentAndStatusOrderByIsEmergencyDescCreatedAtAsc(
            Department department, TokenStatus status);

    List<Token> findByDepartmentId(Long departmentId);
    List<Token> findByUserOrderByCreatedAtDesc(User user);

    long countByDepartmentAndStatus(Department department, TokenStatus status);
    long countByDepartmentAndCreatedAtAfter(Department department, LocalDateTime dateTime);
}
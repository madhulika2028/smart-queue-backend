package com.smartqueue.hospital.service;

import com.smartqueue.hospital.entity.Department;
import com.smartqueue.hospital.entity.Token;
import com.smartqueue.hospital.entity.TokenStatus;
import com.smartqueue.hospital.repository.DepartmentRepository;
import com.smartqueue.hospital.repository.TokenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.smartqueue.hospital.entity.User;
import com.smartqueue.hospital.repository.UserRepository;
import com.smartqueue.hospital.security.SecurityUtil;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TokenService {

    private final UserRepository userRepository;
    private final TokenRepository tokenRepository;
    private final DepartmentRepository departmentRepository;

    private String generateTokenNumber(Department department) {
        String prefix = department.getName().substring(0, 1).toUpperCase();

        long countToday = tokenRepository.countByDepartmentAndCreatedAtAfter(
                department, LocalDate.now().atStartOfDay());

        return prefix + "-" + String.format("%02d", countToday + 1);
    }

    public Token createToken(Long departmentId, String patientName, boolean isEmergency) {
        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new RuntimeException("Department not found with id: " + departmentId));

        String email = SecurityUtil.getCurrentUserEmail();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Token token = new Token();
        token.setTokenNumber(generateTokenNumber(department));
        token.setPatientName(patientName);
        token.setEmergency(isEmergency);
        token.setStatus(TokenStatus.WAITING);
        token.setDepartment(department);
        token.setUser(user);
        token.setCreatedAt(LocalDateTime.now());

        return tokenRepository.save(token);
    }

    public Token callNext(Long departmentId) {
        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new RuntimeException("Department not found with id: " + departmentId));

        List<Token> waitingTokens = tokenRepository
                .findByDepartmentAndStatusOrderByIsEmergencyDescCreatedAtAsc(department, TokenStatus.WAITING);

        if (waitingTokens.isEmpty()) {
            throw new RuntimeException("No patients are currently waiting in this department.");
        }

        Token nextToken = waitingTokens.get(0);
        nextToken.setStatus(TokenStatus.SERVING);

        return tokenRepository.save(nextToken);
    }

    public Token completeToken(Long tokenId) {
        Token token = tokenRepository.findById(tokenId)
                .orElseThrow(() -> new RuntimeException("Token not found with id: " + tokenId));

        token.setStatus(TokenStatus.DONE);
        token.setServedAt(LocalDateTime.now());

        return tokenRepository.save(token);
    }

    public int estimateWaitMinutes(Long tokenId) {
        Token token = tokenRepository.findById(tokenId)
                .orElseThrow(() -> new RuntimeException("Token not found with id: " + tokenId));

        Department department = token.getDepartment();

        List<Token> waitingTokens = tokenRepository
                .findByDepartmentAndStatusOrderByIsEmergencyDescCreatedAtAsc(department, TokenStatus.WAITING);

        int position = waitingTokens.indexOf(token);

        if (position == -1) {
            return 0;
        }

        return position * department.getAvgServiceTimeMinutes();
    }

    public List<Token> getMyTokens() {
        String email = SecurityUtil.getCurrentUserEmail();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return tokenRepository.findByUserOrderByCreatedAtDesc(user);
    }

    public int getQueuePosition(Long tokenId) {
        Token token = tokenRepository.findById(tokenId)
                .orElseThrow(() -> new RuntimeException("Token not found with id: " + tokenId));

        if (token.getStatus() != TokenStatus.WAITING) {
            return 0;
        }

        List<Token> waitingTokens = tokenRepository
                .findByDepartmentAndStatusOrderByIsEmergencyDescCreatedAtAsc(token.getDepartment(), TokenStatus.WAITING);

        int index = waitingTokens.indexOf(token);
        return index == -1 ? 0 : index + 1; // 1-based: "you are #N in line"
    }

    public Token cancelToken(Long tokenId) {
        Token token = tokenRepository.findById(tokenId)
                .orElseThrow(() -> new RuntimeException("Token not found with id: " + tokenId));

        token.setStatus(TokenStatus.CANCELLED);
        return tokenRepository.save(token);
    }

    public List<Token> getDepartmentQueue(Long departmentId) {
        return tokenRepository.findByDepartmentId(departmentId);
    }
}
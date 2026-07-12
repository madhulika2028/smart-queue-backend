package com.smartqueue.hospital.controller;

import com.smartqueue.hospital.dto.TokenRequest;
import com.smartqueue.hospital.entity.Token;
import com.smartqueue.hospital.service.TokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class TokenController {

    private final TokenService tokenService;

    @PostMapping("/departments/{departmentId}/tokens")
    public Token createToken(@PathVariable Long departmentId, @RequestBody TokenRequest request) {
        return tokenService.createToken(departmentId, request.getPatientName(), request.isEmergency());
    }

    @PutMapping("/departments/{departmentId}/next")
    public Token callNext(@PathVariable Long departmentId) {
        return tokenService.callNext(departmentId);
    }

    @PutMapping("/tokens/{tokenId}/complete")
    public Token completeToken(@PathVariable Long tokenId) {
        return tokenService.completeToken(tokenId);
    }

    @GetMapping("/tokens/{tokenId}/wait-time")
    public int getEstimatedWaitTime(@PathVariable Long tokenId) {
        return tokenService.estimateWaitMinutes(tokenId);
    }

    @GetMapping("/tokens/my")
    public List<Token> getMyTokens() {
        return tokenService.getMyTokens();
    }

    @GetMapping("/tokens/{tokenId}/position")
    public int getQueuePosition(@PathVariable Long tokenId) {
        return tokenService.getQueuePosition(tokenId);
    }

    @PutMapping("/tokens/{tokenId}/cancel")
    public Token cancelToken(@PathVariable Long tokenId) {
        return tokenService.cancelToken(tokenId);
    }
}
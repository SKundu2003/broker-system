package com.brokersystem.controller;

import com.brokersystem.dto.request.agent.AgentPostRequest;
import com.brokersystem.dto.response.agent.AgentPostResponse;
import com.brokersystem.service.agent.AgentPostService;
import com.brokersystem.service.auth.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/agent-posts")
@RequiredArgsConstructor
public class AgentPostController {

    private final AgentPostService agentPostService;
    private final AuthService authService;

    @PostMapping
    public ResponseEntity<AgentPostResponse> createAgentPost(
            @AuthenticationPrincipal String phone,
            @Valid @RequestBody AgentPostRequest request) {
        Long userId = authService.getUserIdByPhone(phone);
        return ResponseEntity.ok(agentPostService.createPost(userId, request));
    }
}

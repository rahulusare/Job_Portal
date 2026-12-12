package com.jobportal.controller;

import com.jobportal.service.PortalService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController @RequiredArgsConstructor
public class ApiAuthController {
    private final PortalService service;

    @PostMapping(value = "/api/login", consumes = "application/json")
    ResponseEntity<Void> login(@RequestBody Map<String, String> body, HttpServletRequest request) {
        var user = service.authenticate(body.getOrDefault("email", ""), body.getOrDefault("password", ""));
        if (user.isEmpty()) return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        AuthController.startSession(request, user.get());
        return ResponseEntity.ok().build();
    }
}

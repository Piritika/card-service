package ru.tearose.cardservice.integration.controller;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.tearose.cardservice.model.dto.JwtAuthenticationResponse;
import ru.tearose.cardservice.model.dto.LoginRequest;
import ru.tearose.cardservice.model.dto.RegisterRequest;
import ru.tearose.cardservice.model.entity.User;
import ru.tearose.cardservice.service.process.AuthenticationService;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/auth")
public class AuthenticationController {

    private final AuthenticationService authenticationService;

    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody RegisterRequest registerRequest) {
        log.info("register start");
        return ResponseEntity.ok(authenticationService.register(registerRequest));
    }

    @PostMapping("/login")
    public ResponseEntity<JwtAuthenticationResponse> login(@RequestBody LoginRequest loginRequest) {
        log.info("login start");
        return ResponseEntity.ok(authenticationService.login(loginRequest));
    }
}



























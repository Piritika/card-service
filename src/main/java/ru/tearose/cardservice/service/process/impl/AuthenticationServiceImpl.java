package ru.tearose.cardservice.service.process.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import ru.tearose.cardservice.model.dto.JwtAuthenticationResponse;
import ru.tearose.cardservice.model.dto.LoginRequest;
import ru.tearose.cardservice.model.dto.RegisterRequest;
import ru.tearose.cardservice.model.entity.User;
import ru.tearose.cardservice.model.enums.RoleEnum;
import ru.tearose.cardservice.repository.UserRepository;
import ru.tearose.cardservice.service.process.AuthenticationService;
import ru.tearose.cardservice.service.process.JwtService;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthenticationServiceImpl implements AuthenticationService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public User register(RegisterRequest registerRequest) {
        try {
            User user = new User();
            log.info("register user");

            user.setFirstName(registerRequest.getFirstName());
            user.setLastName(registerRequest.getLastName());
            user.setEmail(registerRequest.getEmail());
            user.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
            user.setRoles(RoleEnum.USER);

            return userRepository.save(user);
        } catch (Exception e) {
            log.error("AuthenticationServiceImpl.register error: ", e);
            throw e;
        }


    }

    public JwtAuthenticationResponse login(LoginRequest loginRequest) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                loginRequest.getEmail(),
                loginRequest.getPassword())
        );

        var user = userRepository.findByEmail(loginRequest.getEmail()).orElseThrow(() -> new IllegalArgumentException("Invalid username or password"));
        var jwt = jwtService.generateToken(user);

        JwtAuthenticationResponse jwtAuthenticationResponse = new JwtAuthenticationResponse();
        jwtAuthenticationResponse.setToken(jwt);
        return jwtAuthenticationResponse;
    }
}

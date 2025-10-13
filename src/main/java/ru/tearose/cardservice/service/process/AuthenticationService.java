package ru.tearose.cardservice.service.process;

import ru.tearose.cardservice.model.dto.JwtAuthenticationResponse;
import ru.tearose.cardservice.model.dto.LoginRequest;
import ru.tearose.cardservice.model.dto.RegisterRequest;
import ru.tearose.cardservice.model.entity.User;

public interface AuthenticationService {

    User register(RegisterRequest registerRequest);

    JwtAuthenticationResponse login(LoginRequest loginRequest);
}

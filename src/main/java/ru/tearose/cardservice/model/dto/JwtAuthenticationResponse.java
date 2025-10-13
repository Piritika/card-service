package ru.tearose.cardservice.model.dto;

import lombok.Data;

@Data
public class JwtAuthenticationResponse {
    private String token;
}

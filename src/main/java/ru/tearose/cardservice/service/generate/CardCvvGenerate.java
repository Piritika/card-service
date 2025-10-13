package ru.tearose.cardservice.service.generate;

import org.springframework.stereotype.Component;

import java.security.SecureRandom;

@Component
public class CardCvvGenerate {

    private final SecureRandom random = new SecureRandom();

    public String generate() {
        int cvv = random.nextInt(900) + 100;
        return String.format("%03d", cvv);
    }
}

package ru.tearose.cardservice.service.generate;

import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class ExpiryDateGenerator {

    public LocalDate generate() {
        return LocalDate.now().plusYears(3);
    }
}

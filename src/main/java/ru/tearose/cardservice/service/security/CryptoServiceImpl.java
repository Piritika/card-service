package ru.tearose.cardservice.service.security;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class CryptoServiceImpl implements CryptoService {

    @Override
    public String encrypt(String value) {
        // TODO
        return value;
    }

    @Override
    public String decrypt(String value) {
        // TODO
        return value;
    }
}

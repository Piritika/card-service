package ru.tearose.cardservice.service.security;

public interface CryptoService {

    String encrypt(String value);

    String decrypt(String value);
}

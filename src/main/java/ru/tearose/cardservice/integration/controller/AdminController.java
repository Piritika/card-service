package ru.tearose.cardservice.integration.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.tearose.cardservice.model.dto.CreateAccountRequestDto;
import ru.tearose.cardservice.model.dto.CreateCardRequestDto;
import ru.tearose.cardservice.service.process.AdminService;

import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/api/v1/admin")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    @PostMapping("/createCard")
    public ResponseEntity<Void> createCard(@RequestBody CreateCardRequestDto request) {

        log.info("createCard request: {}", request);

        adminService.addNewCard(request);
        log.info("createCard response OK");
        MDC.clear();

        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PostMapping("/createAccount")
    public ResponseEntity<Void> createAccount(@RequestBody CreateAccountRequestDto request) {

        log.info("createAccount request: {}", request);

        adminService.addNewAccount(request);
        log.info("createAccount response OK");
        MDC.clear();

        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PatchMapping("/activeCard/{cardId}")
    public ResponseEntity<Void> activeUserCard(@PathVariable(name = "cardId") UUID cardId) {
        log.info("activeUserCard request cardId: {}", cardId);

        adminService.activeClientCard(cardId);
        log.info("activeUserCard response OK");
        MDC.clear();

        return new ResponseEntity<>(HttpStatus.OK);
    }

    @DeleteMapping("/deleteCard/{cardId}")
    public ResponseEntity<Void> deleteCard (@PathVariable(name = "cardId") UUID cardId) {
        log.info("deleteCard request cardId: {}", cardId);

        adminService.deleteCard(cardId);
        log.info("deleteCard response OK");
        MDC.clear();

        return new ResponseEntity<>(HttpStatus.OK);
    }

}

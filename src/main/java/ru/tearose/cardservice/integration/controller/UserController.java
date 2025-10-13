package ru.tearose.cardservice.integration.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.tearose.cardservice.model.dto.AccountRs;
import ru.tearose.cardservice.model.dto.BalanceRs;
import ru.tearose.cardservice.model.dto.CardsRs;
import ru.tearose.cardservice.model.dto.TransferRequest;
import ru.tearose.cardservice.service.process.UserService;

import java.util.UUID;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/user")
public class UserController {

    private final UserService userService;

    @GetMapping("/cards/{userId}")
    public ResponseEntity<CardsRs> getAllCards(
            @PathVariable(name = "userId") UUID userId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "DESC") String direction) {
        log.info("getAllCards request userId: {}, page: {}, size: {}", userId, page, size);

        CardsRs response = userService.getAllCards(userId, page, size, sortBy, direction);
        log.info("getAllCards response: {}", response);
        MDC.clear();

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PatchMapping("/card/{cardId}")
    public ResponseEntity<Void> requestBlockCardById(@PathVariable(name = "cardId") UUID cardId) {
        log.info("requestBlockCardById request cardId: {}", cardId);

        userService.requestBlock(cardId);
        log.info("requestBlockCardById response OK");
        MDC.clear();

        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PostMapping("/transfer")
    public ResponseEntity<Void> transferUserMoney(@RequestBody TransferRequest request) {

        log.info("transferUserMoney request: {}", request);
        userService.transferUserMoney(request);
        MDC.clear();

        return new ResponseEntity<>(HttpStatus.OK);
    }

    @GetMapping("/card/{accountId}")
    public ResponseEntity<BalanceRs> checkAccountBalance(@PathVariable(name = "accountId") UUID accountId) {
        log.info("checkUserBalance request accountId: {}", accountId);

        BalanceRs response = userService.checkUserBalance(accountId);
        MDC.clear();

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/accounts/{userId}")
    public ResponseEntity<AccountRs> getAccounts(@PathVariable(name = "userId") UUID userId) {
        log.info("getAccounts request userId: {}", userId);

        AccountRs response = userService.getAccounts(userId);
        log.info("getAccounts response: {}", response);
        MDC.clear();

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PatchMapping("/blockCard/{cardId}")
    public ResponseEntity<Void> blockUserCard(@PathVariable(name = "cardId") UUID cardId) {
        log.info("blockUserCard request cardId: {}", cardId);

        userService.blockUserCard(cardId);
        log.info("blockUserCard response OK");
        MDC.clear();

        return new ResponseEntity<>(HttpStatus.OK);
    }

}

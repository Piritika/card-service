package ru.tearose.cardservice.integration.controller.handler;

import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import ru.tearose.cardservice.exception.*;
import ru.tearose.cardservice.model.dto.ErrorRs;

import static ru.tearose.cardservice.utils.Constant.ERROR_STATUS;

@Slf4j
@ControllerAdvice
public class ServiceExceptionHandler {

    @ExceptionHandler(exception = AccessDeniedException.class)
    public ResponseEntity<ErrorRs> handleAccessDeniedException(AccessDeniedException exception) {

        var errorRs = new ErrorRs()
                .setCode(403)
                .setStatus(ERROR_STATUS)
                .setMessage(exception.getMessage());

        MDC.clear();
        return new ResponseEntity<>(errorRs, HttpStatus.FORBIDDEN);
    }

    @ExceptionHandler(exception = DbNotFoundException.class)
    public ResponseEntity<ErrorRs> handleCardNotFoundException(DbNotFoundException exception) {

        var errorRs = new ErrorRs()
                .setCode(404)
                .setStatus(ERROR_STATUS)
                .setMessage(exception.getMessage());

        MDC.clear();
        return new ResponseEntity<>(errorRs, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(exception = UserNotFoundException.class)
    public ResponseEntity<ErrorRs> handleUserNotFoundException(UserNotFoundException exception) {

        var errorRs = new ErrorRs()
                .setCode(404)
                .setStatus(ERROR_STATUS)
                .setMessage(exception.getMessage());

        MDC.clear();
        return new ResponseEntity<>(errorRs, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(exception = AccountNotFoundException.class)
    public ResponseEntity<ErrorRs> handleAccountNotFoundException(AccountNotFoundException exception) {

        var errorRs = new ErrorRs()
                .setCode(404)
                .setStatus(ERROR_STATUS)
                .setMessage(exception.getMessage());

        MDC.clear();
        return new ResponseEntity<>(errorRs, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(exception = CardOperationException.class)
    public ResponseEntity<ErrorRs> handleCardOperationException(CardOperationException exception) {

        var errorRs = new ErrorRs()
                .setCode(406)
                .setStatus(ERROR_STATUS)
                .setMessage(exception.getMessage());

        MDC.clear();
        return new ResponseEntity<>(errorRs, HttpStatus.NOT_ACCEPTABLE);
    }

    @ExceptionHandler(exception = CardServiceDbException.class)
    public ResponseEntity<ErrorRs> handleCardServiceDbException(CardServiceDbException exception) {

        var errorRs = new ErrorRs()
                .setCode(406)
                .setStatus(ERROR_STATUS)
                .setMessage(exception.getMessage());

        MDC.clear();
        return new ResponseEntity<>(errorRs, HttpStatus.NOT_ACCEPTABLE);
    }

    @ExceptionHandler(exception = Exception.class)
    public ResponseEntity<ErrorRs> handleException(Exception e) {
        log.error("handleException error: ", e);

        var errorRs = new ErrorRs()
                .setCode(500)
                .setStatus(ERROR_STATUS)
                .setMessage("Internal server error");

        MDC.clear();
        return new ResponseEntity<>(errorRs, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}

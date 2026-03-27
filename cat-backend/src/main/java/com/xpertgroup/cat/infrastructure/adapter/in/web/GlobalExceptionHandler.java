package com.xpertgroup.cat.infrastructure.adapter.in.web;

import com.xpertgroup.cat.domain.exception.UserAlreadyExistsException;
import com.xpertgroup.cat.domain.exception.UserCreationException;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.Date;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserAlreadyExistsException.class)
    public ResponseEntity<ErrorDetails> handleUserAlreadyExistsException(UserAlreadyExistsException ex) {
        ErrorDetails errorDetails = new ErrorDetails(new Date(), "CONFLICT", "USER_ALREADY_EXISTS");
        return new ResponseEntity<>(errorDetails, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(UserCreationException.class)
    public ResponseEntity<ErrorDetails> handleUserCreationException(UserCreationException ex) {
        ErrorDetails errorDetails = new ErrorDetails(new Date(), "SERVICE_UNAVAILABLE", "USER_CREATION_FAILED");
        return new ResponseEntity<>(errorDetails, HttpStatus.SERVICE_UNAVAILABLE);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorDetails> handleValidationException(MethodArgumentNotValidException ex) {
        ErrorDetails errorDetails = new ErrorDetails(new Date(), "BAD_REQUEST", "VALIDATION_FAILED");
        return new ResponseEntity<>(errorDetails, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDetails> handleGlobalException(Exception ex) {
        ErrorDetails errorDetails = new ErrorDetails(new Date(), "INTERNAL_SERVER_ERROR", "UNEXPECTED_ERROR");
        return new ResponseEntity<>(errorDetails, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @Data
    @AllArgsConstructor
    public static class ErrorDetails {
        private Date timestamp;
        private String status;
        private String code;
    }
}

package org.example.springbootmvc.controller.handler;

import org.example.springbootmvc.exception.ServerMessageError;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;
import java.util.NoSuchElementException;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(value = {Exception.class})
    protected ResponseEntity<ServerMessageError> handleException(Exception e) {
        var message = new ServerMessageError(
                "Server error",
                e.getMessage(),
                LocalDateTime.now());
        return new ResponseEntity<>(message, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(value = {IllegalArgumentException.class, MethodArgumentNotValidException.class})
    protected ResponseEntity<ServerMessageError> handleIllegalArgumentException(Exception e) {
        var message = new ServerMessageError(
                "Bad Request",
                e.getMessage(),
                LocalDateTime.now());
        return new ResponseEntity<>(message, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(value = {NoSuchElementException.class})
    protected ResponseEntity<ServerMessageError> handleNoSuchElementException(Exception e) {
        var message = new ServerMessageError(
                "Entity not found",
                e.getMessage(),
                LocalDateTime.now());
        return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
    }
}

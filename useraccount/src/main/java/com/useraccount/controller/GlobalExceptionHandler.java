package com.useraccount.controller;

import com.useraccount.exception.AuthenticationException;
import com.useraccount.exception.RoleNotFoundException;
import com.useraccount.exception.UserAlreadyExistException;
import com.useraccount.exception.UserNotFoundException;
import com.useraccount.response.Response;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.security.SignatureException;

import static com.useraccount.util.ApplicationCanstants.RESPONSE_STATUS_FAILURE;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<Response> handleUserNotFoundException(UserNotFoundException ex) {

        Response response = Response.status(RESPONSE_STATUS_FAILURE, HttpStatus.NOT_FOUND.value(),
                ex.getMessage(), null);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    @ExceptionHandler(RoleNotFoundException.class)
    public ResponseEntity<Response> handleRoleNotFoundException(RoleNotFoundException ex) {

        Response response = Response.status(RESPONSE_STATUS_FAILURE, HttpStatus.NOT_FOUND.value(),
                ex.getMessage(), null);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<Response> handleAuthenticationException(AuthenticationException ex) {

        Response response = Response.status(RESPONSE_STATUS_FAILURE, HttpStatus.UNAUTHORIZED.value(),
                ex.getMessage(), null);
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
    }


    @ExceptionHandler(SignatureException.class)
    public ResponseEntity<Response> handleSignatureException(SignatureException ex) {

        Response response = Response.status(RESPONSE_STATUS_FAILURE, HttpStatus.UNAUTHORIZED.value(),
                ex.getMessage(), null);
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Response> handleDataIntegrityViolationException(DataIntegrityViolationException ex) {

        Response response = Response.status(RESPONSE_STATUS_FAILURE, HttpStatus.NOT_FOUND.value(),
                ex.getMessage(), null);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    @ExceptionHandler(UserAlreadyExistException.class)
    public ResponseEntity<Response> handleUserAlreadyExistException(UserAlreadyExistException ex) {

        Response response = Response.status(RESPONSE_STATUS_FAILURE, HttpStatus.CONFLICT.value(),
                ex.getMessage(), null);
        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
    }
}

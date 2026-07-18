package com.useraccount.exception;

import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;

@Setter
@Getter
public class UserAlreadyExistException extends RuntimeException {

    private String message;
    private String code;
    private HttpStatus status;

    public UserAlreadyExistException(String message, String code, HttpStatus status) {
        this.message = message;
        this.code = code;
        this.status = status;
    }

    public UserAlreadyExistException(String message) {
        this.message = message;
    }
}

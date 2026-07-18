package com.useraccount.exception;

import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;

@Setter
@Getter
public class RoleNotFoundException extends RuntimeException {

    private int code;

    private String message;
    private HttpStatus status;

    public RoleNotFoundException(int code, String message, HttpStatus status ) {
        this.code = code;
        this.message = message;
        this.status = status;
    }
    public RoleNotFoundException(String message) {
        this.message = message;
    }
}

package com.useraccount.exception;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class DepartmentNotFoundException extends RuntimeException{

    private int code;

    private String message;
    private String status;

    public DepartmentNotFoundException(int code, String message, String status){
        this.code = code;
        this.message = message;
        this.status = status;
    }
    public DepartmentNotFoundException(int code, String message){
        this.code = code;
        this.message = message;
    }

    public DepartmentNotFoundException(String message){

        this.message = message;
    }


}

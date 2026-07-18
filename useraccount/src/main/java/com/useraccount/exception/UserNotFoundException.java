package com.useraccount.exception;

public class UserNotFoundException extends RuntimeException{

    private int code;

    private String message;
    private String status;

    public UserNotFoundException(int code, String message, String status){
        this.code = code;
        this.message = message;
        this.status = status;
    }
    public UserNotFoundException(int code, String message){
        this.code = code;
        this.message = message;
    }

    public UserNotFoundException(String message){

        this.message = message;
    }
    public int getCode() {
        return code;
    }
    public void setCode(int code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }
    public void setMessage(String message) {
        this.message = message;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }


}

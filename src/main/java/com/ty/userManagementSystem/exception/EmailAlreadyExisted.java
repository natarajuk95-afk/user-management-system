package com.ty.userManagementSystem.exception;

public class EmailAlreadyExisted extends RuntimeException{

    String message;

    public EmailAlreadyExisted(String message) {

    }
    @Override
    public String getMessage() {

        return message;
    }
}

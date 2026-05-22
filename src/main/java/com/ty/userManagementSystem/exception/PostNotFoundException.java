package com.ty.userManagementSystem.exception;

public class PostNotFoundException extends RuntimeException{

    String message;

    public PostNotFoundException(String message) {
        this.message = message;
    }

    @Override
    public String getMessage() {
        return message;
    }
}

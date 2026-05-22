package com.ty.userManagementSystem.exception;


public class AppUserNotFoundException extends RuntimeException{

    String message;

    public AppUserNotFoundException(String message) {

        this.message=message;
    }

    @Override
    public void printStackTrace() {

        super.printStackTrace();
    }

    @Override
    public String getMessage()
    {
        return super.getMessage();
    }

}

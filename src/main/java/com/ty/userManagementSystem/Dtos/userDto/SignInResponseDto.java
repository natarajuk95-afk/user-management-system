package com.ty.userManagementSystem.Dtos.userDto;

import lombok.Data;

@Data
public class SignInResponseDto {

    private long userId;
    private String name;
    private String message;

}

package com.ty.userManagementSystem.Dtos.userDto;

import lombok.Data;

@Data
public class UpdatePasswordRequestDto {

    private String email;
    private String oldPassword;
    private String newPassword;

}

package com.ty.userManagementSystem.Dtos.userDto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RequestUpdateDto {

    private long id;
    @NotBlank(message = "name not be empty")
    private String name;
    @NotBlank(message = "pasword not be empty")
    private String password;
    private String email;

}

package com.ty.userManagementSystem.Dtos.userDto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class SignUpRequestDto {

    @NotBlank(message = "name Should Not be Empty")
    private String name;
    @Email(message = "Invalid Email id")
    @Column(unique = true)
    private String email;
    @NotBlank(message = "password Not Be Empty")
    private String password;

}

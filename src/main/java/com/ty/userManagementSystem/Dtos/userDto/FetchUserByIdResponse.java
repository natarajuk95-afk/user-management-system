package com.ty.userManagementSystem.Dtos.userDto;

import lombok.Data;

@Data
public class FetchUserByIdResponse {

    private long userId;
    private String name;
    private String email;
}

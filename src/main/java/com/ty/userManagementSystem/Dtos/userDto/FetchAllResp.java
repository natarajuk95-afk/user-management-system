package com.ty.userManagementSystem.Dtos.userDto;

import lombok.Data;

@Data
public class FetchAllResp {
    private long userId;
    private String name;
    private String email;
}

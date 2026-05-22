package com.ty.userManagementSystem.Dtos.userDto;

import jakarta.persistence.Column;
import lombok.Data;

@Data
public class ReqUpdateEmailByIdDto {

    private long userId;
    @Column(unique = true)
    private String email;


}

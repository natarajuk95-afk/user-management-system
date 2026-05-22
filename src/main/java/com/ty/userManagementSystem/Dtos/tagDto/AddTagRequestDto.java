package com.ty.userManagementSystem.Dtos.tagDto;

import lombok.Data;

@Data
public class AddTagRequestDto {

    private long postId;
    private String tagName;

}

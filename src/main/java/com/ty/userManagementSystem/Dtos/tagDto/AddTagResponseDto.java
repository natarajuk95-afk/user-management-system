package com.ty.userManagementSystem.Dtos.tagDto;

import lombok.Data;

@Data
public class AddTagResponseDto {
    private String tagName;
    private long tagId;
    private long postId;
}

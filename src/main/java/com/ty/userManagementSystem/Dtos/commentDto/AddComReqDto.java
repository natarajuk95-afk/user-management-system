package com.ty.userManagementSystem.Dtos.commentDto;

import lombok.Data;

@Data
public class AddComReqDto {

    private long postId;
    private int rating;
    private String comment;

}

package com.ty.userManagementSystem.Dtos.userDto;

import com.ty.userManagementSystem.Dtos.commentDto.CommentDto;
import lombok.Data;

import java.util.List;

@Data
public class FetchAllPostsResDto {

    private long postId;
    private  String name;
    private String description;


    private List<CommentDto> comments;
}

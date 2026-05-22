package com.ty.userManagementSystem.Dtos.PostDto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PostCreateResponseDto {

    private long postId;
    private String description;
    private String name;



}

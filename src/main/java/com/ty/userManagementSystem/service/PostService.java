package com.ty.userManagementSystem.service;

import com.ty.userManagementSystem.Dtos.PostDto.PostCreateRequestDto;
import com.ty.userManagementSystem.Dtos.PostDto.PostCreateResponseDto;
import com.ty.userManagementSystem.Dtos.PostDto.RemoveReqDto;
import com.ty.userManagementSystem.Dtos.PostDto.RemoveResponseDto;
import org.springframework.http.ResponseEntity;

public interface PostService {

    ResponseEntity<PostCreateResponseDto> addPost(PostCreateRequestDto requestDto);
    ResponseEntity<RemoveResponseDto> deletePost(RemoveReqDto dto);
}

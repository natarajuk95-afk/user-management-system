package com.ty.userManagementSystem.controller;

import com.ty.userManagementSystem.Dtos.PostDto.PostCreateRequestDto;
import com.ty.userManagementSystem.Dtos.PostDto.PostCreateResponseDto;
import com.ty.userManagementSystem.Dtos.PostDto.RemoveReqDto;
import com.ty.userManagementSystem.Dtos.PostDto.RemoveResponseDto;
import com.ty.userManagementSystem.service.PostService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@Slf4j
@AllArgsConstructor
@RequestMapping("/api/v2/posts")
public class PostController {

    private final PostService postService;

    @PostMapping("/addPost")
    public ResponseEntity<PostCreateResponseDto> addPost(@Valid @RequestBody PostCreateRequestDto requestDto){
        log.info("createPost() controller method invoked ");
        return postService.addPost(requestDto);
    }

    @DeleteMapping("/removePost")
    public ResponseEntity<RemoveResponseDto> deletePost(@RequestBody RemoveReqDto dto){
        log.info("deletePost() controller method invoked ");
        return postService.deletePost(dto);
    }
}

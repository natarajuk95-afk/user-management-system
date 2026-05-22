package com.ty.userManagementSystem.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ty.userManagementSystem.Dtos.PostDto.PostCreateRequestDto;
import com.ty.userManagementSystem.Dtos.PostDto.PostCreateResponseDto;
import com.ty.userManagementSystem.Dtos.PostDto.RemoveReqDto;
import com.ty.userManagementSystem.Dtos.PostDto.RemoveResponseDto;
import com.ty.userManagementSystem.entity.AppUser;
import com.ty.userManagementSystem.entity.Post;
import com.ty.userManagementSystem.exception.AppUserNotFoundException;
import com.ty.userManagementSystem.exception.PostNotFoundException;
import com.ty.userManagementSystem.repository.PostRepository;
import com.ty.userManagementSystem.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
@Slf4j
public class PostServiceImp implements PostService {

    private final PostRepository postRepository;
    private final UserRepository userRepository;
    //======================================================================================================================================
    public ResponseEntity<PostCreateResponseDto> addPost(PostCreateRequestDto requestDto){
        AppUser user =userRepository.findById(requestDto.getUserId()).orElseThrow(()->new AppUserNotFoundException("User not found"));
        Post post=new Post();
        post.setDescription(requestDto.getDescription());
        post.setUser(user);
        postRepository.save(post);
        //adding  post to user
        user.getPosts().add(post);
        userRepository.save(user);
        return ResponseEntity.ok(
                PostCreateResponseDto.builder().
                        postId(post.getPostId()).name(user.getName()).description(post.getDescription())
                        .build()
        );
    }
    //======================================================================================================================================
    public ResponseEntity<RemoveResponseDto> deletePost(RemoveReqDto dto){
        Post post =postRepository.findById(dto.getPostId()).orElseThrow(()-> new PostNotFoundException("post not found !"));
        AppUser user=post.getUser();
        if(user!=null)
            user.getPosts().remove(post);
        postRepository.deleteById(post.getPostId());
        RemoveResponseDto resDto=new RemoveResponseDto();
        resDto.setMessage("post Deleted ");
        return ResponseEntity.ok(resDto);
    }



}

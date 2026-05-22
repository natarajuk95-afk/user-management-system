package com.ty.userManagementSystem.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ty.userManagementSystem.Dtos.tagDto.AddTagRequestDto;
import com.ty.userManagementSystem.Dtos.tagDto.AddTagResponseDto;
import com.ty.userManagementSystem.Dtos.tagDto.DeleteTagRequestDto;
import com.ty.userManagementSystem.Dtos.tagDto.DeleteTagResponseDto;
import com.ty.userManagementSystem.entity.Post;
import com.ty.userManagementSystem.entity.Tags;
import com.ty.userManagementSystem.exception.PostNotFoundException;
import com.ty.userManagementSystem.repository.PostRepository;
import com.ty.userManagementSystem.repository.TagRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class TagServiceImp implements TagService{

    private final TagRepository tagRepository;
    private final PostRepository postRepository;

    public ResponseEntity<AddTagResponseDto> addTag(AddTagRequestDto addTagRequestDto){
        Post post=postRepository.findById(addTagRequestDto.getPostId()).orElseThrow(
                ()->new PostNotFoundException("post not found"));
        Tags tags=new Tags();
        tags.setTagName(addTagRequestDto.getTagName());
        tags.setPost(post);
        tagRepository.save(tags);
        AddTagResponseDto responseDto=new AddTagResponseDto();
        responseDto.setTagName(tags.getTagName());
        responseDto.setTagId(tags.getTagId());
        responseDto.setPostId(post.getPostId());
        return ResponseEntity.ok(responseDto);
    }

    public ResponseEntity<DeleteTagResponseDto> deleteTag(DeleteTagRequestDto requestDto){
        Tags tags= tagRepository.findById(requestDto.getTagId()).orElseThrow(()->
         new PostNotFoundException("tag not found"));
         tagRepository.deleteById(tags.getTagId());
         return ResponseEntity.ok(
                 new DeleteTagResponseDto("Tag deleted successfully !")
         );
    }


}

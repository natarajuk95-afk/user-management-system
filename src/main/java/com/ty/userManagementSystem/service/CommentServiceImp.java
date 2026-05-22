package com.ty.userManagementSystem.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ty.userManagementSystem.Dtos.commentDto.AddComReqDto;
import com.ty.userManagementSystem.Dtos.commentDto.AddComResDto;
import com.ty.userManagementSystem.Dtos.commentDto.DeleteRequestDto;
import com.ty.userManagementSystem.Dtos.commentDto.DeleteResponseDto;
import com.ty.userManagementSystem.entity.Comments;
import com.ty.userManagementSystem.entity.Post;
import com.ty.userManagementSystem.exception.PostNotFoundException;
import com.ty.userManagementSystem.repository.CommentsRepository;
import com.ty.userManagementSystem.repository.PostRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@AllArgsConstructor
public class CommentServiceImp implements CommentService {

    private final CommentsRepository commentsRepository;
    private final PostRepository postRepository;

    public ResponseEntity<AddComResDto> addComment(AddComReqDto dto){
    Post post = postRepository.findById(dto.getPostId()).orElseThrow(()-> new PostNotFoundException("post not existed"));
    Comments comment=new Comments();
    comment.setMessage(dto.getComment());
    comment.setRating(dto.getRating());
    comment.setPost(post);
    post.getComments().add(comment);
    commentsRepository.save(comment);
    AddComResDto dto1=new AddComResDto();
    dto1.setComment(comment.getMessage());
    dto1.setRating(comment.getRating());

    return ResponseEntity.ok(dto1);
    }

    public ResponseEntity<DeleteResponseDto> deleteComment(DeleteRequestDto deleteRequestDto){
         Comments comment= commentsRepository.findById(deleteRequestDto.getCommentId()).orElseThrow(
                ()->new PostNotFoundException("comment not found "));
          commentsRepository.deleteById(comment.getCommentId());
          DeleteResponseDto responseDto=new DeleteResponseDto();
          responseDto.setMessage("comment deleted successfully !");
          return ResponseEntity.ok(responseDto);
    }

}

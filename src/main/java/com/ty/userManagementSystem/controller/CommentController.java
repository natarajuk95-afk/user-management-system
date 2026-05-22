package com.ty.userManagementSystem.controller;

import com.ty.userManagementSystem.Dtos.commentDto.AddComReqDto;
import com.ty.userManagementSystem.Dtos.commentDto.AddComResDto;
import com.ty.userManagementSystem.Dtos.commentDto.DeleteRequestDto;
import com.ty.userManagementSystem.Dtos.commentDto.DeleteResponseDto;
import com.ty.userManagementSystem.service.CommentService;
import com.ty.userManagementSystem.service.CommentServiceImp;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@Slf4j
@RestController
@AllArgsConstructor
@RequestMapping("/api/v3/posts")
public class CommentController {
 private final CommentService commentService ;

 @PostMapping("/addComment")
 public ResponseEntity<AddComResDto> addComment(@RequestBody AddComReqDto dto){
  //log.info("AddC0mment() controller invoked ");
  return commentService.addComment(dto);
 }

 @DeleteMapping("/deleteComment")
 public ResponseEntity<DeleteResponseDto> deleteComment(@RequestBody DeleteRequestDto deleteRequestDto){
  return commentService.deleteComment(deleteRequestDto);
 }

}

package com.ty.userManagementSystem.service;

import com.ty.userManagementSystem.Dtos.commentDto.AddComReqDto;
import com.ty.userManagementSystem.Dtos.commentDto.AddComResDto;
import com.ty.userManagementSystem.Dtos.commentDto.DeleteRequestDto;
import com.ty.userManagementSystem.Dtos.commentDto.DeleteResponseDto;
import org.springframework.http.ResponseEntity;

public interface CommentService {
    ResponseEntity<AddComResDto> addComment(AddComReqDto dto);
    ResponseEntity<DeleteResponseDto> deleteComment(DeleteRequestDto deleteRequestDto);

}

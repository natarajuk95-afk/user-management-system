package com.ty.userManagementSystem.service;

import com.ty.userManagementSystem.Dtos.tagDto.AddTagRequestDto;
import com.ty.userManagementSystem.Dtos.tagDto.AddTagResponseDto;
import com.ty.userManagementSystem.Dtos.tagDto.DeleteTagRequestDto;
import com.ty.userManagementSystem.Dtos.tagDto.DeleteTagResponseDto;
import org.springframework.http.ResponseEntity;

public interface TagService {

    ResponseEntity<AddTagResponseDto> addTag(AddTagRequestDto addTagRequestDto);
    ResponseEntity<DeleteTagResponseDto> deleteTag(DeleteTagRequestDto requestDto);

}

package com.ty.userManagementSystem.controller;

import com.ty.userManagementSystem.Dtos.tagDto.AddTagRequestDto;
import com.ty.userManagementSystem.Dtos.tagDto.AddTagResponseDto;
import com.ty.userManagementSystem.Dtos.tagDto.DeleteTagRequestDto;
import com.ty.userManagementSystem.Dtos.tagDto.DeleteTagResponseDto;
import com.ty.userManagementSystem.service.TagService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v4/tags")
public class TagController {
    private final TagService tagService;

    @PostMapping("/addTag")
    public ResponseEntity<AddTagResponseDto> addTag(@RequestBody AddTagRequestDto addTagRequestDto){
        return tagService.addTag(addTagRequestDto);
    }
    @DeleteMapping("/deleteTag")
    public ResponseEntity<DeleteTagResponseDto> deleteTag(@RequestBody DeleteTagRequestDto requestDto){
        return tagService.deleteTag(requestDto);
    }

}

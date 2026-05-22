package com.ty.userManagementSystem.Dtos.PostDto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PostCreateRequestDto {

    @NotNull(message = "user id must required to add a post")
    private long userId;

    @NotBlank(message = "Description should not be Empty")
    private String description;

}

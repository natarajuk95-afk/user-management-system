package com.ty.userManagementSystem.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Entity
@Data
public class Comments {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private long commentId;
    @NotNull(message ="rating not be empty--")
    @Max(5)
    @Min(1)
    private int rating;
    @NotBlank(message = "Not be Empty-----")
    private String message;


    @ManyToOne
    @JoinColumn(name = "post_id")
    private Post post;



}

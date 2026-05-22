package com.ty.userManagementSystem.exception;


import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@JsonPropertyOrder({"message","statusCode","data","localDateTime"})
public class ResponseStructure<T> {

    private String message;
    private int statusCode;
    private T data;
    private LocalDateTime localDateTime;

}

package com.ty.userManagementSystem.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
 @ExceptionHandler(AppUserNotFoundException.class)
  public ResponseEntity<ResponseStructure<String>> AppUserNotFound(AppUserNotFoundException appUserNotFoundException){
     ResponseStructure<String> rs=new ResponseStructure();
     rs.setStatusCode(400);
     rs.setMessage("AppUser not found");
     rs.setData("error!!!!!!");
     rs.setLocalDateTime(LocalDateTime.now());
         return ResponseEntity.badRequest().body(rs);
  }
    //================================================================================================
  @ExceptionHandler(PostNotFoundException.class)
    public ResponseEntity<ResponseStructure<String>> PostNotFound(PostNotFoundException postNotFoundException){
        ResponseStructure<String> rs=new ResponseStructure();
        rs.setStatusCode(400);
        rs.setMessage("Post not found");
        rs.setData("error!!!!!!");
        rs.setLocalDateTime(LocalDateTime.now());

        return ResponseEntity.badRequest().body(rs);
    }
  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<Map<String,String>> MethodArgumentNotValid(MethodArgumentNotValidException ex){
      Map<String ,String> errors=new HashMap<>();

      List<FieldError> fieldErrorList=ex.getFieldErrors();

      for(FieldError fieldError:fieldErrorList){
          String field=fieldError.getField();
          String fieldMessage=fieldError.getDefaultMessage();
          errors.put(field,fieldMessage);
      }
      return ResponseEntity.badRequest().body(errors);
  }

    @ExceptionHandler(EmailAlreadyExisted.class)
    public ResponseEntity<ResponseStructure<String>> handleEmailExists(EmailAlreadyExisted ex){
        ResponseStructure<String> rs = new ResponseStructure<>();
        rs.setStatusCode(400);
        rs.setMessage("Email already exists");
        rs.setData("error");   // 🔥 actual message
        rs.setLocalDateTime(LocalDateTime.now());

        return ResponseEntity.badRequest().body(rs);
    }

}

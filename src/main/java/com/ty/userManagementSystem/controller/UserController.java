package com.ty.userManagementSystem.controller;

import com.ty.userManagementSystem.Dtos.userDto.*;
import com.ty.userManagementSystem.service.UserService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@AllArgsConstructor
@RequestMapping("/api/v1/users")
@CrossOrigin(origins = "http://localhost:5173")
public class UserController {

    private final UserService userService;
    @PostMapping
   public ResponseEntity<SignUpResponseDto> signUp(@Valid @RequestBody SignUpRequestDto signUpRequestDto){
       return userService.signUp(signUpRequestDto);
   }
   //============================================================================================
    @PostMapping("/signin")
    public ResponseEntity<SignInResponseDto> signIn(@Valid @RequestBody SignInRequestDto signInRequestDto){
        return userService.signIn(signInRequestDto);
    }
 //============================================================================================

    @PutMapping("/upId")
     public ResponseEntity<ResponseUpdateDto> updateById(@Valid @RequestBody RequestUpdateDto requestUpdateDto){
        return userService.updateById(requestUpdateDto);
    }
    //============================================================================================
    @PatchMapping
    public ResponseEntity<ResUpdateEmailByIdDto> updateEmail(@Valid @RequestBody ReqUpdateEmailByIdDto reqUpdateEmailByIdDto){
        return userService.updateEmail(reqUpdateEmailByIdDto);
    }

    //============================================================================================
    @PatchMapping("/pasWithEmail")
    public ResponseEntity<String> UpdatePasswordBYEmail(@RequestBody UpdatePasswordRequestDto requestDto) {
      return userService.updatePasswordBYEmail(requestDto);
    }
//============================================================================================
    @DeleteMapping
    public ResponseEntity<ResDeleteDto> deleteUserByEmailAndPassWord(@RequestBody ReqDeleteDto reqDto) {
    return userService.deleteUserByEmailAndPassWord(reqDto);
    }
    //============================================================================================
    @GetMapping("/getById")
    public ResponseEntity<FetchUserByIdResponse> fetchUserByID(@RequestBody FetchUserByIdReq req){
        return userService.fetchUserByID(req);
    }
    //===========================================================================================
    @GetMapping("/getAll")
    public ResponseEntity<List<FetchAllResp>> fetchAll(){
        return  userService.fetchAllUsers();
    }
    //===========================================================================================
   @GetMapping("/allPostOfUser")
    public ResponseEntity<List<FetchAllPostsResDto>> fetchAllPOst(@RequestBody FetchAllPostsReqDto dto){
       return userService.fetchAllPOst(dto);
    }
}
package com.ty.userManagementSystem.service;

import com.ty.userManagementSystem.Dtos.userDto.*;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface UserService {

    ResponseEntity<SignUpResponseDto> signUp(SignUpRequestDto signUpRequestDto);
    ResponseEntity<SignInResponseDto> signIn(SignInRequestDto signInRequestDto);
    ResponseEntity<ResponseUpdateDto> updateById(RequestUpdateDto requestUpdateDto);
    ResponseEntity<ResUpdateEmailByIdDto> updateEmail(ReqUpdateEmailByIdDto requestUpdateDto);
    ResponseEntity<String> updatePasswordBYEmail(UpdatePasswordRequestDto requestDto);
    ResponseEntity<ResDeleteDto> deleteUserByEmailAndPassWord(ReqDeleteDto reqDto);
    ResponseEntity<FetchUserByIdResponse> fetchUserByID(FetchUserByIdReq req);
    ResponseEntity<List<FetchAllResp>> fetchAllUsers();
    ResponseEntity<List<FetchAllPostsResDto>> fetchAllPOst(FetchAllPostsReqDto dto);


}

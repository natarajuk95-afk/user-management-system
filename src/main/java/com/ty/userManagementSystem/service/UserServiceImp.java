package com.ty.userManagementSystem.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ty.userManagementSystem.Dtos.commentDto.CommentDto;
import com.ty.userManagementSystem.Dtos.userDto.*;
import com.ty.userManagementSystem.entity.AppUser;
import com.ty.userManagementSystem.entity.Comments;
import com.ty.userManagementSystem.entity.Post;
import com.ty.userManagementSystem.exception.AppUserNotFoundException;
import com.ty.userManagementSystem.exception.EmailAlreadyExisted;
import com.ty.userManagementSystem.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
@Slf4j
public class UserServiceImp implements UserService {

    private final UserRepository userRepository;

    private final ObjectMapper objectMapper;

    //============================================================================================
    @Override
    public ResponseEntity<SignUpResponseDto> signUp(SignUpRequestDto signUpRequestDto){
        boolean isPresent =userRepository.existsByEmail(signUpRequestDto.getEmail());
         if(isPresent) throw new EmailAlreadyExisted("user already existed with the given mail");
         AppUser user=objectMapper.convertValue(signUpRequestDto,AppUser.class);
         userRepository.save(user);
         SignUpResponseDto dto = objectMapper.convertValue(user,SignUpResponseDto.class);
         dto.setMessage("User Registered Successfully ");
         return ResponseEntity.ok(dto);
    }
    //============================================================================================
    @Override
    public ResponseEntity<SignInResponseDto> signIn(SignInRequestDto signInRequestDto){
        AppUser appUser =userRepository.findByEmailAndPassword(signInRequestDto.getEmail(),signInRequestDto.getPassword())
                .orElseThrow(()-> new AppUserNotFoundException("User Not Found !"));
        appUser.setActive(true);
        SignInResponseDto sign=objectMapper.convertValue(appUser,SignInResponseDto.class);
        sign.setMessage("User signIN successfully ");
        return ResponseEntity.ok(sign);
    }
 //============================================================================================
    @Override
    public ResponseEntity<ResponseUpdateDto> updateById(RequestUpdateDto requestUpdateDto){
         AppUser existingUser=userRepository.findById(requestUpdateDto.getId()).
                                orElseThrow(()->new AppUserNotFoundException("User not found"));
         AppUser  updatedUser=objectMapper.convertValue(requestUpdateDto,AppUser.class);
          updatedUser.setUserId(existingUser.getUserId());
         ResponseUpdateDto dto=objectMapper.convertValue(userRepository.save(updatedUser),ResponseUpdateDto.class);
         dto.setMessage("User Updated Successfully ");
         return ResponseEntity.ok(dto);
    }
//============================================================================================
    @Override
    public ResponseEntity<ResUpdateEmailByIdDto> updateEmail(ReqUpdateEmailByIdDto requestUpdateDto) {
        AppUser ap = userRepository.findById(requestUpdateDto.getUserId())
                              .orElseThrow(() -> new AppUserNotFoundException("User not Found"));
         ap.setEmail(requestUpdateDto.getEmail());
         ResUpdateEmailByIdDto resUpdateEmailByIdDto =objectMapper.convertValue(userRepository.save(ap),ResUpdateEmailByIdDto.class);
        return ResponseEntity.ok(resUpdateEmailByIdDto) ;
    }
    //============================================================================================
    @Override
    public ResponseEntity<String> updatePasswordBYEmail(UpdatePasswordRequestDto requestDto){
       AppUser user = userRepository.findByEmail(requestDto.getEmail())
               .orElseThrow(() -> new AppUserNotFoundException("User not found"));
       if(!user.getPassword().equals(requestDto.getOldPassword())) throw new RuntimeException("old Password is incorrect ");
       user.setPassword(requestDto.getNewPassword());
           userRepository.save(user);
       return ResponseEntity.ok("Password is Updated Successfully");
   }
    //============================================================================================
    @Override
    public ResponseEntity<ResDeleteDto> deleteUserByEmailAndPassWord(ReqDeleteDto reqDto){
         AppUser user = userRepository.findByEmail(reqDto.getEmail()).orElseThrow(() -> new AppUserNotFoundException("User not found with email "));
         if (!user.getPassword().equals(reqDto.getPassword())) throw new RuntimeException("Invalid password");
         userRepository.delete(user);
         return ResponseEntity.ok(new ResDeleteDto("user deleted successfully",200));
     }

    //============================================================================================
    @Override
    public ResponseEntity<FetchUserByIdResponse> fetchUserByID(FetchUserByIdReq req){
        AppUser appUser =userRepository.findById(req.getId()).orElseThrow(
                ()-> new AppUserNotFoundException(" User Not Found ")
        );
        FetchUserByIdResponse user=objectMapper.convertValue(appUser,FetchUserByIdResponse.class);
        return ResponseEntity.ok(user);
    }
    //============================================================================================
    @Override
    public ResponseEntity<List<FetchAllResp>> fetchAllUsers(){
       // log.info("fetachAll() service invoked ");
        List <AppUser> users= userRepository.findAll();
        if(users.isEmpty()) throw  new AppUserNotFoundException("No users found");
        List<FetchAllResp> resp=new ArrayList<>();

        for(AppUser appUser :users) {
          FetchAllResp res=new FetchAllResp();
          res.setUserId(appUser.getUserId());
          res.setName(appUser.getName());
          res.setEmail(appUser.getEmail());
          resp.add(res);
        }
        return ResponseEntity.ok(resp);
    }
    //============================================================================================
    @Override
    public ResponseEntity<List<FetchAllPostsResDto>> fetchAllPOst(FetchAllPostsReqDto dto){
        AppUser user= userRepository.findById(dto.getUserId()).orElseThrow(
                ()-> new AppUserNotFoundException(" User Not Found "));
        List<FetchAllPostsResDto> response=new ArrayList<>();
        for(Post post:user.getPosts()){
            FetchAllPostsResDto result=new FetchAllPostsResDto();
            result.setPostId(post.getPostId());
            result.setName(post.getUser().getName());
            result.setDescription(post.getDescription());

            List<CommentDto> commentlist=new ArrayList<>();

            if(post.getComments()!=null) {
                for (Comments comment : post.getComments()) {
                   CommentDto c= new CommentDto();
                   c.setCommentId(comment.getCommentId());
                   c.setMessage(comment.getMessage());
                   commentlist.add(c);
                }
            }
            result.setComments(commentlist);
            response.add(result);
        }
        return ResponseEntity.ok(response);
    }


}

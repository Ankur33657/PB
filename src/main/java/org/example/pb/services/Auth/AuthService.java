package org.example.pb.services.Auth;


import org.example.pb.dtos.User.LoginResponseDto;
import org.example.pb.dtos.User.UserLoginDto;
import org.example.pb.dtos.User.UserRequestDto;
import org.example.pb.dtos.User.UserResponseDto;

public interface AuthService {
    UserResponseDto CreateUser(UserRequestDto userRequestDto);
    LoginResponseDto loginUser(UserLoginDto userLoginDto);


}

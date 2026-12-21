package org.example.pb.services.Users;

import org.example.pb.dtos.PageResponseDto;
import org.example.pb.dtos.User.UserRequestDto;
import org.example.pb.dtos.User.UserResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


public interface UserService {
    Page<UserResponseDto> getAllUsers(Pageable pageable);
    UserResponseDto getCurrentUser(Long userId);
    UserResponseDto UpdateUser(Long userId, UserRequestDto userRequestDto);
    String deleteUser(Long userId);
}

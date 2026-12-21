package org.example.pb.services.Auth;

import org.example.pb.common.JwtHelper;
import org.example.pb.dtos.User.LoginResponseDto;
import org.example.pb.dtos.User.UserLoginDto;
import org.example.pb.dtos.User.UserRequestDto;
import org.example.pb.dtos.User.UserResponseDto;
import org.example.pb.dtos.types.UserRole;
import org.example.pb.exceptions.BadRequestException;
import org.example.pb.exceptions.UnAuthorizedException;
import org.example.pb.modules.User;
import org.example.pb.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthServiceImpl implements  AuthService{

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private JwtHelper jwtHelper;

    public AuthServiceImpl(UserRepository userRepository,PasswordEncoder passwordEncoder,JwtHelper jwtHelper) {
        this.userRepository = userRepository;
        this.passwordEncoder=passwordEncoder;
        this.jwtHelper=jwtHelper;
    }

    @Override
    public UserResponseDto CreateUser(UserRequestDto userRequestDto) {
        Optional<User> u=userRepository.findByEmail(userRequestDto.getEmail());
        if(u.isPresent())throw new BadRequestException("USER_ALREADY_EXIST");
       User user= new User();
       user.setEmail(userRequestDto.getEmail());
       user.setPassword(passwordEncoder.encode(userRequestDto.getPassword()));
       user.setEmploymentStatus(userRequestDto.getEmploymentStatus());
       user.setUserRole(UserRole.ROLE_USER);
       userRepository.save(user);
        return UserResponseDto.toUserResponseDto(user);
    }

    @Override
    public LoginResponseDto loginUser(UserLoginDto userLoginDto) {
        User user=userRepository.findByEmail(userLoginDto.getEmail()).orElseThrow(
                ()->new UnAuthorizedException("INVALID_CREDENTIALS")
        );
        if(!passwordEncoder.matches(userLoginDto.getPassword(),user.getPassword())){
            throw new UnAuthorizedException("INVALID_CREDENTIALS");
        }
        String AccessToken=jwtHelper.generateAccessToken(user.getEmail(),user.getUserRole().name(),user.getId());
        String RefreshToken=jwtHelper.generateRefreshToken(user.getId());
        return new LoginResponseDto(AccessToken,RefreshToken);

    }
}

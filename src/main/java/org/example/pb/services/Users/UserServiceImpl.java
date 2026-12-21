package org.example.pb.services.Users;

import jakarta.transaction.Transactional;
import org.example.pb.common.RedisService;
import org.example.pb.dtos.PageResponseDto;
import org.example.pb.dtos.User.UserRequestDto;
import org.example.pb.dtos.User.UserResponseDto;
import org.example.pb.exceptions.NotFoundException;
import org.example.pb.modules.User;
import org.example.pb.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import tools.jackson.core.type.TypeReference;



@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RedisService redisService;

    String Base_key="users";

    public UserServiceImpl(UserRepository userRepository, RedisService redisService) {
        this.userRepository = userRepository;
        this.redisService = redisService;
    }



    @Override
    public Page<UserResponseDto> getAllUsers(Pageable pageable) {
        String key = String.format(
                "%s/allusers/page=%d/size=%d",
                Base_key,
                pageable.getPageNumber(),
                pageable.getPageSize()
        );


        PageResponseDto<UserResponseDto> cached = redisService.get(
                key,
                new TypeReference<PageResponseDto<UserResponseDto>>() {}
        );

        if (cached != null) {
            return new PageImpl<>(cached.getContent(), pageable, cached.getTotalElements());
        }

        Page<User> usersPage = userRepository.findAll(pageable);
        Page<UserResponseDto> responsePage = usersPage.map(user->UserResponseDto.toUserResponseDto(user));

        PageResponseDto<UserResponseDto> dtoToCache = PageResponseDto.from(responsePage);
        redisService.set(key, dtoToCache);

        return responsePage;
    }


    @Override

    public UserResponseDto getCurrentUser(Long userId) {
        String key = String.format("%s/userId=%d", Base_key, userId);

        if(redisService.exists(key))return redisService.get(key,UserResponseDto.class);

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException(
                        "USER_WITH_USERID: " + userId + " NOT_PRESENT"
                ));


        UserResponseDto res = UserResponseDto.toUserResponseDto(user);
        redisService.set(key, res);
        return res;
    }

    @Override
    public UserResponseDto UpdateUser(Long userId, UserRequestDto userRequestDto) {
        String key = String.format("%s/userId=%d", Base_key, userId);
        if(redisService.exists(key))redisService.delete(key);
       User user =userRepository.findById(userId)
               .orElseThrow(()->new NotFoundException(
                       "USER_WITH_USERID: " + userId + " NOT_PRESENT"
                       ));
       user.setEmploymentStatus(userRequestDto.getEmploymentStatus());
       user.setName(userRequestDto.getName());
       userRepository.save(user);
       UserResponseDto usr= UserResponseDto.toUserResponseDto(user);
       redisService.set(key,usr);
       return usr;
    }

    @Override
    public String deleteUser(Long userId) {
        String key = String.format("%s/userId=%d", Base_key, userId);
        if(redisService.exists(key))redisService.delete(key);
        User user =userRepository.findById(userId)
                .orElseThrow(()->new NotFoundException(
                        "USER_WITH_USERID: " + userId + " NOT_PRESENT"
                ));
        userRepository.delete(user);
        return "USER_DELETE_SUCCESSFULLY";
    }
}

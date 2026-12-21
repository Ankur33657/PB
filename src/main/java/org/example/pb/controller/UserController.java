package org.example.pb.controller;

import org.example.pb.dtos.PageResponseDto;
import org.example.pb.dtos.User.UserRequestDto;
import org.example.pb.dtos.User.UserResponseDto;
import org.example.pb.exceptions.ForbiddenException;
import org.example.pb.services.Users.UserService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/user")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public ResponseEntity<Page<UserResponseDto>> getAllUsers(@RequestParam(defaultValue = "0") int page,
                                                                        @RequestParam(defaultValue = "20") int size,
                                                                        @RequestParam(defaultValue = "id") String sortBy ){
        Sort sort= Sort.by(Sort.Direction.fromString("asc"),sortBy);
        Pageable pageable= PageRequest.of(page,size,sort);
        return ResponseEntity.status(HttpStatus.OK).body(userService.getAllUsers(pageable));
    }

    @GetMapping("/me")
    public ResponseEntity<UserResponseDto> getCurrentUser(@RequestHeader("X-User-Id") String id){
        return ResponseEntity.status(HttpStatus.OK).body(userService.getCurrentUser(Long.parseLong(id)));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/{userId}")
    public ResponseEntity<UserResponseDto> getUser(@PathVariable Long userId){
        return ResponseEntity.status(HttpStatus.OK).body(userService.getCurrentUser(userId));
    }

    @PutMapping("/me")
    public ResponseEntity<UserResponseDto> UpdateUser(@RequestHeader("X-User-Id") String id,@RequestBody UserRequestDto user){
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(userService.UpdateUser(Long.parseLong(id),user));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{userId}")
    public ResponseEntity<String> deleteUser(@RequestHeader("X-User-Id") String id,@PathVariable Long userId){
        if(id.equals(userId.toString())){
           throw new ForbiddenException("USER_NOT_DELETE_ITSELF");
        }
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(userService.deleteUser(userId));
    }




//    develop
    @PreAuthorize("hasRole('USER')")
    @GetMapping("/test")
    public String testRoute( @RequestHeader("X-User-Id") String id,
                             @RequestHeader("X-User-Email") String email,
                             @RequestHeader("X-User-Role") String role) {


        return "User ID: " + id + ", Email: " + email + ", Role: " + role;
    }



}

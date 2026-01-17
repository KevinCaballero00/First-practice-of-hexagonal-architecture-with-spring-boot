package com.kevcaballero.Spring_Hexagonal.infra.adapters.in.controllers;

import com.kevcaballero.Spring_Hexagonal.application.services.UserService;
import com.kevcaballero.Spring_Hexagonal.domain.pojos.User;
import com.kevcaballero.Spring_Hexagonal.infra.adapters.in.controllers.dto.UserDto;
import com.kevcaballero.Spring_Hexagonal.infra.adapters.in.controllers.mapper.UserMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/user")
    public ResponseEntity<List<UserDto>> getUsers() {
        List<User> users = userService.getUsers();
        List<UserDto> userDtos = users.stream().map(UserMapper::toUserDto).collect(Collectors.toList());
        return ResponseEntity.ok(userDtos);

    }

    @GetMapping("/user/{id}")
    public ResponseEntity<UserDto> getUser(@PathVariable Long id){
            User user = userService.getUserById(id);

            if(user == null){
                return ResponseEntity.notFound().build();
            }

            UserDto userDto = UserMapper.toUserDto(user);

            return ResponseEntity.ok(userDto);
    }

    @PostMapping("/user")
    public ResponseEntity<UserDto> createUser(@RequestBody UserDto userDto){
        User user = UserMapper.toAppObject(userDto);
        User createdUser = userService.createUser(user);
        return ResponseEntity.ok(UserMapper.toUserDto(createdUser));
    }

}

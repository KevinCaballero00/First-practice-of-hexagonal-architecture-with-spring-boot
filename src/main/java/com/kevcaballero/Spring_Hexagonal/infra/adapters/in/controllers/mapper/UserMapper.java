package com.kevcaballero.Spring_Hexagonal.infra.adapters.in.controllers.mapper;

import com.kevcaballero.Spring_Hexagonal.domain.pojos.User;
import com.kevcaballero.Spring_Hexagonal.infra.adapters.in.controllers.dto.UserDto;

public class UserMapper {

    public static UserDto toUserDto(User user) {
        return UserDto.builder()
                .id(user.getId())
                .userName(user.getUserName())
                .email(user.getEmail())
                .build();
    }

    public static User toAppObject(UserDto userDto) {
        return User.builder()
                .id(userDto.getId())
                .userName(userDto.getUserName())
                .email(userDto.getEmail())
                .build();
    }
}

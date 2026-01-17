package com.kevcaballero.Spring_Hexagonal.application.userCases.users;

import com.kevcaballero.Spring_Hexagonal.domain.pojos.User;
import com.kevcaballero.Spring_Hexagonal.infra.adapters.in.controllers.dto.UserDto;

import java.util.List;

public interface GetUser {
    List<User> getUsers();
    User getUserById(Long id);
}

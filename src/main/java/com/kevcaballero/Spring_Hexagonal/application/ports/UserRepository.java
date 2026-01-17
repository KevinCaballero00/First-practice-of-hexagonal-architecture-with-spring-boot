package com.kevcaballero.Spring_Hexagonal.application.ports;

import com.kevcaballero.Spring_Hexagonal.domain.pojos.User;
import com.kevcaballero.Spring_Hexagonal.infra.adapters.in.controllers.dto.UserDto;

import java.util.List;

public interface UserRepository {

    User getUserById(Long id);

    User createUser(User user);

    List<User> getUsers();
}

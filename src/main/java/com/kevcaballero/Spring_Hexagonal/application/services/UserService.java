package com.kevcaballero.Spring_Hexagonal.application.services;

import com.kevcaballero.Spring_Hexagonal.application.ports.UserRepository;
import com.kevcaballero.Spring_Hexagonal.application.userCases.users.CreateUser;
import com.kevcaballero.Spring_Hexagonal.application.userCases.users.GetUser;
import com.kevcaballero.Spring_Hexagonal.domain.pojos.User;
import com.kevcaballero.Spring_Hexagonal.infra.adapters.in.controllers.dto.UserDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService implements GetUser, CreateUser {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public List<User> getUsers() {
        return userRepository.getUsers();
    }

    @Override
    public User getUserById(Long id) {
        return userRepository.getUserById(id);
    }

    @Override
    public User createUser(User user) {
        return userRepository.createUser(user);
    }
}

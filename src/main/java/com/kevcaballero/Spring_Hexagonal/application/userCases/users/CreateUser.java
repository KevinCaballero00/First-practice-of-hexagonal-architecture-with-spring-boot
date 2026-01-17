package com.kevcaballero.Spring_Hexagonal.application.userCases.users;

import com.kevcaballero.Spring_Hexagonal.domain.pojos.User;

public interface CreateUser {

    User createUser(User user);
}

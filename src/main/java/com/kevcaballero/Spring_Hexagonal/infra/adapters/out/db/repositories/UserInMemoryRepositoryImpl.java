package com.kevcaballero.Spring_Hexagonal.infra.adapters.out.db.repositories;

import com.kevcaballero.Spring_Hexagonal.application.ports.UserRepository;
import com.kevcaballero.Spring_Hexagonal.domain.pojos.User;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class UserInMemoryRepositoryImpl implements UserRepository {

    private static final Map<Long, User> users = new HashMap<>();

    public UserInMemoryRepositoryImpl() {
        users.put(1L,
                User.builder()
                        .id(1L)
                        .userName("Anais")
                        .email("anais@gmail")
                        .build()
        );
    }

    @Override
    public User getUserById(Long id) {
        return users.get(id);
    }

    @Override
    public User createUser(User user) {
        Long id = (long) users.keySet().size() + 1;
        user.setId(id);
        users.put(id, user);
        return user;
    }

    @Override
    public List<User> getUsers() {
        return users.values().stream().toList();
    }
}

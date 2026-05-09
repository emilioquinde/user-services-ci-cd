package com.cat.user_services.repository;

import com.cat.user_services.domain.User;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryUserRepository implements UserRepository {
    private final Map<String, User> users = new ConcurrentHashMap<>();

    @Override
    public User save(User user) {
        users.put(user.getCorreo(), user);
        return user;
    }

    @Override
    public Optional<User> findByCorreo(String correo) {
        return Optional.ofNullable(users.get(correo));
    }
}

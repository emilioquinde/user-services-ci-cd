package com.cat.user_services.repository;

import com.cat.user_services.domain.User;
import java.util.Optional;

public interface UserRepository {
    User save(User user);
    Optional<User> findByCorreo(String correo);
}

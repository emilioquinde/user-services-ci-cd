package com.cat.user_services.service;

import com.cat.user_services.domain.User;
import com.cat.user_services.dto.UserRegistrationRequest;
import com.cat.user_services.dto.UserResponse;
import com.cat.user_services.exception.UserAlreadyExistsException;
import com.cat.user_services.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public UserResponse registerUser(UserRegistrationRequest request) {
        userRepository.findByCorreo(request.getCorreo())
                .ifPresent(u -> {
                    throw new UserAlreadyExistsException("usuario existente");
                });

        User user = User.builder()
                .id(UUID.randomUUID())
                .nombre(request.getNombre())
                .apellido(request.getApellido())
                .direccion(request.getDireccion())
                .telefono(request.getTelefono())
                .correo(request.getCorreo())
                .build();

        User savedUser = userRepository.save(user);

        return UserResponse.builder()
                .id(savedUser.getId())
                .nombre(savedUser.getNombre())
                .apellido(savedUser.getApellido())
                .direccion(savedUser.getDireccion())
                .telefono(savedUser.getTelefono())
                .correo(savedUser.getCorreo())
                .build();
    }
}

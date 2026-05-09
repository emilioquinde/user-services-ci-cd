package com.cat.user_services.unit;

import com.cat.user_services.domain.User;
import com.cat.user_services.dto.UserRegistrationRequest;
import com.cat.user_services.dto.UserResponse;
import com.cat.user_services.exception.UserAlreadyExistsException;
import com.cat.user_services.repository.UserRepository;
import com.cat.user_services.service.UserService;
import com.cat.user_services.service.UserServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserServiceImpl userService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void registerUser_Success() {
        UserRegistrationRequest request = UserRegistrationRequest.builder()
                .nombre("John")
                .apellido("Doe")
                .direccion("123 Main St")
                .telefono("555-1234")
                .correo("john.doe@example.com")
                .build();

        when(userRepository.findByCorreo(request.getCorreo())).thenReturn(Optional.empty());
        when(userRepository.save(any(User.class))).thenAnswer(i -> i.getArguments()[0]);

        UserResponse response = userService.registerUser(request);

        assertNotNull(response);
        assertNotNull(response.getId());
        assertEquals(request.getCorreo(), response.getCorreo());
        verify(userRepository, times(1)).save(any(User.class));
    }

    @Test
    void registerUser_DuplicateEmail_ThrowsException() {
        UserRegistrationRequest request = UserRegistrationRequest.builder()
                .correo("john.doe@example.com")
                .build();

        when(userRepository.findByCorreo(request.getCorreo())).thenReturn(Optional.of(new User()));

        assertThrows(UserAlreadyExistsException.class, () -> userService.registerUser(request));
        verify(userRepository, never()).save(any(User.class));
    }
}

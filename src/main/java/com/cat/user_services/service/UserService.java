package com.cat.user_services.service;

import com.cat.user_services.dto.UserRegistrationRequest;
import com.cat.user_services.dto.UserResponse;

public interface UserService {
    UserResponse registerUser(UserRegistrationRequest request);
}

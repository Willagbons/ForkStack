package com.example.forkstack.business.services;

import com.example.forkstack.models.User;
import com.example.forkstack.models.dtos.LoginRequest;
import com.example.forkstack.models.dtos.RegisterRequest;

public interface UserService {
    /**
     * Allows the user to register an account with ForkStack.
     * @param request - Request made by the user.
     */
    User register(RegisterRequest request);

    /**
     * Allows the user to login to an existing ForkStack account.
     * @param request - Request made by the user.
     */
    User login(LoginRequest request);

    /**
     * Allows the user to logout of their ForkStack account.
     * @param userId - ID of the user that wants to logout.
     */
    User logout(String userId);
}

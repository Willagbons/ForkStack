package com.example.forkstack.business.services;

import com.example.forkstack.business.constants.ValidationMessages;
import com.example.forkstack.business.validation.UserNotFoundException;
import com.example.forkstack.business.validation.UserValidator;
import com.example.forkstack.models.User;
import com.example.forkstack.models.dtos.LoginRequest;
import com.example.forkstack.models.dtos.RegisterRequest;
import com.example.forkstack.persistence.UserPersistence;

public class UserServiceImpl implements UserService {
    private final UserPersistence repo;
    private final UserValidator userValidator;

    public UserServiceImpl(UserPersistence repo, UserValidator userValidator) {
        this.repo = repo;
        this.userValidator = userValidator;

        // Creates a default dev account for easy login if it doesn't already exist.
        String devEmail = "dev@email.com";

        if (repo.getUserByEmail(devEmail) == null) {
            User user = new User("dev", devEmail, "password");
            repo.createUser(user);
        }
    }

    @Override
    public User register(RegisterRequest request) {
        // Trim fields.
        String email = request.getEmail().trim();
        String username = request.getUsername().trim();
        String password = request.getPassword().trim();

        // Validate the inputs.
        userValidator.validateRegister(username, email, password);

        // Enforce uniqueness in email and username by checking whether they
        // already exist.
        User user = repo.getUserByEmail(email);
        if (user != null) throw new IllegalArgumentException(ValidationMessages.USER_ALREADY_EXISTS);
        user = repo.getUserByUsername(username);
        if (user != null) throw new IllegalArgumentException(ValidationMessages.USER_ALREADY_EXISTS);

        // If it doesn't exist, create the new user.
        user = new User(username, email, password);
        repo.createUser(user);

        return user;
    }

    @Override
    public User login(LoginRequest request) {
        // Trim fields.
        String usernameOrEmail = request.getUsernameOrEmail().trim();
        String password = request.getPassword().trim();

        // Validate the inputs.
        userValidator.validateLogin(usernameOrEmail, password);

        User user = getUser(usernameOrEmail);

        // If the user doesn't exist, or their password is wrong, throw an exception.
        if (user == null || !user.getPassword().equals(password)) {
            throw new UserNotFoundException(ValidationMessages.USER_NOT_FOUND);
        }

        // Update user status and save.
        user.setIsLoggedIn(true);
        repo.updateUser(user);

        return user;
    }

    @Override
    public User logout(String id) {
        User user = repo.getUserById(id);
        if (user == null) throw new UserNotFoundException(ValidationMessages.USER_NOT_FOUND);

        // Update user status and save.
        user.setIsLoggedIn(false);
        repo.updateUser(user);

        return user;
    }

    private User getUser(String usernameOrEmail) {
        User user = repo.getUserByEmail(usernameOrEmail);

        if (user == null) {
            user = repo.getUserByUsername(usernameOrEmail);
        }

        return user;
    }
}

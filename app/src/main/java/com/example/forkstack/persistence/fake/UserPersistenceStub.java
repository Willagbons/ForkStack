package com.example.forkstack.persistence.fake;

import com.example.forkstack.models.User;
import com.example.forkstack.persistence.UserPersistence;

import java.util.HashMap;

public class UserPersistenceStub implements UserPersistence {
    // Users keyed by ID
    private final HashMap<String, User> usersById = new HashMap<>();
    // Users keyed by email
    private final HashMap<String, User> usersByEmail = new HashMap<>();
    // Users keyed by username
    private final HashMap<String, User> usersByUsername = new HashMap<>();

    /**
     * Creates a new user in the fake database.
     * @param user - New user entity.
     */
    public void createUser(User user) {
        if (usersById.containsKey(user.getId())) {
            // Should never happen (statistically).
            throw new IllegalArgumentException("Duplicate ID, should never happen.");
        }
        // Put the user in all 3 hashmaps.
        usersById.put(user.getId(), user);
        usersByUsername.put(user.getUsername(), user);
        usersByEmail.put(user.getEmail(), user);
    }

    /**
     * Updates a user that already exists.
     * @param user - User that already exists.
     */
    public void updateUser(User user) {
        if (user.getId() == null || user.getId().isBlank()) {
            throw new IllegalArgumentException("User not found.");
        }
        usersById.put(user.getId(), user);
        usersByUsername.put(user.getUsername(), user);
        usersByEmail.put(user.getEmail(), user);
    }

    /**
     * Delete a user from the fake database using their ID.
     * @param id - ID of the user that is to be deleted.
     */
    public void deleteUser(String id) {
        User user = usersById.remove(id);
        // Delete the user if it exists.
        if (user != null) {
            usersByUsername.remove(user.getUsername());
            usersByEmail.remove(user.getEmail());
        }
    }

    // Getters
    public User getUserById(String id) {
        return usersById.get(id);
    }

    public User getUserByUsername(String username) {
        return usersByUsername.get(username);
    }

    public User getUserByEmail(String email) {
        return usersByEmail.get(email);
    }

    // Helper function for login purposes.
    public User getUserByUsernameOrEmail(String usernameOrEmail) {
        User user = usersByUsername.get(usernameOrEmail);
        if (user == null) user = usersByEmail.get(usernameOrEmail);
        return user;
    }
}

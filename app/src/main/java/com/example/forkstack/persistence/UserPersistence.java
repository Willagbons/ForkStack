package com.example.forkstack.persistence;

import com.example.forkstack.models.User;

public interface UserPersistence {
    /**
     * Creates a new user in the fake database.
     * @param user - New user entity.
     */
    public void createUser(User user);

    /**
     * Updates a user that already exists.
     * @param user - User that already exists.
     */
    public void updateUser(User user);

    /**
     * Delete a user from the fake database using their ID.
     * @param id - ID of the user that is to be deleted.
     */
    public void deleteUser(String id);

    // Getters
    public User getUserById(String id);
    public User getUserByUsername(String username);
    public User getUserByEmail(String email);

    // Helper function for login purposes.
    public User getUserByUsernameOrEmail(String usernameOrEmail);
}

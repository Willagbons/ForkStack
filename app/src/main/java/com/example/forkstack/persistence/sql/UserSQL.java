package com.example.forkstack.persistence.sql;

public class UserSQL {

    public static final String TABLE_NAME = "users";

    public static final String CREATE_TABLE =
            "CREATE TABLE " + TABLE_NAME + " (" +
                    "id TEXT PRIMARY KEY," +
                    "username TEXT UNIQUE NOT NULL," +
                    "email TEXT UNIQUE NOT NULL," +
                    "password TEXT NOT NULL," +
                    "is_logged_in INTEGER NOT NULL" +
                    ");";

    public static final String INSERT_USER =
            "INSERT INTO " + TABLE_NAME +
                    " (id, username, email, password, is_logged_in) VALUES (?, ?, ?, ?, ?)";

    public static final String UPDATE_USER =
            "UPDATE " + TABLE_NAME +
                    " SET username = ?, email = ?, password = ?, is_logged_in = ?" +
                    " WHERE id = ?";

    public static final String DELETE_USER =
            "DELETE FROM " + TABLE_NAME +
                    " WHERE id = ?";

    public static final String GET_BY_ID =
            "SELECT * FROM " + TABLE_NAME +
                    " WHERE id = ?";

    public static final String GET_BY_USERNAME =
            "SELECT * FROM " + TABLE_NAME +
                    " WHERE username = ?";

    public static final String GET_BY_EMAIL =
            "SELECT * FROM " + TABLE_NAME +
                    " WHERE email = ?";

    public static final String GET_BY_USERNAME_OR_EMAIL =
            "SELECT * FROM " + TABLE_NAME +
                    " WHERE username = ? OR email = ?";
}
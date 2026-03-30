package com.example.forkstack.persistence.sql;

public class UserSQL {

    public static final String TABLE_NAME = "users";

    //column names:
    public static final String ID = "id";
    public static final String USERNAME = "username";
    public static final String EMAIL = "email";
    public static final String PASSWORD = "password";
    public static final String IS_LOGGED_IN = "is_logged_in";


    public static final String CREATE_TABLE =
            "CREATE TABLE " + TABLE_NAME + " (" +
                    ID + " TEXT PRIMARY KEY, " +
                    USERNAME + " TEXT UNIQUE NOT NULL, " +
                    EMAIL + " TEXT UNIQUE NOT NULL, " +
                    PASSWORD + " TEXT NOT NULL, " +
                    IS_LOGGED_IN + " INTEGER NOT NULL" +
                    ");";


    public static final String INSERT_USER =
            "INSERT INTO " + TABLE_NAME +
                    " (" + ID + ", " + USERNAME + ", " + EMAIL + ", " + PASSWORD + ", " + IS_LOGGED_IN + ") " +
                    "VALUES (?, ?, ?, ?, ?)";


    public static final String UPDATE_USER =
            "UPDATE " + TABLE_NAME +
                    " SET " +
                    USERNAME + " = ?, " +
                    EMAIL + " = ?, " +
                    PASSWORD + " = ?, " +
                    IS_LOGGED_IN + " = ? " +
                    "WHERE " + ID + " = ?";


    public static final String DELETE_USER =
            "DELETE FROM " + TABLE_NAME +
                    " WHERE " + ID + " = ?";


    public static final String GET_BY_ID =
            "SELECT * FROM " + TABLE_NAME +
                    " WHERE " + ID + " = ?";


    public static final String GET_BY_USERNAME =
            "SELECT * FROM " + TABLE_NAME +
                    " WHERE " + USERNAME + " = ?";


    public static final String GET_BY_EMAIL =
            "SELECT * FROM " + TABLE_NAME +
                    " WHERE " + EMAIL + " = ?";
}
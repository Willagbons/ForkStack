package com.example.forkstack.persistence.sqlite;

import android.database.Cursor;

import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;

import com.example.forkstack.models.User;
import com.example.forkstack.persistence.UserPersistence;
import com.example.forkstack.persistence.sql.UserSQL;

public class UserSQLite implements UserPersistence {

    private final SupportSQLiteOpenHelper dbHelper;

    public UserSQLite(SupportSQLiteOpenHelper dbHelper) {
        this.dbHelper = dbHelper;
    }

    @Override
    public void createUser(User user) {

        SupportSQLiteDatabase db = dbHelper.getWritableDatabase();

        db.execSQL(
                UserSQL.INSERT_USER,
                new Object[]{
                        user.getId(),
                        user.getUsername(),
                        user.getEmail(),
                        user.getPassword(),
                        user.getIsLoggedIn() ? 1 : 0
                }
        );
    }

    @Override
    public void updateUser(User user) {

        SupportSQLiteDatabase db = dbHelper.getWritableDatabase();

        db.execSQL(
                UserSQL.UPDATE_USER,
                new Object[]{
                        user.getUsername(),
                        user.getEmail(),
                        user.getPassword(),
                        user.getIsLoggedIn() ? 1 : 0,
                        user.getId()
                }
        );
    }

    @Override
    public void deleteUser(String id) {

        SupportSQLiteDatabase db = dbHelper.getWritableDatabase();

        db.execSQL(
                UserSQL.DELETE_USER,
                new Object[]{id}
        );
    }

    @Override
    public User getUserById(String id) {

        return getSingleUser(UserSQL.GET_BY_ID, new Object[]{id});
    }

    @Override
    public User getUserByUsername(String username) {

        return getSingleUser(UserSQL.GET_BY_USERNAME, new Object[]{username});
    }

    @Override
    public User getUserByEmail(String email) {

        return getSingleUser(UserSQL.GET_BY_EMAIL, new Object[]{email});
    }

    @Override
    public User getUserByUsernameOrEmail(String usernameOrEmail) {

        return getSingleUser(
                UserSQL.GET_BY_USERNAME_OR_EMAIL,
                new Object[]{usernameOrEmail, usernameOrEmail}
        );
    }

    /**
     * Helper method for retrieving a single user.
     */
    private User getSingleUser(String sql, Object[] args) {

        SupportSQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.query(sql, args);

        User user = null;

        if(cursor.moveToFirst()) {

            String id = cursor.getString(
                    cursor.getColumnIndexOrThrow("id")
            );

            String username = cursor.getString(
                    cursor.getColumnIndexOrThrow("username")
            );

            String email = cursor.getString(
                    cursor.getColumnIndexOrThrow("email")
            );

            String password = cursor.getString(
                    cursor.getColumnIndexOrThrow("password")
            );

            boolean isLoggedIn = cursor.getInt(
                    cursor.getColumnIndexOrThrow("is_logged_in")
            ) == 1;

            user = new User(username, email, password);
            user.setIsLoggedIn(isLoggedIn);
        }

        cursor.close();

        return user;
    }
}
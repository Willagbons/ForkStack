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


    /**
     * creates a user in the database
     * @param user - New user entity.
     */
    @Override
    public void createUser(User user) {
        SupportSQLiteDatabase db = dbHelper.getWritableDatabase();
        db.execSQL(UserSQL.INSERT_USER,
                new Object[]{
                    user.getId(),
                    user.getUsername(),
                    user.getEmail(),
                    user.getPassword(),
                    user.getIsLoggedIn() ? 1 : 0
            }
        );
    }

    /**
     * updates the user in the database, takes a user that
     * @param user - User that already exists.
     */
    @Override
    public void updateUser(User user) {
        SupportSQLiteDatabase db = dbHelper.getWritableDatabase();
        db.execSQL(UserSQL.UPDATE_USER,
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



    /**
     * Helper method for retrieving a single user.
     */
    private User getSingleUser(String sql, Object[] args) {
        SupportSQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query(sql, args);
        User user = null;

        if (cursor.moveToFirst()) {
            user = mapUser(cursor);
        }

        cursor.close();
        return user;
    }

    /**
     * maps the user from a database row into an user object.
     * @param cursor object for the current database row.
     * @return a user object pulled form the database.
     */
    private User mapUser(Cursor cursor) {
        String id = cursor.getString(
                cursor.getColumnIndexOrThrow(UserSQL.ID)
        );

        String username = cursor.getString(
                cursor.getColumnIndexOrThrow(UserSQL.USERNAME)
        );

        String email = cursor.getString(
                cursor.getColumnIndexOrThrow(UserSQL.EMAIL)
        );

        String password = cursor.getString(
                cursor.getColumnIndexOrThrow(UserSQL.PASSWORD)
        );

        boolean isLoggedIn = cursor.getInt(
                cursor.getColumnIndexOrThrow(UserSQL.IS_LOGGED_IN)
        ) == 1;

        return new User(id, username, email, password, isLoggedIn);
    }
}
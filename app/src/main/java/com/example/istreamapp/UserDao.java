package com.example.istreamapp;

// These imports are needed for Room
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

// This DAO handles database operations for users
@Dao
public interface UserDao {

    // This inserts a new user
    @Insert
    void insert(User user);

    // This checks if login details are correct
    @Query("SELECT * FROM user_table WHERE username = :username AND password = :password LIMIT 1")
    User login(String username, String password);

    // This checks if the username already exists
    @Query("SELECT * FROM user_table WHERE username = :username LIMIT 1")
    User getUserByUsername(String username);
}
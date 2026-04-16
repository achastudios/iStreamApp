package com.example.istreamapp;

// These imports are needed for Room
import androidx.room.Entity;
import androidx.room.PrimaryKey;

// This creates the user table in Room
@Entity(tableName = "user_table")
public class User {

    // This is the id for each user
    @PrimaryKey(autoGenerate = true)
    public int id;

    // These are the user details
    public String fullName;
    public String username;
    public String password;

    // This constructor sets the user values
    public User(String fullName, String username, String password) {
        this.fullName = fullName;
        this.username = username;
        this.password = password;
    }
}
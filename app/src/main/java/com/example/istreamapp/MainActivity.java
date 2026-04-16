package com.example.istreamapp;

// These imports are needed for activity actions
import android.content.Intent;
import android.os.Bundle;

// This import is needed for AppCompatActivity
import androidx.appcompat.app.AppCompatActivity;

// This is the launcher activity of the app
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        // This runs when the activity starts
        super.onCreate(savedInstanceState);

        // This sets the layout for MainActivity
        setContentView(R.layout.activity_main);

        // This gets the current logged-in user id
        int currentUserId = SessionManager.getUserId(this);

        // This checks if a user is already logged in
        if (currentUserId != -1) {

            // This opens the home screen if the user is already logged in
            startActivity(new Intent(this, HomeActivity.class));
        } else {

            // This opens the login screen if no user is logged in
            startActivity(new Intent(this, LoginActivity.class));
        }

        // This closes MainActivity so it is not kept in the back stack
        finish();
    }
}
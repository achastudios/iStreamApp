package com.example.istreamapp;

// These imports are needed for activity actions
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

// This import is needed for AppCompatActivity
import androidx.appcompat.app.AppCompatActivity;

// This activity allows the user to log in
public class LoginActivity extends AppCompatActivity {

    // These variables connect to the XML views
    EditText username_input, password_input;
    Button login_button, signup_button;

    // This stores the database instance
    AppDatabase database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        // This runs when the activity starts
        super.onCreate(savedInstanceState);

        // This connects this Java file to activity_login.xml
        setContentView(R.layout.activity_login);

        // These lines connect Java variables to XML ids
        username_input = findViewById(R.id.username_input);
        password_input = findViewById(R.id.password_input);
        login_button = findViewById(R.id.login_button);
        signup_button = findViewById(R.id.signup_button);

        // This gets the database
        database = AppDatabase.getInstance(this);

        // This runs when the login button is clicked
        login_button.setOnClickListener(v -> {

            // These lines get the user input
            String username = username_input.getText().toString().trim();
            String password = password_input.getText().toString().trim();

            // This checks if username is empty
            if (TextUtils.isEmpty(username)) {
                Toast.makeText(this, "Username cannot be empty", Toast.LENGTH_SHORT).show();
                return;
            }

            // This checks if password is empty
            if (TextUtils.isEmpty(password)) {
                Toast.makeText(this, "Password cannot be empty", Toast.LENGTH_SHORT).show();
                return;
            }

            // This checks the login details in Room
            User user = database.userDao().login(username, password);

            // This checks if the login is valid
            if (user != null) {

                // This saves the current user id
                SessionManager.saveUserId(this, user.id);

                // This opens the home screen
                startActivity(new Intent(this, HomeActivity.class));
                finish();
            } else {

                // This shows an error message
                Toast.makeText(this, "Invalid username or password", Toast.LENGTH_SHORT).show();
            }
        });

        // This opens the sign up screen
        signup_button.setOnClickListener(v -> {
            startActivity(new Intent(this, SignUpActivity.class));
        });
    }
}
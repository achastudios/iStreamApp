package com.example.istreamapp;

// These imports are needed for activity actions
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

// This import is needed for AppCompatActivity
import androidx.appcompat.app.AppCompatActivity;

// This activity allows the user to create an account
public class SignUpActivity extends AppCompatActivity {

    // These variables connect to the XML views
    EditText fullname_input, username_input, password_input, confirm_password_input;
    Button create_account_button;

    // This stores the database instance
    AppDatabase database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        // This runs when the activity starts
        super.onCreate(savedInstanceState);

        // This connects this Java file to activity_signup.xml
        setContentView(R.layout.activity_signup);

        // These lines connect Java variables to XML ids
        fullname_input = findViewById(R.id.fullname_input);
        username_input = findViewById(R.id.username_input);
        password_input = findViewById(R.id.password_input);
        confirm_password_input = findViewById(R.id.confirm_password_input);
        create_account_button = findViewById(R.id.create_account_button);

        // This gets the database
        database = AppDatabase.getInstance(this);

        // This runs when the create account button is clicked
        create_account_button.setOnClickListener(v -> {

            // These lines get the user input
            String fullName = fullname_input.getText().toString().trim();
            String username = username_input.getText().toString().trim();
            String password = password_input.getText().toString().trim();
            String confirmPassword = confirm_password_input.getText().toString().trim();

            // This checks if full name is empty
            if (TextUtils.isEmpty(fullName)) {
                Toast.makeText(this, "Full name cannot be empty", Toast.LENGTH_SHORT).show();
                return;
            }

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

            // This checks if confirm password is empty
            if (TextUtils.isEmpty(confirmPassword)) {
                Toast.makeText(this, "Confirm password cannot be empty", Toast.LENGTH_SHORT).show();
                return;
            }

            // This checks if passwords match
            if (!password.equals(confirmPassword)) {
                Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show();
                return;
            }

            // This checks if the username already exists
            User existingUser = database.userDao().getUserByUsername(username);
            if (existingUser != null) {
                Toast.makeText(this, "Username already exists", Toast.LENGTH_SHORT).show();
                return;
            }

            // This creates the new user object
            User user = new User(fullName, username, password);

            // This saves the user into Room
            database.userDao().insert(user);

            // This shows a success message
            Toast.makeText(this, "Account created successfully", Toast.LENGTH_SHORT).show();

            // This closes the sign up screen
            finish();
        });
    }
}
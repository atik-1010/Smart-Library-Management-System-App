package com.sbb.libraryapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import java.util.Map;

import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.HashMap;
public class RegisterActivity extends AppCompatActivity {

    private EditText nameEditText, enrollmentEditText, libraryCardEditText, emailEditText, passwordEditText, confirmPasswordEditText;
    private Spinner roleSpinner;
    private CheckBox agreeCheckbox;
    private Button registerButton;

    private DatabaseReference databaseRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        roleSpinner = findViewById(R.id.roleSpinner);
        nameEditText = findViewById(R.id.nameEditText);
        enrollmentEditText = findViewById(R.id.enrollmentEditText);
        libraryCardEditText = findViewById(R.id.libraryCardEditText);
        emailEditText = findViewById(R.id.emailEditText);
        passwordEditText = findViewById(R.id.passwordEditText);
        confirmPasswordEditText = findViewById(R.id.confirmPasswordEditText);
        agreeCheckbox = findViewById(R.id.agreeCheckbox);
        registerButton = findViewById(R.id.registerButton);

        // Set up spinner
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, new String[]{"Admin", "User"});
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        roleSpinner.setAdapter(adapter);

        databaseRef = FirebaseDatabase.getInstance().getReference("users");

        registerButton.setOnClickListener(v -> registerUser());
    }


private void registerUser() {
    String role = roleSpinner.getSelectedItem().toString();
    String name = nameEditText.getText().toString().trim();
    String enrollment = enrollmentEditText.getText().toString().trim();
    String libraryCard = libraryCardEditText.getText().toString().trim();
    String email = emailEditText.getText().toString().trim();
    String password = passwordEditText.getText().toString().trim();
    String confirmPassword = confirmPasswordEditText.getText().toString().trim();

    if (name.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
        Toast.makeText(this, "Please fill all required fields", Toast.LENGTH_SHORT).show();
        return;
    }

    if (!password.equals(confirmPassword)) {
        Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show();
        return;
    }

    if (!agreeCheckbox.isChecked()) {
        Toast.makeText(this, "You must agree to continue", Toast.LENGTH_SHORT).show();
        return;
    }

    // Create user with email and password
    FirebaseAuth.getInstance().createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener(task -> {
                if (task.isSuccessful()) {
                    FirebaseUser firebaseUser = FirebaseAuth.getInstance().getCurrentUser();
                    if (firebaseUser != null) {
                        String userId = firebaseUser.getUid();

                        Map<String, String> userMap = new HashMap<>();
                        userMap.put("role", role);
                        userMap.put("name", name);
                        userMap.put("enrollment", enrollment);
                        userMap.put("libraryCard", libraryCard);
                        userMap.put("email", email);
                        // Never store password in DB. So skipping password field.

                        databaseRef.child(userId).setValue(userMap)
                                .addOnSuccessListener(unused -> {
                                    Toast.makeText(RegisterActivity.this, "Registration Successful", Toast.LENGTH_SHORT).show();
                                    FirebaseAuth.getInstance().signOut(); // optional: logout after registration
                                    startActivity(new Intent(RegisterActivity.this, LoginActivity.class)); // go to login
                                    finish();
                                })
                                .addOnFailureListener(e -> Toast.makeText(RegisterActivity.this, "Database Error: " + e.getMessage(), Toast.LENGTH_SHORT).show());
                    }
                } else {
                    Toast.makeText(RegisterActivity.this, "Auth Failed: " + task.getException().getMessage(), Toast.LENGTH_SHORT).show();
                }
            });
}

}

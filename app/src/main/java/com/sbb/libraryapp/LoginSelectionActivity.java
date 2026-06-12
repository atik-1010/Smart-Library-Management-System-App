package com.sbb.libraryapp;

import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

public class LoginSelectionActivity extends AppCompatActivity {

    Spinner spinnerRole;
    EditText etUserId, etPassword;
    ImageView ivTogglePassword;
    Button btnLogin;
    TextView tvSignUp;
    boolean isPasswordVisible = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login); // XML should have the Spinner

        spinnerRole = findViewById(R.id.spinnerRole);
        etUserId = findViewById(R.id.etUserId);
        etPassword = findViewById(R.id.etPassword);
        ivTogglePassword = findViewById(R.id.ivTogglePassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvSignUp = findViewById(R.id.tvSignUp);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item,
                new String[]{"Select Role", "User", "Admin"});
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerRole.setAdapter(adapter);

        ivTogglePassword.setOnClickListener(v -> {
            isPasswordVisible = !isPasswordVisible;
            etPassword.setInputType(isPasswordVisible ?
                    InputType.TYPE_CLASS_TEXT :
                    (InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD));
            etPassword.setSelection(etPassword.getText().length());
        });

        btnLogin.setOnClickListener(v -> {
            String selectedRole = spinnerRole.getSelectedItem().toString();
            if (selectedRole.equals("User")) {
                Intent intent = new Intent(LoginSelectionActivity.this, LoginActivity.class);
                startActivity(intent);
            } else if (selectedRole.equals("Admin")) {
                Intent intent = new Intent(LoginSelectionActivity.this, AdminLoginActivity.class);
                startActivity(intent);
            } else {
                Toast.makeText(this, "Please select a role", Toast.LENGTH_SHORT).show();
            }
        });

        tvSignUp.setOnClickListener(v -> {
            Intent intent = new Intent(LoginSelectionActivity.this, RegisterActivity.class);
            startActivity(intent);
        });
    }
}

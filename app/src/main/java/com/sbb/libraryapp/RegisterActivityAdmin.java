package com.sbb.libraryapp;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivityAdmin extends AppCompatActivity {

    EditText etName, etEnrollment, etLibraryCard, etEmail, etPassword, etConfirmPass;
    Spinner spinnerRole;
    CheckBox cbAgree;
    Button btnRegister;
    TextView tvLogin;
    ImageView ivTogglePass, ivToggleConfirmPass;
    boolean isPassVisible = false, isConfirmVisible = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        // Initialize UI elements
        etName = findViewById(R.id.etName);
        etEnrollment = findViewById(R.id.etEnrollment);
        etLibraryCard = findViewById(R.id.etLibraryCard);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etConfirmPass = findViewById(R.id.etConfirmPass);
        spinnerRole = findViewById(R.id.spinnerRole);
        cbAgree = findViewById(R.id.cbAgree);
        btnRegister = findViewById(R.id.btnRegister);
        tvLogin = findViewById(R.id.tvLogin);
        ivTogglePass = findViewById(R.id.ivTogglePass);
        ivToggleConfirmPass = findViewById(R.id.ivToggleConfirmPass);

        // Set up Spinner (roles: User, Admin)
        ArrayAdapter<String> roleAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item,
                new String[]{"User", "Admin"});
        roleAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerRole.setAdapter(roleAdapter);

        // Spinner change listener
        spinnerRole.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                String selectedRole = spinnerRole.getSelectedItem().toString();
                if (selectedRole.equalsIgnoreCase("Admin")) {
                    etEnrollment.setEnabled(false);
                    etEnrollment.setText("");
                    etEnrollment.setHintTextColor(Color.GRAY);

                    etLibraryCard.setEnabled(false);
                    etLibraryCard.setText("");
                    etLibraryCard.setHintTextColor(Color.GRAY);
                } else {
                    etEnrollment.setEnabled(true);
                    etEnrollment.setHintTextColor(Color.BLACK);

                    etLibraryCard.setEnabled(true);
                    etLibraryCard.setHintTextColor(Color.BLACK);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) { }
        });

        // Toggle password visibility
        ivTogglePass.setOnClickListener(v -> {
            isPassVisible = !isPassVisible;
            etPassword.setInputType(isPassVisible ?
                    (android.text.InputType.TYPE_CLASS_TEXT) :
                    (android.text.InputType.TYPE_CLASS_TEXT | android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD));
            etPassword.setSelection(etPassword.getText().length());
        });

        ivToggleConfirmPass.setOnClickListener(v -> {
            isConfirmVisible = !isConfirmVisible;
            etConfirmPass.setInputType(isConfirmVisible ?
                    (android.text.InputType.TYPE_CLASS_TEXT) :
                    (android.text.InputType.TYPE_CLASS_TEXT | android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD));
            etConfirmPass.setSelection(etConfirmPass.getText().length());
        });

        // Handle register click
        btnRegister.setOnClickListener(view -> {
            String name = etName.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String pass = etPassword.getText().toString();
            String confirmPass = etConfirmPass.getText().toString();

            if (name.isEmpty() || email.isEmpty() || pass.isEmpty() || confirmPass.isEmpty()) {
                Toast.makeText(this, "Please fill all required fields", Toast.LENGTH_SHORT).show();
            } else if (!cbAgree.isChecked()) {
                Toast.makeText(this, "Please agree to the terms", Toast.LENGTH_SHORT).show();
            } else if (!pass.equals(confirmPass)) {
                Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Registered Successfully!", Toast.LENGTH_SHORT).show();
                // TODO: Save to DB
            }
        });

        // Already Registered? Sign in
        tvLogin.setOnClickListener(v -> {
            Intent intent = new Intent(RegisterActivityAdmin.this, LoginActivity.class);
            startActivity(intent);
            finish();
        });
    }
}

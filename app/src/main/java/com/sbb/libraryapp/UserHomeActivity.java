package com.sbb.libraryapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class UserHomeActivity extends AppCompatActivity {

    Button btnSearch, btnSeeBooks, btnReissue, btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_home);

        btnSearch = findViewById(R.id.btn_search);
        btnSeeBooks = findViewById(R.id.btn_see_books);
        btnReissue = findViewById(R.id.btn_reissue);
        btnLogout = findViewById(R.id.btn_logout);

        btnSearch.setOnClickListener(v -> {
            Intent intent = new Intent(UserHomeActivity.this, SearchActivity.class);
            startActivity(intent);
        });

        btnSeeBooks.setOnClickListener(v -> {
            // ✅ Now going to SeeBookActivity instead of MyBooksActivity
            Intent intent = new Intent(UserHomeActivity.this, SeeBookActivity.class);
            startActivity(intent);
        });

        btnReissue.setOnClickListener(v -> {
            Intent intent = new Intent(UserHomeActivity.this, ReissueActivity.class);
            startActivity(intent);
        });

        btnLogout.setOnClickListener(v -> {
            Intent intent = new Intent(UserHomeActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });
    }
}

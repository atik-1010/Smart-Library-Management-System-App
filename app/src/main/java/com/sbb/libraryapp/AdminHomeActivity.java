package com.sbb.libraryapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class AdminHomeActivity extends AppCompatActivity {

    Button btnSearch, btnAddBook, btnRemoveBook, btnUpdate, btnIssue, btnReturn,
            btnReissue, btnCollectFine, btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_home);

        btnSearch = findViewById(R.id.btn_search);
        btnAddBook = findViewById(R.id.btn_add_book);
        btnRemoveBook = findViewById(R.id.btn_remove_book);
        btnUpdate = findViewById(R.id.btn_update);
        btnIssue = findViewById(R.id.btn_issue);
        btnReturn = findViewById(R.id.btn_return);
        btnReissue = findViewById(R.id.btn_reissue);
        btnCollectFine = findViewById(R.id.btn_collect_fine);
        btnLogout = findViewById(R.id.btn_logout);

        btnSearch.setOnClickListener(v -> startActivity(new Intent(this, SearchActivity.class)));
        btnAddBook.setOnClickListener(v -> startActivity(new Intent(this, AddBookActivity.class)));
        btnRemoveBook.setOnClickListener(v -> startActivity(new Intent(this, RemoveBookActivity.class)));
        btnUpdate.setOnClickListener(v -> startActivity(new Intent(this, UpdateBookActivity.class)));
        btnIssue.setOnClickListener(v -> startActivity(new Intent(this, IssueBookActivity.class)));
        btnReturn.setOnClickListener(v -> startActivity(new Intent(this, ReturnBookActivity.class)));
        btnReissue.setOnClickListener(v -> startActivity(new Intent(this, ReissueBookActivity.class)));
        btnCollectFine.setOnClickListener(v -> startActivity(new Intent(this, CollectFineActivity.class)));

        btnLogout.setOnClickListener(v -> {
            // Add session clearing if needed
            Intent intent = new Intent(this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });
    }
}

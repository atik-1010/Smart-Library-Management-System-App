package com.sbb.libraryapp;

import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import java.util.HashMap;
import java.util.Map;

public class SeeBookActivity extends AppCompatActivity {

    private LinearLayout bookListLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_see_book);

        bookListLayout = findViewById(R.id.bookListLayout);

        // Add mock books manually
        for (int i = 1; i <= 4; i++) {
            Map<String, Object> book = new HashMap<>();
            book.put("id", "BK10" + i);
            book.put("title", "Book Title " + i);
            book.put("type", "Science");
            book.put("issueDate", "2025-07-2" + i);
            book.put("dueDate", "2025-08-2" + i);
            addBookCard(book);
        }
    }

    private void addBookCard(Map<String, Object> book) {
        TextView card = new TextView(this);
        card.setText("ID : " + book.get("id") +
                "\nTitle : " + book.get("title") +
                "\nType : " + book.get("type") +
                "\nIssue Date : " + book.get("issueDate") +
                "\nDue Date : " + book.get("dueDate"));
        card.setPadding(30, 30, 30, 30);
        card.setTextSize(16);
        card.setTextColor(0xFF000000);
        card.setBackgroundColor(0xFFE0F7FA); // Light blue card

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        params.setMargins(0, 24, 0, 0);
        card.setLayoutParams(params);

        bookListLayout.addView(card);
    }
}

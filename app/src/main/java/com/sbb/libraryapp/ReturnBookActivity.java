package com.sbb.libraryapp;


import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ReturnBookActivity extends AppCompatActivity {

    private EditText bookIdInput, cardNoInput;
    private Button returnButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_return_book);

        bookIdInput = findViewById(R.id.bookIdInput);
        cardNoInput = findViewById(R.id.cardNoInput);
        returnButton = findViewById(R.id.returnButton);

        returnButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String bookId = bookIdInput.getText().toString().trim();
                String cardNo = cardNoInput.getText().toString().trim();

                if (bookId.isEmpty() || cardNo.isEmpty()) {
                    Toast.makeText(ReturnBookActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                } else {
                    // Handle return logic here
                    Toast.makeText(ReturnBookActivity.this, "Book Returned Successfully!", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}

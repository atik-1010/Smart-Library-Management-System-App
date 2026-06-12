package com.sbb.libraryapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.firestore.*;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class ReissueBookActivity extends AppCompatActivity {

    private EditText bookIdInput, cardNoInput;
    private Button reissueButton;

    private FirebaseFirestore firestore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reissue_book);

        bookIdInput = findViewById(R.id.bookIdInput);
        cardNoInput = findViewById(R.id.cardNoInput);
        reissueButton = findViewById(R.id.reissueButton);

        // Initialize Firestore
        firestore = FirebaseFirestore.getInstance();

        reissueButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String bookId = bookIdInput.getText().toString().trim();
                String cardNo = cardNoInput.getText().toString().trim();

                if (bookId.isEmpty() || cardNo.isEmpty()) {
                    Toast.makeText(ReissueBookActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                } else {
                    reissueBook(bookId);
                }
            }
        });
    }

    private void reissueBook(String bookId) {
        DocumentReference bookRef = firestore.collection("Books").document(bookId);

        bookRef.get().addOnSuccessListener(documentSnapshot -> {
            if (documentSnapshot.exists()) {
                String newDueDate = getNextDate(7);

                Map<String, Object> updateData = new HashMap<>();
                updateData.put("dueDate", newDueDate);

                bookRef.update(updateData)
                        .addOnSuccessListener(unused -> Toast.makeText(ReissueBookActivity.this,
                                "Book Re-Issued.\nNew Due Date: " + newDueDate,
                                Toast.LENGTH_LONG).show())
                        .addOnFailureListener(e -> Toast.makeText(ReissueBookActivity.this,
                                "Failed to re-issue book", Toast.LENGTH_SHORT).show());

            } else {
                Toast.makeText(ReissueBookActivity.this, "Book ID not found!", Toast.LENGTH_SHORT).show();
            }
        }).addOnFailureListener(e -> Toast.makeText(ReissueBookActivity.this,
                "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show());
    }

    private String getNextDate(int daysToAdd) {
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DAY_OF_YEAR, daysToAdd);
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yy", Locale.getDefault());
        return sdf.format(calendar.getTime());
    }
}

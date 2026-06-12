package com.sbb.libraryapp;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.firestore.*;

public class RemoveBookActivity extends AppCompatActivity {

    EditText editTextBookId;
    Button buttonFind;

    private FirebaseFirestore firestore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_remove_book);

        editTextBookId = findViewById(R.id.editTextBookId);
        buttonFind = findViewById(R.id.buttonFind);
        firestore = FirebaseFirestore.getInstance();

        buttonFind.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String bookId = editTextBookId.getText().toString().trim();

                if (bookId.isEmpty()) {
                    Toast.makeText(RemoveBookActivity.this, "Please enter Book ID.", Toast.LENGTH_SHORT).show();
                } else {
                    removeBookFromFirestore(bookId);
                }
            }
        });
    }

    private void removeBookFromFirestore(String bookId) {
        DocumentReference docRef = firestore.collection("books").document(bookId);

        // First check if book exists
        docRef.get().addOnSuccessListener(documentSnapshot -> {
            if (documentSnapshot.exists()) {
                docRef.delete()
                        .addOnSuccessListener(aVoid -> {
                            Toast.makeText(RemoveBookActivity.this, "Book deleted successfully!", Toast.LENGTH_SHORT).show();
                            editTextBookId.setText("");
                        })
                        .addOnFailureListener(e -> {
                            Toast.makeText(RemoveBookActivity.this, "Deletion failed: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                        });
            } else {
                Toast.makeText(RemoveBookActivity.this, "Book ID not found!", Toast.LENGTH_SHORT).show();
            }
        }).addOnFailureListener(e -> {
            Toast.makeText(RemoveBookActivity.this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        });
    }
}

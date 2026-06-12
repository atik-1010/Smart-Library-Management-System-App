package com.sbb.libraryapp;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class AddBookActivity extends AppCompatActivity {

    EditText editTextId, editTextTitle, editTextUnits;
    Spinner spinnerCategory;
    Button buttonAdd;

    FirebaseFirestore firestore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_book);

        // Initialize views
        editTextId = findViewById(R.id.editTextId);
        editTextTitle = findViewById(R.id.editTextTitle);
        editTextUnits = findViewById(R.id.editTextUnits);
        spinnerCategory = findViewById(R.id.spinnerCategory);
        buttonAdd = findViewById(R.id.buttonAdd);

        // Initialize Firestore
        firestore = FirebaseFirestore.getInstance();

        // Set up Spinner values
        String[] categories = {"Fiction", "Non-Fiction", "Science", "History", "Technology"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, categories);
        spinnerCategory.setAdapter(adapter);

        // Button click
        buttonAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String id = editTextId.getText().toString().trim();
                String title = editTextTitle.getText().toString().trim();
                String category = spinnerCategory.getSelectedItem().toString();
                String units = editTextUnits.getText().toString().trim();

                if (id.isEmpty() || title.isEmpty() || units.isEmpty()) {
                    Toast.makeText(AddBookActivity.this, "Please fill in all fields.", Toast.LENGTH_SHORT).show();
                } else {
                    addBookToFirestore(id, title, category, units);
                }
            }
        });
    }

    private void addBookToFirestore(String id, String title, String category, String units) {
        Map<String, Object> bookMap = new HashMap<>();
        bookMap.put("id", id);
        bookMap.put("title", title);
        bookMap.put("category", category);
        bookMap.put("units", Integer.parseInt(units)); // make sure this is a number

        firestore.collection("books").document(id)
                .set(bookMap)
                .addOnSuccessListener(aVoid -> {
                    Toast.makeText(AddBookActivity.this, "Book added successfully!", Toast.LENGTH_SHORT).show();
                    clearFields();
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(AddBookActivity.this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }

    private void clearFields() {
        editTextId.setText("");
        editTextTitle.setText("");
        editTextUnits.setText("");
        spinnerCategory.setSelection(0);
    }
}

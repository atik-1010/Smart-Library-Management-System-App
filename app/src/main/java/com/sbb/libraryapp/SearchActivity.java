package com.sbb.libraryapp;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.firestore.*;

import java.util.Map;

public class SearchActivity extends AppCompatActivity {

    private EditText idInput, titleInput;
    private Spinner categorySpinner;
    private CheckBox availableCheckbox;
    private Button goButton;

    private FirebaseFirestore firestore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search_book);

        idInput = findViewById(R.id.idInput);
        titleInput = findViewById(R.id.titleInput);
        categorySpinner = findViewById(R.id.categorySpinner);
        availableCheckbox = findViewById(R.id.availableCheckbox);
        goButton = findViewById(R.id.goButton);

        firestore = FirebaseFirestore.getInstance();

        String[] categories = {"All", "Fiction", "Non-Fiction", "Science", "History"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, categories);
        categorySpinner.setAdapter(adapter);

        goButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String id = idInput.getText().toString().trim();
                String title = titleInput.getText().toString().trim();
                String category = categorySpinner.getSelectedItem().toString();
                boolean showAvailableOnly = availableCheckbox.isChecked();

                Query query = firestore.collection("books");

                if (!id.isEmpty()) {
                    query = query.whereEqualTo("id", id);
                }


                query.get().addOnSuccessListener(queryDocumentSnapshots -> {
                    if (queryDocumentSnapshots.isEmpty()) {
                        Toast.makeText(SearchActivity.this, "No matching books found.", Toast.LENGTH_SHORT).show();
                    } else {
                        StringBuilder result = new StringBuilder();
                        for (DocumentSnapshot doc : queryDocumentSnapshots) {
                            Map<String, Object> book = doc.getData();
                            result.append("ID: ").append(book.get("id")).append("\n")
                                    .append("Title: ").append(book.get("title")).append("\n")
                                    .append("Category: ").append(book.get("category")).append("\n")
                                    .append("Units: ").append(book.get("units")).append("\n\n");
                        }

                        showResults(result.toString());
                    }
                }).addOnFailureListener(e ->
                        Toast.makeText(SearchActivity.this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show()
                );
            }
        });
    }

    private void showResults(String message) {
        new android.app.AlertDialog.Builder(this)
                .setTitle("Search Results")
                .setMessage(message)
                .setPositiveButton("OK", null)
                .show();
    }
}

package com.sbb.libraryapp;


import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class UpdateBookActivity extends AppCompatActivity {

    EditText editTextId, editTextTitle, editTextUnits;
    Spinner spinnerCategory;
    Button buttonUpdate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update_book);

        // Bind UI elements
        editTextId = findViewById(R.id.editTextId);
        editTextTitle = findViewById(R.id.editTextTitle);
        editTextUnits = findViewById(R.id.editTextUnits);
        spinnerCategory = findViewById(R.id.spinnerCategory);
        buttonUpdate = findViewById(R.id.buttonUpdate);

        // Spinner setup
        String[] categories = {"Fiction", "Non-Fiction", "Science", "History", "Technology"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, categories);
        spinnerCategory.setAdapter(adapter);

        // Update button logic
        buttonUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String id = editTextId.getText().toString().trim();
                String title = editTextTitle.getText().toString().trim();
                String category = spinnerCategory.getSelectedItem().toString();
                String units = editTextUnits.getText().toString().trim();

                if (id.isEmpty() || title.isEmpty() || units.isEmpty()) {
                    Toast.makeText(UpdateBookActivity.this, "Please fill all fields.", Toast.LENGTH_SHORT).show();
                } else {
                    // Perform update operation here (e.g., update in SQLite or Firebase)
                    Toast.makeText(UpdateBookActivity.this, "Book with ID " + id + " updated successfully!", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}

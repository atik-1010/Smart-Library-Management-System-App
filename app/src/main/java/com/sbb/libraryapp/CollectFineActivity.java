package com.sbb.libraryapp;


import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class CollectFineActivity extends AppCompatActivity {

    private EditText cardNoInput;
    private Button collectButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_collect_fine);

        cardNoInput = findViewById(R.id.cardNoInput);
        collectButton = findViewById(R.id.collectButton);

        collectButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String cardNo = cardNoInput.getText().toString().trim();

                if (cardNo.isEmpty()) {
                    Toast.makeText(CollectFineActivity.this, "Please enter Card No.", Toast.LENGTH_SHORT).show();
                } else {
                    // Logic to collect fine goes here
                    Toast.makeText(CollectFineActivity.this,
                            "Fine collected for Card No: " + cardNo,
                            Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}

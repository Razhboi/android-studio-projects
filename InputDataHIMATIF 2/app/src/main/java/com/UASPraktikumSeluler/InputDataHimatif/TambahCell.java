package com.UASPraktikumSeluler.InputDataHimatif;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class TambahCell extends AppCompatActivity {

    private EditText inputName, inputType;
    private Button addItemButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.tambah_cell);

        inputName = findViewById(R.id.inputName);   // These IDs must match the XML
        inputType = findViewById(R.id.inputType);

        inputName.setText(getIntent().getStringExtra("name"));
        inputType.setText(getIntent().getStringExtra("type"));

        addItemButton = findViewById(R.id.addItemButton);

        addItemButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = inputName.getText().toString();
                String type = inputType.getText().toString();

                if (!name.isEmpty() && !type.isEmpty()) {
                    Intent resultIntent = new Intent();
                    resultIntent.putExtra("name", name);
                    resultIntent.putExtra("type", type);
                    setResult(Activity.RESULT_OK, resultIntent);
                    finish();
                }
            }
        });
    }
}


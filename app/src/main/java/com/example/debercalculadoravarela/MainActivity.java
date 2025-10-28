package com.example.debercalculadoravarela;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private EditText inputNumber;
    private TextView resultText;
    private Button btnToBinary, btnToHex;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputNumber = findViewById(R.id.inputNumber);
        resultText = findViewById(R.id.resultText);
        btnToBinary = findViewById(R.id.btnToBinary);
        btnToHex = findViewById(R.id.btnToHex);

        btnToBinary.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                convertToBinary();
            }
        });

        btnToHex.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                convertToHex();
            }
        });
    }

    private void convertToBinary() {
        String input = inputNumber.getText().toString();
        if (input.isEmpty()) {
            Toast.makeText(this, "Por favor ingresa un número", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int number = Integer.parseInt(input);
            String binary = Integer.toBinaryString(number);
            resultText.setText("Binario: " + binary);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Número inválido", Toast.LENGTH_SHORT).show();
        }
    }

    private void convertToHex() {
        String input = inputNumber.getText().toString();
        if (input.isEmpty()) {
            Toast.makeText(this, "Por favor ingresa un número", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int number = Integer.parseInt(input);
            String hex = Integer.toHexString(number).toUpperCase();
            resultText.setText("Hexadecimal: " + hex);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Número inválido", Toast.LENGTH_SHORT).show();
        }
    }
}

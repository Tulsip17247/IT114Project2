
package com.example.project2;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.InetSocketAddress;

public class OperationActivity extends AppCompatActivity {

    private EditText operation;
    private EditText number1;
    private EditText number2;
    private TextView resultText;
    private Button calculateButton;

    private String host;
    private int port;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_operation);

        host = getIntent().getStringExtra("host");
        port = getIntent().getIntExtra("port", 5050);

        operation = findViewById(R.id.operation);
        number1 = findViewById(R.id.number1);
        number2 = findViewById(R.id.number2);
        resultText = findViewById(R.id.resultText);

        calculateButton = findViewById(R.id.calculateButton);
        Button backButton = findViewById(R.id.backButton);

        calculateButton.setOnClickListener(v -> {

            String op = operation.getText().toString();
            String num1 = number1.getText().toString();
            String num2 = number2.getText().toString();

            calculateButton.setEnabled(false);
            resultText.setText("Processing...");

            new Thread(() -> sendRequest(op, num1, num2)).start();
        });

        backButton.setOnClickListener(v -> finish());
    }

    private void sendRequest(String op, String num1, String num2) {

        try (Socket socket = new Socket()) {

            socket.connect(new InetSocketAddress(host, port), 5000);
            socket.setSoTimeout(5000);

            PrintWriter output = new PrintWriter(
                    socket.getOutputStream(), true);

            BufferedReader input = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            output.println(op);
            output.println(num1);
            output.println(num2);

            String result = input.readLine();

            runOnUiThread(() -> {
                if (result == null) {
                    resultText.setText("No response from server");
                } else {
                    resultText.setText("Result: " + result);
                }
            });

        } catch (Exception e) {

            runOnUiThread(() -> {
                resultText.setText("Connection error: " + e.getMessage());
                calculateButton.setEnabled(true);
            });
        }
    }
}

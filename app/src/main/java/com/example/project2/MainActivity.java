
package com.example.project2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText serverAddress;
    private EditText serverPort;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        serverAddress = findViewById(R.id.serverAddress);
        serverPort = findViewById(R.id.serverPort);

        Button connectButton = findViewById(R.id.connectButton);

        connectButton.setOnClickListener(v -> {

            String host = serverAddress.getText().toString().trim();
            String portText = serverPort.getText().toString().trim();

            if (host.isEmpty() || portText.isEmpty()) {
                Toast.makeText(this,
                        "Enter server address and port",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                int port = Integer.parseInt(portText);

                if (port < 1 || port > 65535) {
                    throw new NumberFormatException();
                }

                Intent intent = new Intent(
                        MainActivity.this,
                        OperationActivity.class);

                intent.putExtra("host", host);
                intent.putExtra("port", port);

                startActivity(intent);

            } catch (NumberFormatException e) {
                Toast.makeText(this,
                        "Invalid port number",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}

package com.example.interfazclase;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private Button btnN1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        btnN1 = findViewById(R.id.btnToast);
        btnN1.setOnClickListener(view ->
                Toast.makeText(MainActivity.this, "¡Presionaste el boton!", Toast.LENGTH_SHORT).show()
        );
    }
}
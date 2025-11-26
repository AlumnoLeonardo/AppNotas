package com.example.appnotas;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnNuevaNota = findViewById(R.id.btnNuevaNota);
        Button btnNotaVoz = findViewById(R.id.btnNotaVoz);
        Button btnNotasGuardadas = findViewById(R.id.btnNotasGuardadas);

        btnNuevaNota.setOnClickListener(v -> {
            Intent intent = new Intent(this, NewNoteActivity.class);
            startActivity(intent);
        });

        btnNotaVoz.setOnClickListener(v -> {
            Intent intent = new Intent(this, VoiceNoteActivity.class);
            startActivity(intent);
        });

        btnNotasGuardadas.setOnClickListener(v -> {
            Intent intent = new Intent(this, SavedNotesActivity.class);
            startActivity(intent);
        });
    }
}

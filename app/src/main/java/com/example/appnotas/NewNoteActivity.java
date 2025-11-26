package com.example.appnotas;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class NewNoteActivity extends AppCompatActivity {

    private EditText editNuevaNota;
    private Button btnGuardarNota;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_new_note);

        editNuevaNota = findViewById(R.id.editNuevaNota);
        btnGuardarNota = findViewById(R.id.btnGuardarNota);

        btnGuardarNota.setOnClickListener(v -> {
            String texto = editNuevaNota.getText().toString();
            if (!texto.isEmpty()) {
                Utils.guardarNota(this, texto);
                finish();
            }
        });
    }
}

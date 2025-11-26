package com.example.appnotas;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;

public class EditNoteActivity extends AppCompatActivity {

    private EditText editNota;
    private Button btnGuardar, btnEliminar, btnVolver;
    private int notaPos;
    private List<String> notas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_note);

        editNota = findViewById(R.id.editNota);
        btnGuardar = findViewById(R.id.btnGuardar);
        btnEliminar = findViewById(R.id.btnEliminar);
        btnVolver = findViewById(R.id.btnVolver);

        // ✅ Cargar notas
        notas = Utils.leerNotas(this);
        notaPos = getIntent().getIntExtra("nota_pos", -1);
        String texto = getIntent().getStringExtra("nota_texto");

        if (texto != null) {
            editNota.setText(texto);
        }

        // ✅ Guardar cambios
        btnGuardar.setOnClickListener(v -> {
            if (notaPos >= 0) {
                notas.set(notaPos, editNota.getText().toString());
                Utils.guardarNotas(this, notas);
            }
            finish();
        });

        // ✅ Eliminar nota
        btnEliminar.setOnClickListener(v -> {
            if (notaPos >= 0) {
                notas.remove(notaPos);
                Utils.guardarNotas(this, notas);
            }
            finish();
        });

        // ✅ Volver sin cambios
        btnVolver.setOnClickListener(v -> finish());
    }
}

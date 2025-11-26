package com.example.appnotas;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class SavedNotesActivity extends AppCompatActivity {

    private RecyclerView recyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_saved_notes);

        recyclerView = findViewById(R.id.recyclerNotas);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        cargarNotas();
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargarNotas();
    }

    private void cargarNotas() {
        List<String> notas = Utils.leerNotas(this);
        recyclerView.setAdapter(new NotasAdapter(notas, (nota, position) -> {
            Intent intent = new Intent(this, EditNoteActivity.class);
            intent.putExtra("nota_pos", position);
            intent.putExtra("nota_texto", nota);
            startActivity(intent);
        }));
    }
}

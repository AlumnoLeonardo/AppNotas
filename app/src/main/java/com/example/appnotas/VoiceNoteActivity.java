package com.example.appnotas;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.speech.RecognizerIntent;
import android.speech.SpeechRecognizer;
import android.content.Intent;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import java.util.ArrayList;
import java.util.Locale;

public class VoiceNoteActivity extends AppCompatActivity {

    private Button btnGrabar, btnTraducir, btnGuardar;
    private EditText resultadoTexto;
    private RadioGroup grupoIdiomas;
    private boolean grabando = false;

    private SpeechRecognizer speechRecognizer;
    private Intent speechIntent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_voice_note);

        btnGrabar = findViewById(R.id.btnGrabar);
        btnTraducir = findViewById(R.id.btnTraducir);
        btnGuardar = findViewById(R.id.btnGuardar);
        resultadoTexto = findViewById(R.id.resultadoTexto);
        grupoIdiomas = findViewById(R.id.grupoIdiomas);

        // Permiso micrófono
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.RECORD_AUDIO)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.RECORD_AUDIO}, 1);
        }

        // Configuración SpeechRecognizer
        speechRecognizer = SpeechRecognizer.createSpeechRecognizer(this);
        speechIntent = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
        speechIntent.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);
        speechIntent.putExtra(RecognizerIntent.EXTRA_LANGUAGE, Locale.getDefault());

        // Listener
        speechRecognizer.setRecognitionListener(new SimpleSpeechListener() {
            @Override
            public void onResults(Bundle results) {
                ArrayList<String> matches =
                        results.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION);
                if (matches != null) {
                    String anterior = resultadoTexto.getText().toString();
                    resultadoTexto.setText(anterior + "\n" + matches.get(0));
                }

                if (grabando) {
                    speechRecognizer.startListening(speechIntent); // auto-reinicio
                }
            }
        });

        // Botón grabar/detener
        btnGrabar.setOnClickListener(v -> {
            if (!grabando) {
                grabando = true;
                btnGrabar.setText("Detener Grabación");
                speechRecognizer.startListening(speechIntent);
            } else {
                grabando = false;
                btnGrabar.setText("Iniciar Grabación");
                speechRecognizer.stopListening();
            }
        });

        // Traducir
        btnTraducir.setOnClickListener(v -> traducirTexto());

        // Guardar nota
        btnGuardar.setOnClickListener(v -> {
            String texto = resultadoTexto.getText().toString();
            if (!texto.isEmpty()) {
                Utils.guardarNota(this, texto);
                Toast.makeText(this, "Nota guardada", Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }

    private void traducirTexto() {
        String texto = resultadoTexto.getText().toString();

        if (texto.isEmpty()) {
            Toast.makeText(this, "No hay texto para traducir", Toast.LENGTH_SHORT).show();
            return;
        }

        int opcion = grupoIdiomas.getCheckedRadioButtonId();
        String origen, destino;

        if (opcion == R.id.opcionInglesEspanol) {
            origen = "en";
            destino = "es";
        } else if (opcion == R.id.opcionEspanolIngles) {
            origen = "es";
            destino = "en";
        } else {
            Toast.makeText(this, "Seleccione una opción", Toast.LENGTH_SHORT).show();
            return;
        }

        Toast.makeText(this, "Traduciendo...", Toast.LENGTH_SHORT).show();

        Traductor.traducir(origen, destino, texto, new TraductorCallback() {
            @Override
            public void onTraducido(String textoTraducido) {
                runOnUiThread(() -> resultadoTexto.setText(textoTraducido));
            }

            @Override
            public void onError(String error) {
                runOnUiThread(() ->
                        Toast.makeText(VoiceNoteActivity.this, "Error: " + error, Toast.LENGTH_SHORT).show());
            }
        });
    }

}

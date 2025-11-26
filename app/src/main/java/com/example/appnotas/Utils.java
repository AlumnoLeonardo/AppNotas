package com.example.appnotas;

import android.content.Context;

import org.json.JSONArray;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;

public class Utils {

    private static final String FILE_NAME = "notas.json";

    // ✅ Guardar UNA nota nueva (agregar a la lista en JSON)
    public static void guardarNota(Context context, String nota) {
        List<String> notas = leerNotas(context);
        notas.add(nota);
        guardarNotas(context, notas);
    }

    // ✅ Guardar TODAS las notas (sobreescribe archivo en JSON)
    public static void guardarNotas(Context context, List<String> notas) {
        try {
            JSONArray jsonArray = new JSONArray();
            for (String n : notas) {
                jsonArray.put(n);
            }
            FileOutputStream fos = context.openFileOutput(FILE_NAME, Context.MODE_PRIVATE);
            BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(fos));
            writer.write(jsonArray.toString());
            writer.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ✅ Leer todas las notas desde JSON
    public static List<String> leerNotas(Context context) {
        List<String> notas = new ArrayList<>();
        try {
            FileInputStream fis = context.openFileInput(FILE_NAME);
            BufferedReader reader = new BufferedReader(new InputStreamReader(fis));
            StringBuilder builder = new StringBuilder();
            String linea;
            while ((linea = reader.readLine()) != null) {
                builder.append(linea);
            }
            reader.close();

            JSONArray jsonArray = new JSONArray(builder.toString());
            for (int i = 0; i < jsonArray.length(); i++) {
                notas.add(jsonArray.getString(i));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return notas;
    }
}

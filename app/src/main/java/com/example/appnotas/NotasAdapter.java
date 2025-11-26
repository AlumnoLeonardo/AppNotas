package com.example.appnotas;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class NotasAdapter extends RecyclerView.Adapter<NotasAdapter.NotaViewHolder> {

    public interface OnNotaClickListener {
        void onNotaClick(String nota, int position);
    }

    private List<String> notas;
    private OnNotaClickListener listener;

    public NotasAdapter(List<String> notas, OnNotaClickListener listener) {
        this.notas = notas;
        this.listener = listener;
    }

    @NonNull
    @Override
    public NotaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_nota, parent, false);
        return new NotaViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull NotaViewHolder holder, int position) {
        String nota = notas.get(position);
        holder.txtNota.setText(nota);
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onNotaClick(nota, position);
            }
        });
    }

    @Override
    public int getItemCount() {
        return notas.size();
    }

    static class NotaViewHolder extends RecyclerView.ViewHolder {
        TextView txtNota;
        public NotaViewHolder(@NonNull View itemView) {
            super(itemView);
            txtNota = itemView.findViewById(R.id.txtNota);
        }
    }
}

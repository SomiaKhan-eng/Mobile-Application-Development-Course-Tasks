package com.clarity.app.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.clarity.app.R;
import com.clarity.app.models.Exercise;

import java.util.ArrayList;

/** Lab 7: RecyclerView adapter for exercises. */
public class ExerciseAdapter extends RecyclerView.Adapter<ExerciseAdapter.ViewHolder> {

    public interface OnItemClickListener {
        void onItemClick(Exercise exercise);
    }

    private final ArrayList<Exercise> list;
    private final OnItemClickListener listener;

    public ExerciseAdapter(ArrayList<Exercise> list, OnItemClickListener listener) {
        this.list = list;
        this.listener = listener;
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvLevel, tvShort, tvInfo;

        ViewHolder(View v) {
            super(v);
            tvName = v.findViewById(R.id.tvExName);
            tvLevel = v.findViewById(R.id.tvExLevel);
            tvShort = v.findViewById(R.id.tvExShort);
            tvInfo = v.findViewById(R.id.tvExInfo);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_exercise, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Exercise e = list.get(position);
        holder.tvName.setText(e.getTitle());
        holder.tvLevel.setText(e.getDifficulty());
        holder.tvShort.setText(e.getDescription());
        holder.tvInfo.setText(e.getMinutes() + " min  -  " + e.getSubtype());
        holder.itemView.setOnClickListener(v -> listener.onItemClick(e));
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}

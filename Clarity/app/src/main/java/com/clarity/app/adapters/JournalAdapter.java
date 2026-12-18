package com.clarity.app.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.clarity.app.MoodHelper;
import com.clarity.app.R;
import com.clarity.app.models.JournalEntry;

import java.util.ArrayList;

/** Lab 7: RecyclerView adapter for journal entries (CardView items). */
public class JournalAdapter extends RecyclerView.Adapter<JournalAdapter.ViewHolder> {

    public interface OnItemClickListener {
        void onItemClick(JournalEntry entry);
    }

    private final ArrayList<JournalEntry> list;
    private final OnItemClickListener listener;

    public JournalAdapter(ArrayList<JournalEntry> list, OnItemClickListener listener) {
        this.list = list;
        this.listener = listener;
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvMood, tvDate, tvSnippet;

        ViewHolder(View v) {
            super(v);
            tvTitle = v.findViewById(R.id.tvItemTitle);
            tvMood = v.findViewById(R.id.tvItemMood);
            tvDate = v.findViewById(R.id.tvItemDate);
            tvSnippet = v.findViewById(R.id.tvItemSnippet);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_journal, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        JournalEntry e = list.get(position);
        holder.tvTitle.setText(e.getTitle());
        holder.tvMood.setText(MoodHelper.emoji(e.getMood()));
        holder.tvDate.setText(MoodHelper.formatDate(e.getDate()));
        holder.tvSnippet.setText(e.getContent());
        holder.itemView.setOnClickListener(v -> listener.onItemClick(e));
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}

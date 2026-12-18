package com.clarity.app.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.clarity.app.MoodHelper;
import com.clarity.app.R;
import com.clarity.app.models.CheckIn;

import java.util.ArrayList;

/** Lab 7: Adapter for the recent check-ins list. */
public class CheckInAdapter extends RecyclerView.Adapter<CheckInAdapter.ViewHolder> {

    private final ArrayList<CheckIn> list;

    public CheckInAdapter(ArrayList<CheckIn> list) {
        this.list = list;
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvEmoji, tvMood, tvNote, tvTime;

        ViewHolder(View v) {
            super(v);
            tvEmoji = v.findViewById(R.id.tvCheckInEmoji);
            tvMood = v.findViewById(R.id.tvCheckInMood);
            tvNote = v.findViewById(R.id.tvCheckInNote);
            tvTime = v.findViewById(R.id.tvCheckInTime);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_checkin, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        CheckIn c = list.get(position);
        holder.tvEmoji.setText(MoodHelper.emoji(c.getMood()));
        holder.tvMood.setText(c.getMood());
        if (c.getNote() == null || c.getNote().isEmpty()) {
            holder.tvNote.setVisibility(View.GONE);
        } else {
            holder.tvNote.setVisibility(View.VISIBLE);
            holder.tvNote.setText(c.getNote());
        }
        holder.tvTime.setText(MoodHelper.formatDate(c.getTimestamp()));
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}

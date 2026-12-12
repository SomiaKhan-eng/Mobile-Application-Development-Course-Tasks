package com.example.uolinternshiptracker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ApplicationAdapter extends RecyclerView.Adapter<ApplicationAdapter.ViewHolder> {

    // interface so MainActivity can react to taps
    public interface OnItemListener {
        void onItemClick(InternshipApplication app);
        void onItemLongClick(InternshipApplication app);
    }

    private List<InternshipApplication> list;
    private OnItemListener listener;

    public ApplicationAdapter(List<InternshipApplication> list, OnItemListener listener) {
        this.list = list;
        this.listener = listener;
    }

    // static inner ViewHolder
    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvCompany, tvRole, tvDate, tvStatus;

        public ViewHolder(@NonNull View itemView, List<InternshipApplication> list,
                          OnItemListener listener) {
            super(itemView);

            tvCompany = itemView.findViewById(R.id.tvCompany);
            tvRole = itemView.findViewById(R.id.tvRole);
            tvDate = itemView.findViewById(R.id.tvDate);
            tvStatus = itemView.findViewById(R.id.tvStatus);

            // listeners are set ONCE here
            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    int pos = getBindingAdapterPosition();
                    if (pos != RecyclerView.NO_POSITION) {
                        listener.onItemClick(list.get(pos));
                    }
                }
            });

            itemView.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public boolean onLongClick(View v) {
                    int pos = getBindingAdapterPosition();
                    if (pos != RecyclerView.NO_POSITION) {
                        listener.onItemLongClick(list.get(pos));
                    }
                    return true;
                }
            });
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_application, parent, false);
        return new ViewHolder(view, list, listener);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        InternshipApplication app = list.get(position);
        Context context = holder.itemView.getContext();

        holder.tvCompany.setText(app.getCompany());
        holder.tvRole.setText(app.getRole());
        holder.tvDate.setText("Applied " + app.getAppliedOn());
        holder.tvStatus.setText(app.getStatus());

        // coloured status label
        int bgColor = R.color.applied_bg;
        int textColor = R.color.applied_text;

        if ("Interview".equals(app.getStatus())) {
            bgColor = R.color.interview_bg;
            textColor = R.color.interview_text;
        } else if ("Offer".equals(app.getStatus())) {
            bgColor = R.color.offer_bg;
            textColor = R.color.offer_text;
        } else if ("Rejected".equals(app.getStatus())) {
            bgColor = R.color.rejected_bg;
            textColor = R.color.rejected_text;
        }

        holder.tvStatus.getBackground().mutate()
                .setTint(ContextCompat.getColor(context, bgColor));
        holder.tvStatus.setTextColor(ContextCompat.getColor(context, textColor));
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}
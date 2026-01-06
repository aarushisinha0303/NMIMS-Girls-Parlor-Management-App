package com.nmp.app;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AppointmentHistoryAdapter extends RecyclerView.Adapter<AppointmentHistoryAdapter.ViewHolder> {

    private List<AppointmentHistoryItem> appointmentList;

    public AppointmentHistoryAdapter(List<AppointmentHistoryItem> appointmentList) {
        this.appointmentList = appointmentList;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public TextView tvServiceName, tvDate, tvTime;

        public ViewHolder(View itemView) {
            super(itemView);
            tvServiceName = itemView.findViewById(R.id.tvServiceName);
            tvDate = itemView.findViewById(R.id.tvDate);
            tvTime = itemView.findViewById(R.id.tvTime);
        }
    }

    @NonNull
    @Override
    public AppointmentHistoryAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_appointment_history, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AppointmentHistoryAdapter.ViewHolder holder, int position) {
        AppointmentHistoryItem item = appointmentList.get(position);
        holder.tvServiceName.setText(item.getServiceName());
        holder.tvDate.setText(item.getDate());
        holder.tvTime.setText(item.getTime());
    }

    @Override
    public int getItemCount() {
        return appointmentList.size();
    }
}

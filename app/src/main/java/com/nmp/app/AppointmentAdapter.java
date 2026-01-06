package com.nmp.app;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AppointmentAdapter extends RecyclerView.Adapter<AppointmentAdapter.ViewHolder> {

    private List<Appointment> appointmentList;

    public AppointmentAdapter(List<Appointment> appointmentList) {
        this.appointmentList = appointmentList;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public TextView tvUserName, tvDate, tvTime, tvServices, tvTotalPrice;

        public ViewHolder(View itemView) {
            super(itemView);
            tvUserName = itemView.findViewById(R.id.tvUserName);
            tvDate = itemView.findViewById(R.id.tvDate);
            tvTime = itemView.findViewById(R.id.tvTime);
            tvServices = itemView.findViewById(R.id.tvServices);
            tvTotalPrice = itemView.findViewById(R.id.tvTotalPrice);
        }
    }

    @NonNull
    @Override
    public AppointmentAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_appointment, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AppointmentAdapter.ViewHolder holder, int position) {
        Appointment appointment = appointmentList.get(position);
        holder.tvUserName.setText(appointment.getUserName());
        holder.tvDate.setText(appointment.getDate());
        holder.tvTime.setText(appointment.getTime());
        holder.tvServices.setText(String.join(", ", appointment.getServices()));
        holder.tvTotalPrice.setText("Total: ₹" + appointment.getTotalPrice());
    }

    @Override
    public int getItemCount() {
        return appointmentList.size();
    }
}

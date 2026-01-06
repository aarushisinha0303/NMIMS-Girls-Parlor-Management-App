package com.nmp.app;

import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.database.*;
import java.util.ArrayList;
import java.util.List;

public class StylistAppointmentsActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private AppointmentAdapter appointmentAdapter;
    private List<Appointment> appointmentList;

    private DatabaseReference appointmentsRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_stylist_appointments);

        recyclerView = findViewById(R.id.recyclerAppointments);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        appointmentList = new ArrayList<>();
        appointmentAdapter = new AppointmentAdapter(appointmentList);
        recyclerView.setAdapter(appointmentAdapter);

        // Assuming you store all appointments under the "appointments" node in Firebase
        appointmentsRef = FirebaseDatabase.getInstance().getReference("appointments");

        // Fetch all appointments for the stylist
        fetchAppointments();
    }

    private void fetchAppointments() {
        appointmentsRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                appointmentList.clear();

                for (DataSnapshot appointmentSnap : snapshot.getChildren()) {
                    String userName = appointmentSnap.child("userName").getValue(String.class);
                    String date = appointmentSnap.child("date").getValue(String.class);
                    String time = appointmentSnap.child("time").getValue(String.class);
                    List<String> services = (List<String>) appointmentSnap.child("services").getValue();
                    Double totalPrice = appointmentSnap.child("totalPrice").getValue(Double.class);

                    if (userName != null && services != null && totalPrice != null) {
                        appointmentList.add(new Appointment(userName, date, time, services, totalPrice));
                    }
                }

                appointmentAdapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Log.e("StylistAppointments", "Error fetching appointments: " + error.getMessage());
            }
        });
    }
}

package com.nmp.app;

import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.*;

import java.util.ArrayList;
import java.util.List;

public class AppointmentsHistoryActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private AppointmentHistoryAdapter adapter;
    private List<AppointmentHistoryItem> appointmentList;

    private DatabaseReference appointmentsRef;
    private FirebaseUser currentUser;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history_appointments);

        recyclerView = findViewById(R.id.recyclerAppointmentHistory);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        appointmentList = new ArrayList<>();
        adapter = new AppointmentHistoryAdapter(appointmentList);
        recyclerView.setAdapter(adapter);

        currentUser = FirebaseAuth.getInstance().getCurrentUser();

        if (currentUser != null) {
            String userId = currentUser.getUid();
            appointmentsRef = FirebaseDatabase.getInstance().getReference("appointments").child(userId);

            appointmentsRef.addListenerForSingleValueEvent(new ValueEventListener() {
                @Override
                public void onDataChange(@NonNull DataSnapshot snapshot) {
                    appointmentList.clear();

                    for (DataSnapshot appointmentSnap : snapshot.getChildren()) {
                        String date = appointmentSnap.child("date").getValue(String.class);
                        String time = appointmentSnap.child("time").getValue(String.class);
                        List<String> services = (List<String>) appointmentSnap.child("services").getValue();

                        if (services != null) {
                            for (String service : services) {
                                appointmentList.add(new AppointmentHistoryItem(service, date, time));
                            }
                        }
                    }

                    adapter.notifyDataSetChanged();
                }

                @Override
                public void onCancelled(@NonNull DatabaseError error) {
                    Log.e("AppointmentsHistory", "Error fetching history: " + error.getMessage());
                }
            });
        }
    }
}

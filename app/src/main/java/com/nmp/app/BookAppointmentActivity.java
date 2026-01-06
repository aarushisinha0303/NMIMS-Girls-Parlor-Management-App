package com.nmp.app;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import java.util.ArrayList;

public class BookAppointmentActivity extends AppCompatActivity {

    private EditText editTextName, editTextPhone, editTextDate, editTextTime;
    private Button btnConfirmAppointment;
    private DatabaseReference appointmentsRef;
    private FirebaseAuth mAuth;

    private ArrayList<String> selectedServices;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_appointment);

        // Initialize Views
        editTextName = findViewById(R.id.editTextName);
        editTextPhone = findViewById(R.id.editTextPhone);
        editTextDate = findViewById(R.id.editTextDate);
        editTextTime = findViewById(R.id.editTextTime);
        btnConfirmAppointment = findViewById(R.id.btnConfirmAppointment);

        // Firebase setup
        mAuth = FirebaseAuth.getInstance();
        FirebaseUser currentUser = mAuth.getCurrentUser();
        appointmentsRef = FirebaseDatabase.getInstance().getReference("appointments");

        // Receive selected services from CartActivity
        selectedServices = getIntent().getStringArrayListExtra("selectedServices");
        if (selectedServices == null) {
            selectedServices = new ArrayList<>();
        }

        btnConfirmAppointment.setOnClickListener(v -> {
            String name = editTextName.getText().toString().trim();
            String phone = editTextPhone.getText().toString().trim();
            String date = editTextDate.getText().toString().trim();
            String time = editTextTime.getText().toString().trim();

            if (name.isEmpty() || phone.isEmpty() || date.isEmpty() || time.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            } else if (currentUser == null) {
                Toast.makeText(this, "User not logged in", Toast.LENGTH_SHORT).show();
            } else {
                String userId = currentUser.getUid();

                // Create Appointment object
                Appointment appointment = new Appointment(name, phone, date, time, selectedServices);

                // Save the appointment under this user's node
                String appointmentId = appointmentsRef.child(userId).push().getKey();
                if (appointmentId != null) {
                    appointmentsRef.child(userId).child(appointmentId).setValue(appointment)
                            .addOnCompleteListener(task -> {
                                if (task.isSuccessful()) {
                                    Toast.makeText(this, "Appointment Booked!\nThank you " + name, Toast.LENGTH_LONG).show();
                                    finish(); // Go back
                                } else {
                                    Toast.makeText(this, "Failed to book appointment. Try again.", Toast.LENGTH_SHORT).show();
                                }
                            });
                }
            }
        });
    }

    // Updated Appointment model class
    public static class Appointment {
        public String name;
        public String phone;
        public String date;
        public String time;
        public ArrayList<String> services;

        public Appointment() {} // Needed for Firebase

        public Appointment(String name, String phone, String date, String time, ArrayList<String> services) {
            this.name = name;
            this.phone = phone;
            this.date = date;
            this.time = time;
            this.services = services;
        }
    }
}

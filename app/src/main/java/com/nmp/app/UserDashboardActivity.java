package com.nmp.app;  // ✅ Update to match your actual package name

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class UserDashboardActivity extends AppCompatActivity {

    private Button faceBtn, polishBtn, massageBtn, hairDryerBtn, hairCutBtn, waxingBtn;
    private ImageButton homeBtn, appointmentBtn, offersBtn, profileBtn;
    private ImageButton cartBtn, notificationBtn, searchBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_dashboard);  // ✅ Make sure this XML file exists

        // Service Buttons
        faceBtn = findViewById(R.id.faceBtn);
        polishBtn = findViewById(R.id.polishBtn);
        massageBtn = findViewById(R.id.massageBtn);
        hairDryerBtn = findViewById(R.id.hairDryerBtn);
        hairCutBtn = findViewById(R.id.hairCutBtn);
        waxingBtn = findViewById(R.id.waxingBtn);

        // Bottom Navigation Buttons
        homeBtn = findViewById(R.id.homeBtn);
        appointmentBtn = findViewById(R.id.appointmentBtn);
        offersBtn = findViewById(R.id.offersBtn);
        profileBtn = findViewById(R.id.profileBtn);

        // Top Navigation Buttons
        cartBtn = findViewById(R.id.cartBtn);
        notificationBtn = findViewById(R.id.notificationBtn);
        searchBtn = findViewById(R.id.searchBtn);

        // Service button navigation
        faceBtn.setOnClickListener(v -> startActivity(new Intent(this, FaceServicesActivity.class)));
        polishBtn.setOnClickListener(v -> startActivity(new Intent(this, PolishServicesActivity.class)));
        massageBtn.setOnClickListener(v -> startActivity(new Intent(this, MassageServicesActivity.class)));
        hairDryerBtn.setOnClickListener(v -> startActivity(new Intent(this, HairDryerServicesActivity.class)));
        hairCutBtn.setOnClickListener(v -> startActivity(new Intent(this, HairCutServicesActivity.class)));
        waxingBtn.setOnClickListener(v -> startActivity(new Intent(this, WaxingServicesActivity.class)));

        // Bottom nav navigation
        appointmentBtn.setOnClickListener(v -> startActivity(new Intent(this, AppointmentsHistoryActivity.class)));
        offersBtn.setOnClickListener(v -> startActivity(new Intent(this, OffersActivity.class)));
        profileBtn.setOnClickListener(v -> startActivity(new Intent(this, ProfileActivity.class)));

        // Top nav navigation
        cartBtn.setOnClickListener(v -> startActivity(new Intent(this, CartActivity.class)));
        notificationBtn.setOnClickListener(v -> startActivity(new Intent(this, NotificationActivity.class)));
        searchBtn.setOnClickListener(v -> Toast.makeText(this, "Search feature coming soon!", Toast.LENGTH_SHORT).show());
    }
}

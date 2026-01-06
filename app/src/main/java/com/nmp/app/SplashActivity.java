package com.nmp.app;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    Button btnUser, btnStylist;
    TextView txtLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        // Binding views
        btnUser = findViewById(R.id.btnCustomer);
        btnStylist = findViewById(R.id.btnStylist);
        txtLogin = findViewById(R.id.txtLogin);

        // Signup as User
        btnUser.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(SplashActivity.this, SignupActivity.class);
                intent.putExtra("userRole", "User");
                startActivity(intent);
            }
        });

        // Signup as Stylist
        btnStylist.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(SplashActivity.this, SignupActivity.class);
                intent.putExtra("userRole", "Stylist");
                startActivity(intent);
            }
        });

        // Already have account → Login
        txtLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(SplashActivity.this, LoginActivity.class);
                startActivity(intent);
            }
        });
    }
}

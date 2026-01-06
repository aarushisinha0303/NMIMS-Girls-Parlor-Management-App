package com.nmp.app;

import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class PolishServicesActivity extends AppCompatActivity {

    private ImageButton btnAddManicure, btnAddPedicure;

    private DatabaseReference cartRef;
    private String userId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_polish_services);

        // Bind buttons
        btnAddManicure = findViewById(R.id.btnAddManicure);
        btnAddPedicure = findViewById(R.id.btnAddPedicure);

        // Firebase setup
        userId = FirebaseAuth.getInstance().getCurrentUser().getUid();
        cartRef = FirebaseDatabase.getInstance().getReference("cart").child(userId);

        // Click listeners
        btnAddManicure.setOnClickListener(v -> addToCart("Manicure"));
        btnAddPedicure.setOnClickListener(v -> addToCart("Pedicure"));
    }

    private void addToCart(String serviceName) {
        int price = getServicePrice(serviceName);
        String itemId = cartRef.push().getKey();

        if (itemId != null) {
            ServiceItem item = new ServiceItem(serviceName, price);
            cartRef.child(itemId).setValue(item)
                    .addOnSuccessListener(unused ->
                            Toast.makeText(PolishServicesActivity.this, serviceName + " added to cart", Toast.LENGTH_SHORT).show())
                    .addOnFailureListener(e ->
                            Toast.makeText(PolishServicesActivity.this, "Failed to add to cart", Toast.LENGTH_SHORT).show());
        }
    }

    private int getServicePrice(String serviceName) {
        switch (serviceName) {
            case "Manicure": return 250;
            case "Pedicure": return 300;
            default: return 0;
        }
    }
}

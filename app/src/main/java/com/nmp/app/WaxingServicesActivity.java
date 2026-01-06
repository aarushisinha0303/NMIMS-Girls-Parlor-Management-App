package com.nmp.app;

import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class WaxingServicesActivity extends AppCompatActivity {

    ImageButton btnAddUnderArms, btnAddFullLeg, btnAddFullHand, btnAddFaceWax;

    private DatabaseReference cartRef;
    private String userId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_waxing_services);

        // Initialize buttons
        btnAddUnderArms = findViewById(R.id.btnAddUnderArms);
        btnAddFullLeg = findViewById(R.id.btnAddFullLeg);
        btnAddFullHand = findViewById(R.id.btnAddFullHand);
        btnAddFaceWax = findViewById(R.id.btnAddFaceWax);

        // Firebase setup
        userId = FirebaseAuth.getInstance().getCurrentUser().getUid();
        cartRef = FirebaseDatabase.getInstance().getReference("cart").child(userId);

        // Set click listeners for adding items to cart
        btnAddUnderArms.setOnClickListener(v -> addToCart("Under Arms Wax"));
        btnAddFullLeg.setOnClickListener(v -> addToCart("Full Leg Wax"));
        btnAddFullHand.setOnClickListener(v -> addToCart("Full Hand Wax"));
        btnAddFaceWax.setOnClickListener(v -> addToCart("Face Wax"));
    }

    private void addToCart(String serviceName) {
        int price = getServicePrice(serviceName);
        String itemId = cartRef.push().getKey(); // unique key for the item

        if (itemId != null) {
            ServiceItem item = new ServiceItem(serviceName, price);
            cartRef.child(itemId).setValue(item)
                    .addOnSuccessListener(unused ->
                            Toast.makeText(WaxingServicesActivity.this, serviceName + " added to cart", Toast.LENGTH_SHORT).show())
                    .addOnFailureListener(e ->
                            Toast.makeText(WaxingServicesActivity.this, "Failed to add to cart", Toast.LENGTH_SHORT).show());
        }
    }

    private int getServicePrice(String serviceName) {
        switch (serviceName) {
            case "Under Arms Wax": return 150;
            case "Full Leg Wax": return 400;
            case "Full Hand Wax": return 350;
            case "Face Wax": return 250;
            default: return 0;
        }
    }
}

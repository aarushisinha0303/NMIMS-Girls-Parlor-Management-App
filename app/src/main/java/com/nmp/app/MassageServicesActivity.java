package com.nmp.app;

import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class MassageServicesActivity extends AppCompatActivity {

    ImageButton btnAddHeadMassage, btnAddBackMassage, btnAddFullMassage;

    private DatabaseReference cartRef;
    private String userId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_massage_services);

        // Bind views
        btnAddHeadMassage = findViewById(R.id.btnAddHeadMassage);
        btnAddBackMassage = findViewById(R.id.btnAddBackMassage);
        btnAddFullMassage = findViewById(R.id.btnAddFullMassage);

        // Firebase setup
        userId = FirebaseAuth.getInstance().getCurrentUser().getUid();
        cartRef = FirebaseDatabase.getInstance().getReference("cart").child(userId);

        // Click listeners
        btnAddHeadMassage.setOnClickListener(view -> addToCart("Head Oil Massage"));
        btnAddBackMassage.setOnClickListener(view -> addToCart("Back Oil Massage"));
        btnAddFullMassage.setOnClickListener(view -> addToCart("Full Package Massage"));
    }

    private void addToCart(String serviceName) {
        int price = getServicePrice(serviceName);
        String itemId = cartRef.push().getKey();

        if (itemId != null) {
            ServiceItem item = new ServiceItem(serviceName, price);
            cartRef.child(itemId).setValue(item)
                    .addOnSuccessListener(unused ->
                            Toast.makeText(MassageServicesActivity.this, serviceName + " added to cart", Toast.LENGTH_SHORT).show())
                    .addOnFailureListener(e ->
                            Toast.makeText(MassageServicesActivity.this, "Failed to add to cart", Toast.LENGTH_SHORT).show());
        }
    }

    private int getServicePrice(String serviceName) {
        switch (serviceName) {
            case "Head Oil Massage": return 200;
            case "Back Oil Massage": return 300;
            case "Full Package Massage": return 700;
            default: return 0;
        }
    }
}

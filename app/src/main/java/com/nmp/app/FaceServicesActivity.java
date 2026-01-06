package com.nmp.app;

import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class FaceServicesActivity extends AppCompatActivity {

    ImageButton add1, add2, add3, add4, add5, add6;

    private DatabaseReference cartRef;
    private String userId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_face_services);

        add1 = findViewById(R.id.add1);
        add2 = findViewById(R.id.add2);
        add3 = findViewById(R.id.add3);
        add4 = findViewById(R.id.add4);
        add5 = findViewById(R.id.add5);
        add6 = findViewById(R.id.add6);

        userId = FirebaseAuth.getInstance().getCurrentUser().getUid();
        cartRef = FirebaseDatabase.getInstance().getReference("cart").child(userId);

        add1.setOnClickListener(view -> addToCart("Eyebrow"));
        add2.setOnClickListener(view -> addToCart("Upper Lip (Thread)"));
        add3.setOnClickListener(view -> addToCart("Upper Lip (Waxing)"));
        add4.setOnClickListener(view -> addToCart("Forehead"));
        add5.setOnClickListener(view -> addToCart("Cleanup Aroma"));
        add6.setOnClickListener(view -> addToCart("Facial Aroma"));
    }

    private void addToCart(String serviceName) {
        int price = getServicePrice(serviceName);
        String itemId = cartRef.push().getKey(); // unique key

        if (itemId != null) {
            ServiceItem item = new ServiceItem(serviceName, price);
            cartRef.child(itemId).setValue(item)
                    .addOnSuccessListener(unused ->
                            Toast.makeText(FaceServicesActivity.this, serviceName + " added to cart", Toast.LENGTH_SHORT).show())
                    .addOnFailureListener(e ->
                            Toast.makeText(FaceServicesActivity.this, "Failed to add to cart", Toast.LENGTH_SHORT).show());
        }
    }

    private int getServicePrice(String serviceName) {
        switch (serviceName) {
            case "Eyebrow": return 30;
            case "Upper Lip (Thread)": return 20;
            case "Upper Lip (Waxing)": return 25;
            case "Forehead": return 40;
            case "Cleanup Aroma": return 250;
            case "Facial Aroma": return 500;
            default: return 0;
        }
    }
}

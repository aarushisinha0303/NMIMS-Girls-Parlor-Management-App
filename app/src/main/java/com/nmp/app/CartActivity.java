package com.nmp.app;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class CartActivity extends AppCompatActivity {

    private LinearLayout cartItemList;
    private TextView totalServicesCount, totalPrice;
    private Button btnBookAppointment;
    private LayoutInflater inflater;

    private DatabaseReference cartRef;
    private String userId;
    private Map<String, ServiceItem> cartMap = new HashMap<>(); // key: Firebase ID

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        cartItemList = findViewById(R.id.cartItemList);
        totalServicesCount = findViewById(R.id.totalServicesCount);
        totalPrice = findViewById(R.id.totalPrice);
        btnBookAppointment = findViewById(R.id.btnBookAppointment);
        inflater = LayoutInflater.from(this);

        userId = FirebaseAuth.getInstance().getCurrentUser().getUid();
        cartRef = FirebaseDatabase.getInstance().getReference("cart").child(userId);

        loadCartFromFirebase();

        btnBookAppointment.setOnClickListener(v -> {
            ArrayList<String> selectedServiceDetails = new ArrayList<>();
            for (ServiceItem item : cartMap.values()) {
                String detail = item.getName() + " - ₹" + item.getPrice();
                selectedServiceDetails.add(detail);
            }
            Intent intent = new Intent(CartActivity.this, BookAppointmentActivity.class);
            intent.putStringArrayListExtra("selectedServices", selectedServiceDetails);
            startActivity(intent);
        });
    }

    private void loadCartFromFirebase() {
        cartRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                cartMap.clear();
                for (DataSnapshot itemSnap : snapshot.getChildren()) {
                    ServiceItem item = itemSnap.getValue(ServiceItem.class);
                    if (item != null) {
                        cartMap.put(itemSnap.getKey(), item);
                    }
                }
                updateUI();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                // Handle error (e.g. Toast)
            }
        });
    }

    private void updateUI() {
        cartItemList.removeAllViews();
        int total = 0;

        for (Map.Entry<String, ServiceItem> entry : cartMap.entrySet()) {
            String itemId = entry.getKey();
            ServiceItem item = entry.getValue();

            View itemView = inflater.inflate(R.layout.cart_item_template, null);
            TextView name = itemView.findViewById(R.id.service_name);
            TextView price = itemView.findViewById(R.id.service_price);
            ImageButton removeBtn = itemView.findViewById(R.id.btnRemoveService);

            name.setText(item.getName());
            price.setText("₹" + item.getPrice());

            removeBtn.setOnClickListener(v -> {
                cartRef.child(itemId).removeValue(); // Remove from Firebase
            });

            cartItemList.addView(itemView);
            total += item.getPrice();
        }

        totalServicesCount.setText("Total Services: " + cartMap.size());
        totalPrice.setText("₹" + total);
    }
}

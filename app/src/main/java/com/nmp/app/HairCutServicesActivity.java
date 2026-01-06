package com.nmp.app;

import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class HairCutServicesActivity extends AppCompatActivity {

    ImageButton btnAddTrimming, btnAddLayerCut, btnAddFeatherLayer, btnAddDeepU;

    private DatabaseReference cartRef;
    private String userId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hair_cut_services);

        btnAddTrimming = findViewById(R.id.btnAddTrimming);
        btnAddLayerCut = findViewById(R.id.btnAddLayerCut);
        btnAddFeatherLayer = findViewById(R.id.btnAddFeatherLayer);
        btnAddDeepU = findViewById(R.id.btnAddDeepU);

        userId = FirebaseAuth.getInstance().getCurrentUser().getUid();
        cartRef = FirebaseDatabase.getInstance().getReference("cart").child(userId);

        btnAddTrimming.setOnClickListener(v -> addToCart("Trimming"));
        btnAddLayerCut.setOnClickListener(v -> addToCart("Layer Cut"));
        btnAddFeatherLayer.setOnClickListener(v -> addToCart("Feather Layer Cut"));
        btnAddDeepU.setOnClickListener(v -> addToCart("Deep U Cut"));
    }

    private void addToCart(String serviceName) {
        int price = getServicePrice(serviceName);
        String itemId = cartRef.push().getKey();

        if (itemId != null) {
            ServiceItem item = new ServiceItem(serviceName, price);
            cartRef.child(itemId).setValue(item)
                    .addOnSuccessListener(unused ->
                            Toast.makeText(HairCutServicesActivity.this, serviceName + " added to cart", Toast.LENGTH_SHORT).show())
                    .addOnFailureListener(e ->
                            Toast.makeText(HairCutServicesActivity.this, "Failed to add to cart", Toast.LENGTH_SHORT).show());
        }
    }

    private int getServicePrice(String serviceName) {
        switch (serviceName) {
            case "Trimming": return 100;
            case "Layer Cut": return 250;
            case "Feather Layer Cut": return 300;
            case "Deep U Cut": return 200;
            default: return 0;
        }
    }
}

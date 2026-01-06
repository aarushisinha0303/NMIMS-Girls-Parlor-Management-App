package com.nmp.app;

import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class HairDryerServicesActivity extends AppCompatActivity {

    ImageButton btnAddSpaLong, btnAddSpaShort, btnAddWash, btnAddBlowDry,
            btnAddStraightLong, btnAddStraightShort,
            btnAddCurlLong, btnAddCurlShort, btnAddHairColour;

    private DatabaseReference cartRef;
    private String userId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hair_dryer_services);

        btnAddSpaLong = findViewById(R.id.btnAddHairSpaLong);
        btnAddSpaShort = findViewById(R.id.btnAddHairSpaShort);
        btnAddWash = findViewById(R.id.btnAddHairWash);
        btnAddBlowDry = findViewById(R.id.btnAddBlowDry);
        btnAddStraightLong = findViewById(R.id.btnAddStraightLong);
        btnAddStraightShort = findViewById(R.id.btnAddStraightShort);
        btnAddCurlLong = findViewById(R.id.btnAddCurlLong);
        btnAddCurlShort = findViewById(R.id.btnAddCurlShort);
        btnAddHairColour = findViewById(R.id.btnAddHairColour);

        userId = FirebaseAuth.getInstance().getCurrentUser().getUid();
        cartRef = FirebaseDatabase.getInstance().getReference("cart").child(userId);

        btnAddSpaLong.setOnClickListener(v -> addToCart("Hair Spa (Long Hair)"));
        btnAddSpaShort.setOnClickListener(v -> addToCart("Hair Spa (Short Hair)"));
        btnAddWash.setOnClickListener(v -> addToCart("Hair Wash"));
        btnAddBlowDry.setOnClickListener(v -> addToCart("Blow Dry"));
        btnAddStraightLong.setOnClickListener(v -> addToCart("Straightening (Long Hair)"));
        btnAddStraightShort.setOnClickListener(v -> addToCart("Straightening (Short Hair)"));
        btnAddCurlLong.setOnClickListener(v -> addToCart("Hair Curl (Long Hair)"));
        btnAddCurlShort.setOnClickListener(v -> addToCart("Hair Curl (Short Hair)"));
        btnAddHairColour.setOnClickListener(v -> addToCart("Hair Colour"));
    }

    private void addToCart(String serviceName) {
        int price = getServicePrice(serviceName);
        String itemId = cartRef.push().getKey();

        if (itemId != null) {
            ServiceItem item = new ServiceItem(serviceName, price);
            cartRef.child(itemId).setValue(item)
                    .addOnSuccessListener(unused ->
                            Toast.makeText(HairDryerServicesActivity.this, serviceName + " added to cart", Toast.LENGTH_SHORT).show())
                    .addOnFailureListener(e ->
                            Toast.makeText(HairDryerServicesActivity.this, "Failed to add to cart", Toast.LENGTH_SHORT).show());
        }
    }

    private int getServicePrice(String serviceName) {
        switch (serviceName) {
            case "Hair Spa (Long Hair)": return 400;
            case "Hair Spa (Short Hair)": return 300;
            case "Hair Wash": return 100;
            case "Blow Dry": return 150;
            case "Straightening (Long Hair)": return 600;
            case "Straightening (Short Hair)": return 500;
            case "Hair Curl (Long Hair)": return 600;
            case "Hair Curl (Short Hair)": return 500;
            case "Hair Colour": return 800;
            default: return 0;
        }
    }
}

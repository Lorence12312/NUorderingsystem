package com.legaspi.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.card.MaterialCardView;

public class DashboardActivity extends AppCompatActivity {

    public static final String EXTRA_USERNAME = "extra_username";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        TextView tvWelcomeUser = findViewById(R.id.tvWelcomeUser);
        MaterialCardView cardMenu = findViewById(R.id.cardMenu);
        MaterialCardView cardOrders = findViewById(R.id.cardOrders);
        MaterialCardView cardCart = findViewById(R.id.cardCart);
        MaterialCardView cardProfile = findViewById(R.id.cardProfile);
        Button btnLogout = findViewById(R.id.btnLogout);

        String username = getIntent().getStringExtra(EXTRA_USERNAME);
        if (username == null || username.trim().isEmpty()) {
            username = "User";
        }

        tvWelcomeUser.setText(getString(R.string.welcome_greeting, username));

        cardMenu.setOnClickListener(v ->
            Toast.makeText(this, "Opening Browse Menu...", Toast.LENGTH_SHORT).show()
        );

        cardOrders.setOnClickListener(v ->
            Toast.makeText(this, "Opening My Orders...", Toast.LENGTH_SHORT).show()
        );

        cardCart.setOnClickListener(v ->
            Toast.makeText(this, "Opening Shopping Cart...", Toast.LENGTH_SHORT).show()
        );

        cardProfile.setOnClickListener(v ->
            Toast.makeText(this, "Opening Profile...", Toast.LENGTH_SHORT).show()
        );

        btnLogout.setOnClickListener(v -> {
            Toast.makeText(this, "Logged out successfully", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(DashboardActivity.this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
    }
}

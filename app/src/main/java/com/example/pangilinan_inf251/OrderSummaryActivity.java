package com.example.pangilinan_inf251;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class OrderSummaryActivity extends AppCompatActivity {

    TextView txtOrder, txtPrice, txtCustomer;
    Button btnShare;

    String order, username;
    int total;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_summary);

        txtOrder = findViewById(R.id.txtOrder);
        txtPrice = findViewById(R.id.txtPrice);
        txtCustomer = findViewById(R.id.txtCustomer);
        btnShare = findViewById(R.id.btnShare);

        username = getIntent().getStringExtra("username");
        order = getIntent().getStringExtra("order");
        total = getIntent().getIntExtra("total", 0);

        txtOrder.setText(order);
        txtPrice.setText(String.format("Price: ₱%.2f", (double) total));
        txtCustomer.setText("Customer: " + username);

        btnShare.setOnClickListener(v -> {

            Intent share = new Intent(Intent.ACTION_SEND);
            share.setType("text/plain");

            share.putExtra(Intent.EXTRA_TEXT,
                    "NU ORDERING SYSTEM\n\n"
                            + "Order:\n" + order
                            + "\nPrice: ₱" + total
                            + "\nCustomer: " + username);

            startActivity(Intent.createChooser(
                    share, "Share Order"));
        });
    }
}
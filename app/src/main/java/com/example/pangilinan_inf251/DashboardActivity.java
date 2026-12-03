
package com.example.pangilinan_inf251;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.pangilinan_inf251.R;

public class DashboardActivity extends AppCompatActivity {

    TextView txtWelcome;
    CheckBox cbBoard, cbMat, cbPremiumMat, cbLuxuryMat;
    Button btnViewOrder;

    String username;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        txtWelcome = findViewById(R.id.txtWelcome);

        cbBoard = findViewById(R.id.cbBoard);
        cbMat = findViewById(R.id.cbMat);
        cbPremiumMat = findViewById(R.id.cbPremiumMat);
        cbLuxuryMat = findViewById(R.id.cbLuxuryMat);

        btnViewOrder = findViewById(R.id.btnViewOrder);

        username = getIntent().getStringExtra("username");

        if (username == null || username.isEmpty()) {
            username = "Guest";
        }

        txtWelcome.setText("Welcome, " + username + "!");

        btnViewOrder.setOnClickListener(v -> {

            StringBuilder order = new StringBuilder();
            int total = 0;

            if (cbBoard.isChecked()) {
                order.append("Chess Board - ₱500\n");
                total += 500;
            }

            if (cbMat.isChecked()) {
                order.append("Chess Mat - ₱250\n");
                total += 250;
            }

            if (cbPremiumMat.isChecked()) {
                order.append("Premium Chess Mat - ₱1,500\n");
                total += 1500;
            }

            if (cbLuxuryMat.isChecked()) {
                order.append("Luxury Chess Mat - ₱3,000\n");
                total += 3000;
            }

            if (total == 0) {
                Toast.makeText(this,
                        "Please select a product!",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(
                    DashboardActivity.this,
                    OrderSummaryActivity.class);

            intent.putExtra("username", username);
            intent.putExtra("order", order.toString());
            intent.putExtra("total", total);

            startActivity(intent);
        });
    }
}

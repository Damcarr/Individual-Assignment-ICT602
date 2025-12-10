package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {

    DrawerLayout drawer;
    EditText edtFund, edtRate, edtMonths;
    TextView txtMonthly, txtTotal;
    Button btnCalc, btnClear;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // Drawer setup
        drawer = findViewById(R.id.drawer_layout);
        NavigationView navigationView = findViewById(R.id.nav_view);
        navigationView.setNavigationItemSelectedListener(this);

        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawer, toolbar,
                R.string.navigation_drawer_open, R.string.navigation_drawer_close
        );
        drawer.addDrawerListener(toggle);
        toggle.syncState();

        // Inputs
        edtFund = findViewById(R.id.edtFund);
        edtRate = findViewById(R.id.edtRate);
        edtMonths = findViewById(R.id.edtMonths);

        // Output
        txtMonthly = findViewById(R.id.txtMonthly);
        txtTotal = findViewById(R.id.txtTotal);

        // Buttons
        btnCalc = findViewById(R.id.btnCalculate);
        btnClear = findViewById(R.id.btnClear);

        // Calculate btn
        btnCalc.setOnClickListener(v -> calculateDividend());

        // Clear btn
        btnClear.setOnClickListener(v -> clearFields());

        navigationView.setCheckedItem(R.id.nav_home);
    }

    private void calculateDividend() {

        // Validation
        if (edtFund.getText().toString().isEmpty() ||
                edtRate.getText().toString().isEmpty() ||
                edtMonths.getText().toString().isEmpty()) {

            Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double fund = Double.parseDouble(edtFund.getText().toString());
            double rate = Double.parseDouble(edtRate.getText().toString());
            int months = Integer.parseInt(edtMonths.getText().toString());

            if (months < 1 || months > 12) {
                Toast.makeText(this, "Months must be between 1 and 12", Toast.LENGTH_SHORT).show();
                return;
            }

            double monthlyDividend = (rate / 100) / 12 * fund;
            double totalDividend = monthlyDividend * months;

            txtMonthly.setText(String.format("Monthly Dividend: RM %.2f", monthlyDividend));
            txtTotal.setText(String.format("Total Dividend: RM %.2f", totalDividend));
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
        }

    }

    private void clearFields() {
        edtFund.setText("");
        edtRate.setText("");
        edtMonths.setText("");
        txtMonthly.setText("");
        txtTotal.setText("");
    }

    @Override
    public void onBackPressed() {
        if (drawer.isDrawerOpen(GravityCompat.START)) {
            drawer.closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }

    // Navigation drawer item clicks
    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {

        int itemId = item.getItemId();

        if (itemId == R.id.nav_home) {
            // Handle home navigation
        } else if (itemId == R.id.nav_about) {
            startActivity(new Intent(this, AboutActivity.class));
        }

        drawer.closeDrawer(GravityCompat.START);
        return true;
    }
}


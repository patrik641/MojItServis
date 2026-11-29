package com.patrik.mojitservis;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.card.MaterialCardView;

public class MainActivity extends AppCompatActivity {

    public static final String EXTRA_DEVICE_TYPE = "com.patrik.mojitservis.DEVICE_TYPE";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(R.string.app_name);
        }

        MaterialCardView cardComputer = findViewById(R.id.cardComputer);
        MaterialCardView cardPhone = findViewById(R.id.cardPhone);
        MaterialCardView cardPrinter = findViewById(R.id.cardPrinter);

        cardComputer.setOnClickListener(v -> openReservation(getString(R.string.device_computer)));
        cardPhone.setOnClickListener(v -> openReservation(getString(R.string.device_phone)));
        cardPrinter.setOnClickListener(v -> openReservation(getString(R.string.device_printer)));

        findViewById(R.id.imgComputer).setOnClickListener(v -> openReservation(getString(R.string.device_computer)));
        findViewById(R.id.imgPhone).setOnClickListener(v -> openReservation(getString(R.string.device_phone)));
        findViewById(R.id.imgPrinter).setOnClickListener(v -> openReservation(getString(R.string.device_printer)));
    }

    private void openReservation(String deviceType) {
        Intent intent = new Intent(MainActivity.this, RezervacijaActivity.class);
        intent.putExtra(EXTRA_DEVICE_TYPE, deviceType);
        startActivity(intent);
    }
}
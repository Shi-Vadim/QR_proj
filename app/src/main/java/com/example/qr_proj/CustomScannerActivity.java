package com.example.qr_proj;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.google.zxing.integration.android.IntentIntegrator;
import com.google.zxing.integration.android.IntentResult;

public class CustomScannerActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        new IntentIntegrator(this)
                .setPrompt("Наведите камеру на QR-код")
                .setBeepEnabled(true)
                .setOrientationLocked(false)
                .initiateScan();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        IntentResult result = IntentIntegrator.parseActivityResult(requestCode, resultCode, data);
        if (result != null) {
            String scannedText = result.getContents();

            if (scannedText != null) {
                handleScannedText(scannedText);
            } else {
                finish();
            }
        }
    }

    private void handleScannedText(String scannedText) {
        Intent intent;

        if (scannedText.toLowerCase().contains("house")) {
            intent = new Intent(this, HouseActivity.class);
            startActivity(intent);
            finish();
        } else if (scannedText.toLowerCase().contains("car")) {
            intent = new Intent(this, CarActivity.class);
            startActivity(intent);
            finish();
        } else if (scannedText.toLowerCase().contains("tree")) {
            intent = new Intent(this, TreeActivity.class);
            startActivity(intent);
            finish();
        } else {
            finish();
        }
    }
}
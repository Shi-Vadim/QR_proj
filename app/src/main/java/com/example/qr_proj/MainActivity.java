package com.example.qr_proj;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.common.BitMatrix;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        generateAndShowQRCodes();
    }

    private void generateAndShowQRCodes() {
        LinearLayout qrContainer = findViewById(R.id.qrContainer);

        if (qrContainer != null) {
            Bitmap qrHouse = createQRCode("house");
            if (qrHouse != null) {
                ImageView imageView1 = new ImageView(this);
                imageView1.setImageBitmap(qrHouse);
                imageView1.setLayoutParams(new LinearLayout.LayoutParams(300, 300));
                qrContainer.addView(imageView1);
            }

            Bitmap qrCar = createQRCode("car");
            if (qrCar != null) {
                ImageView imageView2 = new ImageView(this);
                imageView2.setImageBitmap(qrCar);
                imageView2.setLayoutParams(new LinearLayout.LayoutParams(300, 300));
                qrContainer.addView(imageView2);
            }

            Bitmap qrTree = createQRCode("tree");
            if (qrTree != null) {
                ImageView imageView3 = new ImageView(this);
                imageView3.setImageBitmap(qrTree);
                imageView3.setLayoutParams(new LinearLayout.LayoutParams(300, 300));
                qrContainer.addView(imageView3);
            }
        }
    }

    private Bitmap createQRCode(String text) {
        try {
            BitMatrix matrix = new MultiFormatWriter().encode(
                    text, BarcodeFormat.QR_CODE, 400, 400);

            int width = matrix.getWidth();
            int height = matrix.getHeight();
            Bitmap bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.RGB_565);

            for (int x = 0; x < width; x++) {
                for (int y = 0; y < height; y++) {
                    bitmap.setPixel(x, y, matrix.get(x, y) ? Color.BLACK : Color.WHITE);
                }
            }
            return bitmap;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void onScanButtonClick(View view) {
        Intent intent = new Intent(this, CustomScannerActivity.class);
        startActivity(intent);
    }

    public void onTestHouseClick(View view) {
        Intent intent = new Intent(this, HouseActivity.class);
        startActivity(intent);
    }

    public void onTestCarClick(View view) {
        Intent intent = new Intent(this, CarActivity.class);
        startActivity(intent);
    }

    public void onTestTreeClick(View view) {
        Intent intent = new Intent(this, TreeActivity.class);
        startActivity(intent);
    }
}
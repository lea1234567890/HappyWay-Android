package com.example.mapbox;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import com.google.zxing.integration.android.IntentIntegrator;
import com.google.zxing.integration.android.IntentResult;

public class QRCodeScannerActivity extends AppCompatActivity {

    private static final int PERMISSION_REQUEST_CAMERA = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            if (checkSelfPermission(Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.CAMERA}, PERMISSION_REQUEST_CAMERA);
            } else {
                initQRCodeScanner();
            }
        } else {
            initQRCodeScanner();
        }
    }

    private void initQRCodeScanner() {
        IntentIntegrator integrator = new IntentIntegrator(this);
        integrator.setDesiredBarcodeFormats(IntentIntegrator.QR_CODE);
        integrator.setOrientationLocked(true);
        integrator.setPrompt("Scan a QR code");
        integrator.initiateScan();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        IntentResult result = IntentIntegrator.parseActivityResult(requestCode, resultCode, data);
        if (result != null) {
            if (result.getContents() == null) {
                Toast.makeText(this, "Scan cancelled", Toast.LENGTH_LONG).show();
            } else {
                //Toast.makeText(this, "Scanned: " + result.getContents(), Toast.LENGTH_LONG).show();
                String qrContent = result.getContents();
                displayQRContentInfo(qrContent);
            }
        } else {
            super.onActivityResult(requestCode, resultCode, data);
        }
    }

    private void displayQRContentInfo(String qrContent) {

        String[] qrData = qrContent.split(",");

        if (qrData.length >= 4) {
            int labelIndex = Integer.parseInt(qrData[3].trim());

            String[] locations = getResources().getStringArray(R.array.locations);
            String[] labels = getResources().getStringArray(R.array.label);
            String[] descriptions = getResources().getStringArray(R.array.description);

            if (labelIndex >= 0 && labelIndex < locations.length) {
                String locationInfo = locations[labelIndex];
                String[] locationInfoParts = locationInfo.split(",");
                String label = locationInfoParts[3].trim();
                String description = locationInfoParts[4].trim();

                // Display the extracted information
                Toast.makeText(this, "Nom: " + label + "\nDescription: " + description, Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(this, "Invalid label index", Toast.LENGTH_LONG).show();
            }
        } else {
            Toast.makeText(this, "Invalid QR code content", Toast.LENGTH_LONG).show();
        }
    }
}
package com.example.mapbox;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class ParticulierView extends AppCompatActivity {

    Button btnRetour;
    Button btnContinuer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_particulier_view);

        btnRetour = findViewById(R.id.btnRetour);
        btnContinuer = findViewById(R.id.btnValiderParticulier);

        Intent pagePrecedente = new Intent(getApplicationContext(), SelectionConnexion.class);
        Intent map = new Intent(getApplicationContext(), MAPBOX.class);

        btnRetour.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(pagePrecedente);
            }
        });

        btnContinuer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(map);
            }
        });

    }
}
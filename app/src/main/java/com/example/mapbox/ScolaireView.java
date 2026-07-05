package com.example.mapbox;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class ScolaireView extends AppCompatActivity {

    Button btnRetour;
    Button btnValider;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_scolaire_view);
        btnRetour = findViewById(R.id.btnAnnulerScolaire);
        btnValider = findViewById(R.id.btnValiderScolaire);
        Intent continuer = new Intent(getApplicationContext(), MAPBOX.class);
        Intent retourEnArriere = new Intent(getApplicationContext(), SelectionConnexion.class);

        btnRetour.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(retourEnArriere);
            }
        });

        btnValider.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(continuer);
            }
        });
    }
}
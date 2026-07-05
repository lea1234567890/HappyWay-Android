package com.example.mapbox;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class SelectionConnexion extends AppCompatActivity {

    Button btnParticulier;
    Button btnScolaire;
    Button btnGroupe;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_selection_connexion);
        btnParticulier = findViewById(R.id.btnParticulier);
        btnScolaire = findViewById(R.id.btnScolaireSelection);
        btnGroupe = findViewById(R.id.btnGroupe);

        Intent ParticulierView = new Intent(getApplicationContext(), com.example.mapbox.ParticulierView.class);
        Intent ScolaireView = new Intent(getApplicationContext(), com.example.mapbox.ScolaireView.class);
        Intent GroupeView = new Intent(getApplicationContext(), com.example.mapbox.GroupeView.class);


        btnParticulier.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(ParticulierView);
            }
        });

        btnScolaire.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(ScolaireView);
            }
        });

        btnGroupe.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(GroupeView);
            }
        });

    }
}
package com.example.mapbox;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.NumberPicker;

import androidx.appcompat.app.AppCompatActivity;

public class GroupeView extends AppCompatActivity {

    NumberPicker picker;
    Button btnAnnuler;
    Button btnValider;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_groupe_view);

        btnAnnuler = findViewById(R.id.btnAnnulerGroupe);
        btnValider = findViewById(R.id.btnValiderGroupe);
        Intent retournerEnArriere = new Intent(getApplicationContext(), SelectionConnexion.class);
        Intent mapActivity = new Intent(getApplicationContext(), MAPBOX.class);


        picker = findViewById(R.id.pickerNumber);
        picker.setMaxValue(10);
        picker.setMinValue(2);

        btnAnnuler.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(retournerEnArriere);
            }
        });

        btnValider.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(mapActivity);
            }
        });
    }
}
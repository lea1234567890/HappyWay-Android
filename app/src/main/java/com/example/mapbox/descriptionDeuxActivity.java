package com.example.mapbox;

import android.content.res.Resources;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class descriptionDeuxActivity extends AppCompatActivity {

    String nbDescription;
    String[] tabDescription;
    String[] tabLabel;

    TextView txtDescription, titreDescription;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_description_deux);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            Resources res = getResources();
            tabDescription = res.getStringArray(R.array.description);
            tabLabel = res.getStringArray(R.array.label);

            txtDescription = findViewById(R.id.txtDescription);
            titreDescription = findViewById(R.id.titreDescription);

            Bundle extras = getIntent().getExtras();
            nbDescription = extras.getString("nbDescription");

            txtDescription.setText(nbDescription);

            switch (nbDescription){
                case "1":
                    txtDescription.setText(tabDescription[0]);
                    titreDescription.setText(tabLabel[0]);
                    break;
                case "2":
                    txtDescription.setText(tabDescription[1]);
                    titreDescription.setText(tabLabel[0]);
                    break;
                case "3":
                    txtDescription.setText(tabDescription[2]);
                    titreDescription.setText(tabLabel[0]);
                    break;
                case "4":
                    txtDescription.setText(tabDescription[3]);
                    titreDescription.setText(tabLabel[0]);
                    break;
                case "5":
                    txtDescription.setText(tabDescription[4]);
                    titreDescription.setText(tabLabel[0]);
                    break;
                case "6":
                    txtDescription.setText(tabDescription[5]);
                    titreDescription.setText(tabLabel[0]);
                    break;
                case "7":
                    txtDescription.setText(tabDescription[6]);
                    titreDescription.setText(tabLabel[0]);
                    break;
                case "8":
                    txtDescription.setText(tabDescription[7]);
                    titreDescription.setText(tabLabel[0]);
                    break;
                case "9":
                    txtDescription.setText(tabDescription[8]);
                    titreDescription.setText(tabLabel[0]);
                    break;
                default:
                    break;
            }
            return insets;
        });
    }
}
package com.example.gestionetudiants;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {


    EditText etNom, etAge;
    Button btnAjouter, btnAfficher;
    Button btnAjouter, btnAfficher, btnModifier, btnSupprimer;

    ArrayList<String> listeEtudiants = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        btnModifier = findViewById(R.id.btnModifier);
        btnSupprimer = findViewById(R.id.btnSupprimer);
        btnSupprimer.setOnClickListener(v -> {

            if(!listeEtudiants.isEmpty()){
                listeEtudiants.remove(0);
                Toast.makeText(this, "Premier étudiant supprimé", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Liste vide", Toast.LENGTH_SHORT).show();
            }

        });

        // 🔹 Liaison XML → Java avec findViewById
        etNom = findViewById(R.id.etNom);
        etAge = findViewById(R.id.etAge);
        btnAjouter = findViewById(R.id.btnAjouter);
        btnAfficher = findViewById(R.id.btnAfficher);

        // 🔹 CREATE²

        btnAjouter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String nom = etNom.getText().toString();
                String age = etAge.getText().toString();

                if(nom.isEmpty() || age.isEmpty()){
                    Toast.makeText(MainActivity.this, "Remplir tous les champs", Toast.LENGTH_SHORT).show();
                } else {
                    listeEtudiants.add(nom + " - " + age);
                    Toast.makeText(MainActivity.this, "Etudiant ajouté", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // 🔹 READ
        btnAfficher.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if(listeEtudiants.isEmpty()){
                    Toast.makeText(MainActivity.this, "Liste vide", Toast.LENGTH_SHORT).show();
                } else {
                    StringBuilder resultat = new StringBuilder();

                    for(String e : listeEtudiants){
                        resultat.append(e).append("\n");
                    }

                    Toast.makeText(MainActivity.this, resultat.toString(), Toast.LENGTH_LONG).show();
                }
            }
        });
    }
}
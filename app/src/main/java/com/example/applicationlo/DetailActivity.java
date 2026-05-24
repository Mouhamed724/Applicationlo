package com.example.applicationlo;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    // Déclaration des composants
    TextView tvTitre;
    TextView tvAuteur;
    TextView tvIsbn;
    TextView tvDisponibilite;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Associer le layout XML
        setContentView(R.layout.activity_detail);

        // Activation du bouton retour
        ActionBar actionBar = getSupportActionBar();

        if (actionBar != null) {
            actionBar.setDisplayHomeAsUpEnabled(true);
        }

        // Récupération des vues
        tvTitre = findViewById(R.id.tvTitre);
        tvAuteur = findViewById(R.id.tvAuteur);
        tvIsbn = findViewById(R.id.tvIsbn);
        tvDisponibilite = findViewById(R.id.tvDisponibilite);

        // Récupération de l'objet Livre envoyé
        Livre livre = (Livre) getIntent().getSerializableExtra("livre");

        // Vérification
        if (livre != null) {

            tvTitre.setText(livre.getTitre());

            tvAuteur.setText("Auteur : " + livre.getAuteur());

            tvIsbn.setText("ISBN : " + livre.getIsbn());

            // Disponibilité
            if (livre.isDisponible()) {

                tvDisponibilite.setText("Disponible");

            } else {

                tvDisponibilite.setText("Indisponible");
            }
        }
    }

    // Gestion du bouton retour
    @Override
    public boolean onSupportNavigateUp() {

        finish();

        return true;
    }
}
package com.example.applicationlo;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Switch;

import androidx.appcompat.app.AppCompatActivity;

public class AddEditActivity extends AppCompatActivity {

    private EditText etTitre;
    private EditText etAuteur;
    private EditText etIsbn;

    private Switch switchDisponible;

    private Button btnEnregistrer;

    private AppDatabase database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_add_edit);

        etTitre = findViewById(R.id.etTitre);
        etAuteur = findViewById(R.id.etAuteur);
        etIsbn = findViewById(R.id.etIsbn);

        switchDisponible = findViewById(R.id.switchDisponible);

        btnEnregistrer = findViewById(R.id.btnEnregistrer);

        database = AppDatabase.getInstance(this);

        btnEnregistrer.setOnClickListener(v -> {

            Livre livre = new Livre(
                    0,
                    etTitre.getText().toString(),
                    etAuteur.getText().toString(),
                    etIsbn.getText().toString(),
                    switchDisponible.isChecked()
            );

            database.livreDao().insert(livre);

            finish();
        });
    }
}
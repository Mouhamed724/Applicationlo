package com.example.applicationlo;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerViewLivres;
    private FloatingActionButton fabAjouterLivre;

    private LivreAdapter livreAdapter;
    private ArrayList<Livre> listeLivres;

    private AppDatabase database;

    private ActivityResultLauncher<Intent> launcher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerViewLivres = findViewById(R.id.recyclerViewLivres);
        fabAjouterLivre = findViewById(R.id.fabAjouterLivre);

        database = AppDatabase.getInstance(this);

        listeLivres = new ArrayList<>();

        livreAdapter = new LivreAdapter(
                listeLivres,
                new LivreAdapter.OnLivreClickListener() {

                    @Override
                    public void onLivreClick(Livre livre) {

                        Intent intent = new Intent(
                                MainActivity.this,
                                DetailActivity.class
                        );

                        intent.putExtra("livre", livre);

                        startActivity(intent);
                    }

                    @Override
                    public void onLivreLongClick(Livre livre, int position) {

                        new AlertDialog.Builder(MainActivity.this)
                                .setTitle("Options")
                                .setItems(
                                        new String[]{"Supprimer"},
                                        (dialog, which) -> {

                                            database.livreDao().delete(livre);

                                            charger();
                                        }
                                )
                                .show();
                    }
                }
        );

        recyclerViewLivres.setLayoutManager(
                new LinearLayoutManager(this)
        );

        recyclerViewLivres.setAdapter(livreAdapter);

        fabAjouterLivre.setOnClickListener(v -> {

            Intent intent = new Intent(
                    MainActivity.this,
                    AddEditActivity.class
            );

            startActivity(intent);
        });

        charger();
    }

    private void charger() {

        listeLivres.clear();

        listeLivres.addAll(
                database.livreDao().getAllLivres()
        );

        livreAdapter.notifyDataSetChanged();
    }
}
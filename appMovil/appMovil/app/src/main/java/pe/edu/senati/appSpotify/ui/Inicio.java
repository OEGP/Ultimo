package pe.edu.senati.appSpotify.ui;

import pe.edu.senati.appSpotify.R;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class Inicio extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_inicio);

        Button btnIniciaSesion = findViewById(R.id.btnIniciaSesion);
        Button btnRegistrate = findViewById(R.id.btnRegistrate);

        btnIniciaSesion.setOnClickListener(v -> {

            Intent intent = new Intent(Inicio.this, Login.class);
            startActivity(intent);
        });

        btnRegistrate.setOnClickListener(v -> {

            Intent intent = new Intent(Inicio.this, Registrar.class);
            startActivity(intent);
        });
    }
}

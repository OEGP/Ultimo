package pe.edu.senati.appSpotify.ui;

import pe.edu.senati.appSpotify.R;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class Registrar extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_registrar);

        Button btnIniciaSesion = findViewById(R.id.tvIniciarSesion);

        btnIniciaSesion.setOnClickListener(v -> {
            Intent intent = new Intent(Registrar.this, Login.class);
            startActivity(intent);
            finish();
        });

        Button btnEmail = findViewById(R.id.tvRegistrarEm);

        btnEmail.setOnClickListener(v -> {
            Intent intent = new Intent(Registrar.this, menuRegistrarEm.class);
            startActivity(intent);
            finish();
        });

    }
}

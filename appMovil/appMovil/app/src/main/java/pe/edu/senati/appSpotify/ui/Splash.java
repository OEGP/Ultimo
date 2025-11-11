package pe.edu.senati.appSpotify.ui;

import pe.edu.senati.appSpotify.R;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class Splash extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        SharedPreferences prefs = getSharedPreferences("MisPreferencias", MODE_PRIVATE);
        boolean primeraVez = prefs.getBoolean("primeraVez", true);

        if (!primeraVez) {
            // Si ya no es la primera vez, saltar directamente
            startActivity(new Intent(this, Inicio.class));
            finish();
            return;
        } else {
            // Si es la primera vez, cambiar el valor
            prefs.edit().putBoolean("primeraVez", false).apply();
        }


        setContentView(R.layout.fragment_splash);// Asegúrate que existe este layout

        Button btnEmpezar = findViewById(R.id.btnEmpezar); // Asegúrate que el id exista

        btnEmpezar.setOnClickListener(v -> {
            Intent intent = new Intent(Splash.this, Inicio.class);
            startActivity(intent);
            finish();
        });
    }
}



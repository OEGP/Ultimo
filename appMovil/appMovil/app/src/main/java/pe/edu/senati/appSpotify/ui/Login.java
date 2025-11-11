package pe.edu.senati.appSpotify.ui;

import pe.edu.senati.appSpotify.R;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class Login extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_login);

        Button btnIniciaSesion = findViewById(R.id.tvRegistrar);

        btnIniciaSesion.setOnClickListener(v -> {
            Intent intent = new Intent(Login.this, Registrar.class);
            startActivity(intent);
            finish();
        });

        Button btnEmail = findViewById(R.id.tvIniciarSesionEm);

        btnEmail.setOnClickListener(v -> {
            Intent intent = new Intent(Login.this, menuLoginEm.class);
            startActivity(intent);
            finish();
        });


    }
}

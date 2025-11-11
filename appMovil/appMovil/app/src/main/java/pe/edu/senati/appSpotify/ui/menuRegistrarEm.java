package pe.edu.senati.appSpotify.ui;

import pe.edu.senati.appSpotify.R;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class menuRegistrarEm extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_menu_registrar);

        Button btnback = findViewById(R.id.back);

        btnback.setOnClickListener(v -> {
            Intent intent = new Intent(menuRegistrarEm.this, Registrar.class);
            startActivity(intent);
            finish();
        });
    }
}

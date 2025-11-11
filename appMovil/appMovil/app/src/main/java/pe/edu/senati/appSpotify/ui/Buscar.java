package pe.edu.senati.appSpotify.ui;

import pe.edu.senati.appSpotify.R;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class Buscar extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_buscar);

        Button btnP = findViewById(R.id.perfil);
        Button btnM = findViewById(R.id.PaMus);
        Button btnT = findViewById(R.id.ToCa);
        Button btnPod = findViewById(R.id.Podc);
        Button btnMenu = findViewById(R.id.principal);
        Button btnbibli = findViewById(R.id.biblioteca);
        Button btncrear = findViewById(R.id.crear);
        Button btnPre = findViewById(R.id.premiun);

        btnP.setOnClickListener(v -> {

            Intent intent = new Intent(Buscar.this, Perfil.class);
            startActivity(intent);
        });

        btnM.setOnClickListener(v -> {

            Intent intent = new Intent(Buscar.this, Music.class);
            startActivity(intent);
        });

        btnT.setOnClickListener(v -> {

            Intent intent = new Intent(Buscar.this, TodasMusic.class);
            startActivity(intent);
        });

        btnPod.setOnClickListener(v -> {

            Intent intent = new Intent(Buscar.this, PodCast.class);
            startActivity(intent);
        });

        btnMenu.setOnClickListener(v -> {

            Intent intent = new Intent(Buscar.this, Menu.class);
            startActivity(intent);
        });

        btnbibli.setOnClickListener(v -> {

            Intent intent = new Intent(Buscar.this, bibli.class);
            startActivity(intent);
        });

        btncrear.setOnClickListener(v -> {

            Intent intent = new Intent(Buscar.this, crear.class);
            startActivity(intent);
        });

        btnPre.setOnClickListener(v -> {

            Intent intent = new Intent(Buscar.this, Premiun.class);
            startActivity(intent);
        });

    }
}
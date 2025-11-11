package pe.edu.senati.appSpotify.ui;

import pe.edu.senati.appSpotify.R;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class TodasMusic extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_todas_music);

        Button btnP = findViewById(R.id.perfil);
        Button btnM = findViewById(R.id.PaMus);
        Button btnT = findViewById(R.id.ToCa);
        Button btnPod = findViewById(R.id.Podc);
        Button btnbuscar = findViewById(R.id.buscar);
        Button btnMenu = findViewById(R.id.principal);
        Button btnbibli = findViewById(R.id.biblioteca);
        Button btncrear = findViewById(R.id.crear);
        Button btnPre = findViewById(R.id.premiun);

        btnP.setOnClickListener(v -> {

            Intent intent = new Intent(TodasMusic.this, Perfil.class);
            startActivity(intent);
        });

        btnM.setOnClickListener(v -> {

            Intent intent = new Intent(TodasMusic.this, Music.class);
            startActivity(intent);
        });

        btnT.setOnClickListener(v -> {

            Intent intent = new Intent(TodasMusic.this, TodasMusic.class);
            startActivity(intent);
        });

        btnPod.setOnClickListener(v -> {

            Intent intent = new Intent(TodasMusic.this, PodCast.class);
            startActivity(intent);
        });

        btnbuscar.setOnClickListener(v -> {

            Intent intent = new Intent(TodasMusic.this, Buscar.class);
            startActivity(intent);
        });

        btnbibli.setOnClickListener(v -> {

            Intent intent = new Intent(TodasMusic.this, bibli.class);
            startActivity(intent);
        });

        btncrear.setOnClickListener(v -> {

            Intent intent = new Intent(TodasMusic.this, crear.class);
            startActivity(intent);
        });

        btnPre.setOnClickListener(v -> {

            Intent intent = new Intent(TodasMusic.this, Premiun.class);
            startActivity(intent);
        });

        btnMenu.setOnClickListener(v -> {

            Intent intent = new Intent(TodasMusic.this, Premiun.class);
            startActivity(intent);
        });

    }
}


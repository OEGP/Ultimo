package pe.edu.senati.appSpotify.ui;

import pe.edu.senati.appSpotify.R;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class Premiun extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_premiun);

        Button btnP = findViewById(R.id.perfil);
        Button btnM = findViewById(R.id.PaMus);
        Button btnT = findViewById(R.id.ToCa);
        Button btnPod = findViewById(R.id.Podc);
        Button btnMenu = findViewById(R.id.principal);
        Button btnbuscar = findViewById(R.id.buscar);
        Button btncrear = findViewById(R.id.crear);
        Button btnbibli = findViewById(R.id.biblioteca);

        btnP.setOnClickListener(v -> {

            Intent intent = new Intent(Premiun.this, Perfil.class);
            startActivity(intent);
        });

        btnM.setOnClickListener(v -> {

            Intent intent = new Intent(Premiun.this, Music.class);
            startActivity(intent);
        });

        btnT.setOnClickListener(v -> {

            Intent intent = new Intent(Premiun.this, TodasMusic.class);
            startActivity(intent);
        });

        btnPod.setOnClickListener(v -> {

            Intent intent = new Intent(Premiun.this, PodCast.class);
            startActivity(intent);
        });

        btnMenu.setOnClickListener(v -> {

            Intent intent = new Intent(Premiun.this, Menu.class);
            startActivity(intent);
        });

        btnbuscar.setOnClickListener(v -> {

            Intent intent = new Intent(Premiun.this, bibli.class);
            startActivity(intent);
        });

        btncrear.setOnClickListener(v -> {

            Intent intent = new Intent(Premiun.this, crear.class);
            startActivity(intent);
        });

        btnbibli.setOnClickListener(v -> {

            Intent intent = new Intent(Premiun.this, Premiun.class);
            startActivity(intent);
        });

    }
}
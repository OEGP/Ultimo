package pe.edu.senati.appSpotify.ui;

import pe.edu.senati.appSpotify.R;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class crear extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_crear);

        Button back = findViewById(R.id.back);


        back.setOnClickListener(v -> {

            Intent intent = new Intent(crear.this, Menu.class);
            startActivity(intent);
        });



    }
}
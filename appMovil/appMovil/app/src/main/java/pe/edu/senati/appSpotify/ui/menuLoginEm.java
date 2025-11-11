package pe.edu.senati.appSpotify.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import pe.edu.senati.appSpotify.R;

public class menuLoginEm extends AppCompatActivity {

    private EditText etEmail, etPassword;
    private Button btnLoginEmail;

    // Reemplaza según tu configuración
    private final String URL_LOGIN = "http://10.0.2.2:3000/api/users";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_menu_login); // tu layout con EditText y botón

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLoginEmail = findViewById(R.id.btnLoginEmail);

        btnLoginEmail.setOnClickListener(v -> loginUser());
    }

    private void loginUser() {
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        if(email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Ingresa email y contraseña", Toast.LENGTH_SHORT).show();
            return;
        }

        StringRequest request = new StringRequest(Request.Method.GET, URL_LOGIN,
                response -> {
                    try {
                        JSONArray jsonArray = new JSONArray(response); // todos los usuarios
                        boolean found = false;

                        for (int i = 0; i < jsonArray.length(); i++) {
                            JSONObject user = jsonArray.getJSONObject(i);
                            String userEmail = user.getString("email");
                            String userPassword = user.getString("password");

                            if(userEmail.equals(email) && userPassword.equals(password)) {
                                found = true;
                                break;
                            }
                        }

                        if(found){
                            Toast.makeText(menuLoginEm.this, "Login exitoso", Toast.LENGTH_SHORT).show();
                            Intent intent = new Intent(menuLoginEm.this, Menu.class);
                            startActivity(intent);
                            finish();
                        } else {
                            Toast.makeText(menuLoginEm.this, "Email o contraseña incorrectos", Toast.LENGTH_SHORT).show();
                        }

                    } catch (JSONException e) {
                        e.printStackTrace();
                        Toast.makeText(menuLoginEm.this, "Error parseando JSON", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> Toast.makeText(menuLoginEm.this, "Error de conexión: " + error.getMessage(), Toast.LENGTH_SHORT).show()
        );

        RequestQueue queue = Volley.newRequestQueue(this);
        queue.add(request);
    }
}

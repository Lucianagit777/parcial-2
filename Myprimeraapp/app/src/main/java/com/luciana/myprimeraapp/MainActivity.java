package com.luciana.myprimeraapp;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText etEmailLogin, etPassLogin;
    Button btnIngresar;
    TextView btnIrRegistro;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Enlaces con los componentes del XML
        etEmailLogin = findViewById(R.id.etEmailLogin);
        etPassLogin = findViewById(R.id.etPassLogin);
        btnIngresar = findViewById(R.id.btnIngresar);
        btnIrRegistro = findViewById(R.id.btnIrRegistro);

        db = new DatabaseHelper(this);

        // Acción de Ingresar
        btnIngresar.setOnClickListener(v -> {
            String email = etEmailLogin.getText().toString().trim();
            String pass = etPassLogin.getText().toString().trim();

            if (email.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Complete ambos campos", Toast.LENGTH_SHORT).show();
                return;
            }

            // Validar usuario en la BD
            if (db.validarUsuario(email, pass)) {
                Toast.makeText(this, "Sesión iniciada con: " + email, Toast.LENGTH_SHORT).show();

                // Si existe, ir a pantalla principal
                Intent intent = new Intent(MainActivity.this, RegistroActivity.class);
                intent.putExtra("email", email);
                startActivity(intent);
                finish();

            } else {
                Toast.makeText(this, "Usuario o contraseña incorrectos", Toast.LENGTH_LONG).show();
            }
        });

        // Ir a registrar nuevo usuario
        btnIrRegistro.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, RegistroActivity.class);
            startActivity(intent);
        });
    }
}

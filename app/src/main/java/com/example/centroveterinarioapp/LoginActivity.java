package com.example.centroveterinarioapp;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class LoginActivity extends AppCompatActivity {

    private FirebaseAuth mAuth;
    private EditText inputEmail;
    private EditText inputPassword;
    private ProgressBar progreso;
    private Button botonIngresar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        mAuth = FirebaseAuth.getInstance();

        inputEmail = findViewById(R.id.input_email_login);
        inputPassword = findViewById(R.id.input_password_login);
        botonIngresar = findViewById(R.id.boton_ingresar);
        progreso = findViewById(R.id.progreso_login);
        Button botonIrRegistro = findViewById(R.id.boton_ir_registro);

        ImageView imagenLogin = findViewById(R.id.imagen_login);
        Glide.with(this)
                .load(getString(R.string.url_imagen_hero))
                .into(imagenLogin);

        botonIngresar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (validarEntrada()) {
                    iniciarSesion();
                }
            }
        });

        botonIrRegistro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(LoginActivity.this, RegistroActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }

    @Override
    protected void onStart() {
        super.onStart();
        FirebaseUser usuarioActual = mAuth.getCurrentUser();
        if (usuarioActual != null) {
            irAlInicio();
        }
    }

    private boolean validarEntrada() {
        String email = inputEmail.getText().toString().trim();
        String password = inputPassword.getText().toString().trim();

        if (email.isEmpty()) {
            inputEmail.setError(getString(R.string.error_email_vacio));
            return false;
        }
        if (password.length() < 6) {
            inputPassword.setError(getString(R.string.error_password_corta));
            return false;
        }
        return true;
    }

    private void iniciarSesion() {
        mostrarCargando(true);
        String email = inputEmail.getText().toString().trim();
        String password = inputPassword.getText().toString().trim();

        mAuth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(this, new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        mostrarCargando(false);
                        if (task.isSuccessful()) {
                            mostrarMensaje(getString(R.string.toast_login_ok));
                            irAlInicio();
                        } else {
                            mostrarMensaje(getString(R.string.toast_login_error));
                        }
                    }
                });
    }

    private void irAlInicio() {
        Intent intent = new Intent(LoginActivity.this, MainActivity.class);
        startActivity(intent);
        finish();
    }

    private void mostrarCargando(boolean cargando) {
        if (cargando) {
            progreso.setVisibility(View.VISIBLE);
        } else {
            progreso.setVisibility(View.GONE);
        }
        botonIngresar.setEnabled(!cargando);
    }

    private void mostrarMensaje(String mensaje) {
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show();
    }
}

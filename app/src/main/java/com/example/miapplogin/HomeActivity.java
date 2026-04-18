package com.example.miapplogin;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {

    private TextView tvBienvenida;
    private Button   btnCerrarSesion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);
        initViews();
        cargarDatosUsuario();
        setupListeners();
        setupOnBackPressed();
    }

    private void initViews() {
        tvBienvenida    = findViewById(R.id.tvBienvenida);
        btnCerrarSesion = findViewById(R.id.btnCerrarSesion);
    }

    private void cargarDatosUsuario() {
        // Recuperar el dato enviado desde LoginActivity
        String usuario = getIntent().getStringExtra("USUARIO");
        if (usuario != null && !usuario.isEmpty()) {
            tvBienvenida.setText(getString(R.string.msg_bienvenido_formato, usuario));
        } else {
            tvBienvenida.setText(getString(R.string.msg_bienvenido));
        }
    }

    private void setupListeners() {
        btnCerrarSesion.setOnClickListener(v -> confirmarCierreSesion());
    }

    private void setupOnBackPressed() {
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                confirmarCierreSesion();
            }
        });
    }

    private void confirmarCierreSesion() {
        new AlertDialog.Builder(this)
                .setTitle(R.string.dialog_cerrar_titulo)
                .setMessage(R.string.dialog_cerrar_mensaje)
                .setPositiveButton(R.string.si, (dialog, which) -> irALogin())
                .setNegativeButton(R.string.cancelar, null)
                .show();
    }

    private void irALogin() {
        Intent intent = new Intent(HomeActivity.this, LoginActivity.class);
        // Limpiar el back stack para no regresar a Home
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}

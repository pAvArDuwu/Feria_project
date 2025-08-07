package com.example.transportemicros;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.transportemicros.controlador.ConductorActivity;
import com.example.transportemicros.controlador.UsuarioActivity;

public class RegistroActivity extends AppCompatActivity {

    // Declaración de vistas
    private EditText etNombreCompleto, etEmail, etTelefono, etPassword, etConfirmPassword;
    private EditText etLicencia, etPlaca;
    private CheckBox cbTerminos;
    private Button btnRegistrarse;
    private RadioGroup rgRol;
    private RadioButton rbUsuario, rbConductor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_registro);

        // Inicializar vistas
        etNombreCompleto = findViewById(R.id.etNombreCompleto);
        etEmail = findViewById(R.id.etEmail);
        etTelefono = findViewById(R.id.etTelefono);
        etPassword = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        etLicencia = findViewById(R.id.etLicencia);
        etPlaca = findViewById(R.id.etPlaca);
        cbTerminos = findViewById(R.id.cbTerminos);
        btnRegistrarse = findViewById(R.id.btnRegistrarse);
        rgRol = findViewById(R.id.rgRol);
        rbUsuario = findViewById(R.id.rbUsuario);
        rbConductor = findViewById(R.id.rbConductor);

        // Mostrar/ocultar campos según el rol seleccionado
        rgRol.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.rbConductor) {
                etLicencia.setVisibility(View.VISIBLE);
                etPlaca.setVisibility(View.VISIBLE);
            } else {
                etLicencia.setVisibility(View.GONE);
                etPlaca.setVisibility(View.GONE);
            }
        });

        // Acción al hacer clic en Registrarse
        btnRegistrarse.setOnClickListener(v -> {
            String nombre = etNombreCompleto.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String telefono = etTelefono.getText().toString().trim();
            String password = etPassword.getText().toString();
            String confirmPassword = etConfirmPassword.getText().toString();

            boolean esConductor = rbConductor.isChecked();
            String licencia = etLicencia.getText().toString().trim();
            String placa = etPlaca.getText().toString().trim();

            if (nombre.isEmpty() || email.isEmpty() || telefono.isEmpty() ||
                    password.isEmpty() || confirmPassword.isEmpty()) {
                Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!password.equals(confirmPassword)) {
                Toast.makeText(this, "Las contraseñas no coinciden", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!cbTerminos.isChecked()) {
                Toast.makeText(this, "Debes aceptar los términos", Toast.LENGTH_SHORT).show();
                return;
            }

            if (esConductor && (licencia.isEmpty() || placa.isEmpty())) {
                Toast.makeText(this, "Completa los campos de conductor", Toast.LENGTH_SHORT).show();
                return;
            }

            // Aquí podrías guardar en Firebase o enviar a otra actividad
            if (esConductor) {
                Toast.makeText(this, "Registro como Conductor exitoso", Toast.LENGTH_SHORT).show();
                // TODO: guardar datos de conductor
            } else {
                Toast.makeText(this, "Registro como Usuario exitoso", Toast.LENGTH_SHORT).show();
                // TODO: guardar datos de usuario
            }
            Intent intent;
            if (esConductor) {
                intent = new Intent(RegistroActivity.this, ConductorActivity.class);
            } else {
                intent = new Intent(RegistroActivity.this, UsuarioActivity.class);
            }
            startActivity(intent);
            finish(); // Opcional: cerrar pantalla de registro

        });
    }
}

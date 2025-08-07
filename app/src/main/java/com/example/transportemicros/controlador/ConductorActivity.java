package com.example.transportemicros.controlador;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.transportemicros.R;

import java.util.Calendar;

public class ConductorActivity extends AppCompatActivity {

    private ImageView imgFotoPerfil;
    private EditText etNombre, etCorreo, etTelefono, etLicencia, etFechaVenc;
    private Spinner spinnerLinea;
    private Button btnCambiarFoto, btnGuardar;

    private String[] lineas = {
            "Línea 1", "Línea 2", "Línea 3", "Línea 4", "Línea 5",
            "Línea 6", "Línea 7", "Línea 8", "Línea 9", "Línea 10"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_conductor);

        // Vincular vistas
        imgFotoPerfil = findViewById(R.id.imgFotoPerfilConductor);
        etNombre = findViewById(R.id.etConductorNombre);
        etCorreo = findViewById(R.id.etConductorCorreo);
        etTelefono = findViewById(R.id.etConductorTelefono);
        etLicencia = findViewById(R.id.etNumeroLicencia);
        etFechaVenc = findViewById(R.id.etFechaVencimiento);
        spinnerLinea = findViewById(R.id.spinnerLinea);
        btnCambiarFoto = findViewById(R.id.btnCambiarFotoConductor);
        btnGuardar = findViewById(R.id.btnGuardarConductor);

        // Cargar datos en Spinner
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, lineas);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerLinea.setAdapter(adapter);

        // Selector de fecha
        etFechaVenc.setOnClickListener(v -> mostrarDatePicker());

        // Guardar cambios
        btnGuardar.setOnClickListener(v -> guardarDatos());
    }

    private void mostrarDatePicker() {
        final Calendar calendar = Calendar.getInstance();
        int anio = calendar.get(Calendar.YEAR);
        int mes = calendar.get(Calendar.MONTH);
        int dia = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(
                this,
                (view, year, month, dayOfMonth) -> {
                    String fecha = dayOfMonth + "/" + (month + 1) + "/" + year;
                    etFechaVenc.setText(fecha);
                },
                anio, mes, dia
        );
        datePickerDialog.show();
    }

    private void guardarDatos() {
        String nombre = etNombre.getText().toString();
        String correo = etCorreo.getText().toString();
        String telefono = etTelefono.getText().toString();
        String licencia = etLicencia.getText().toString();
        String fechaVenc = etFechaVenc.getText().toString();
        String linea = spinnerLinea.getSelectedItem().toString();

        if (nombre.isEmpty() || correo.isEmpty() || telefono.isEmpty() || licencia.isEmpty() || fechaVenc.isEmpty()) {
            Toast.makeText(this, "Por favor, completa todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        Toast.makeText(this, "Datos guardados:\n" +
                "Nombre: " + nombre + "\n" +
                "Correo: " + correo + "\n" +
                "Teléfono: " + telefono + "\n" +
                "Licencia: " + licencia + "\n" +
                "Vence: " + fechaVenc + "\n" +
                "Línea: " + linea, Toast.LENGTH_LONG).show();
    }
}

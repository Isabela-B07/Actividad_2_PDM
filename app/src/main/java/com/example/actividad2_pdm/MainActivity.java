package com.example.actividad2_pdm;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.annotation.Nullable;

public class MainActivity extends AppCompatActivity {

    private EditText editTextMensaje;
    private Button buttonEnviar;
    private TextView textViewResultado;

    private ActivityResultLauncher<Intent> activity2Launcher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextMensaje = findViewById(R.id.editTextMensaje);
        buttonEnviar = findViewById(R.id.buttonEnviar);
        textViewResultado = findViewById(R.id.textViewResultado);

        // Registramos el "launcher" que recibirá el resultado de Activity2
        activity2Launcher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getData() != null) {
                        String resultado = result.getData().getStringExtra("resultado");
                        if (resultado != null) {
                            textViewResultado.setText(resultado);
                        }
                    }
                }
        );

        buttonEnviar.setOnClickListener(v -> {
            String mensaje = editTextMensaje.getText().toString();

            Intent intent = new Intent(MainActivity.this, Activity2.class);
            intent.putExtra("mensaje", mensaje);

            activity2Launcher.launch(intent);
        });
    }
}
package com.example.actividad2_pdm;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Activity2 extends AppCompatActivity {

    private TextView textViewMensajeRecibido;
    private Button buttonAceptar;
    private Button buttonCancelar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_2);

        textViewMensajeRecibido = findViewById(R.id.textViewMensajeRecibido);
        buttonAceptar = findViewById(R.id.buttonAceptar);
        buttonCancelar = findViewById(R.id.buttonCancelar);

        // Recibimos el mensaje que envió MainActivity
        String mensaje = getIntent().getStringExtra("mensaje");
        textViewMensajeRecibido.setText(mensaje);

        buttonAceptar.setOnClickListener(v -> {
            Intent resultIntent = new Intent();
            resultIntent.putExtra("resultado", "Recibido");
            setResult(RESULT_OK, resultIntent);
            finish();
        });

        buttonCancelar.setOnClickListener(v -> {
            Intent resultIntent = new Intent();
            resultIntent.putExtra("resultado", "Cancelado");
            setResult(RESULT_OK, resultIntent);
            finish();
        });
    }
}
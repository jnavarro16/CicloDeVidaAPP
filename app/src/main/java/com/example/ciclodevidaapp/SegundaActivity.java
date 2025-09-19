package com.example.ciclodevidaapp;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SegundaActivity extends AppCompatActivity
{
    private static final String ETIQUETA = "CICLO - ";

    // la activity/layout se crea/carga
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_segunda);

        // Mensaje para el logcat
        Log.d(ETIQUETA, "onCreate() ejecutadose en la Segunda Pantalla.");
    }

    // La acitvity se pondrá visible
    @Override
    protected void onStart()
    {
        super.onStart();
        Log.d(ETIQUETA, "onStart() ejecutadose en la Segunda Pantalla.");
    }

    // la activity esta en primer plano para interactuar
    @Override
    protected void onResume()
    {
        super.onResume();
        Log.d(ETIQUETA, "onResume() ejecutadose en la Segunda Pantalla.");
    }

    // la activity se pasa a segundo plano
    @Override
    protected void onPause()
    {
        super.onPause();
        Log.d(ETIQUETA, "onPause() ejecutadose en la Segunda Pantalla..");

        // Toast
        Toast toast1 = Toast.makeText(getApplicationContext(), "Ejemplo Toast", Toast.LENGTH_SHORT);
        toast1.show();
    }

    // la activity/layout ya no es visible
    @Override
    protected void onStop()
    {
        super.onStop();
        Log.d(ETIQUETA, "onStop() ejecutadose en la Segunda Pantalla.");
    }

    // la activity/layout vuelve a mostrarse despues de estar parada
    @Override
    protected void onRestart()
    {
        super.onRestart();
        Log.d(ETIQUETA, "onRestart() ejecutadose en la Segunda Pantalla.");
    }

    // la activity se destruye por cerrar la app o cambiar la rotacion
    @Override
    protected void onDestroy()
    {
        super.onDestroy();
        Log.d(ETIQUETA, "onDestroy() ejecutadose en la Segunda Pantalla..");
    }
}
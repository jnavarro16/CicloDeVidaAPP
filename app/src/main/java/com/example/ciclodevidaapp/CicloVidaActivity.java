package com.example.ciclodevidaapp;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

public class CicloVidaActivity extends AppCompatActivity
{
    // variable estatica para utilizar como etiqueta
    private static final String ETIQUETA = "CICLO - ";

    // la activity/layout se crea/carga
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ciclo_vida);

        // Mensaje para el logcat
        Log.d(ETIQUETA, "onCreate() ejecutado.");

        Button botonAbrir = findViewById(R.id.btnAbrirSegunda);
        botonAbrir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intento = new Intent(CicloVidaActivity.this, SegundaActivity.class);
                startActivity(intento);
            }
        });
    }

    // La acitvity se pondrá visible
    @Override
    protected void onStart()
    {
        super.onStart();
        Log.d(ETIQUETA, "onStart() ejecutado.");
    }

    // la activity esta en primer plano para interactuar
    @Override
    protected void onResume()
    {
        super.onResume();
        Log.d(ETIQUETA, "onResume() ejecutado.");
    }

    // la activity se pasa a segundo plano
    @Override
    protected void onPause()
    {
        super.onPause();
        Log.d(ETIQUETA, "onPause() ejecutado.");

        // Toast
        Toast toast1 = Toast.makeText(getApplicationContext(), "Ejemplo Toast", Toast.LENGTH_SHORT);
        toast1.show();
    }

    // la activity/layout ya no es visible
    @Override
    protected void onStop()
    {
        super.onStop();
        Log.d(ETIQUETA, "onStop() ejecutado.");
    }

    // la activity/layout vuelve a mostrarse despues de estar parada
    @Override
    protected void onRestart()
    {
        super.onRestart();
        Log.d(ETIQUETA, "onRestart() ejecutado.");
    }

    // la activity se destruye por cerrar la app o cambiar la rotacion
    @Override
    protected void onDestroy()
    {
        super.onDestroy();
        Log.d(ETIQUETA, "onDestroy() ejecutado.");
    }
}
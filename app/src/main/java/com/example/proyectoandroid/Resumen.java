package com.example.proyectoandroid;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Set;

public class Resumen extends AppCompatActivity {

    //Bundle con los datos de todas las Activities.
    private Bundle datos;

    //Componentes del Activity
    private TextView tvNombre, tvEmail, tvUrban, tvBudget, tvDestination, tvTerrain, tvSeason,
            tvDuration, tvPeople, tvVehicle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_resumen);

        Intent intent = getIntent();
        datos = intent.getExtras();
        Set<String> keys = datos.keySet();

//        Descomentar en caso de error en el envio de los datos.
//        for (String key : keys) {
//            Log.d("Bundle Key", "Clave: " + key + ", Valor: " + datos.get(key));
//        }
//
//        if (datos == null){
//            Toast.makeText(this, "El Bundle ha pasado vacío", Toast.LENGTH_SHORT).show();
//        }

        //Asignación de los componentes y los valores.
        tvNombre = findViewById(R.id.tvName);
        tvNombre.setText(datos.getString("Nombre"));

        tvEmail = findViewById(R.id.tvEmail);
        tvEmail.setText(datos.getString("Email"));

        tvBudget = findViewById(R.id.tvBudget);
        tvBudget.setText(datos.getInt("Presupuesto Minimo") + " - " + datos.getInt("Presupuesto Maximo") + "€");

        tvUrban = findViewById(R.id.tvUrban);
        tvUrban.setText(datos.getString("Urbano_Rural"));

        tvDestination = findViewById(R.id.tvDestination);
        tvDestination.setText(datos.getString("Destino"));

        tvTerrain = findViewById(R.id.tvTerrain);
        tvTerrain.setText(datos.getString("Terreno"));

        tvSeason = findViewById(R.id.tvSeason);
        tvSeason.setText(datos.getString("Estación"));

        tvDuration = findViewById(R.id.tvDuration);
        tvDuration.setText(datos.getString("Duración"));

        tvPeople = findViewById(R.id.tvPeople);
        tvPeople.setText(datos.getString("Numero Personas"));

        tvVehicle = findViewById(R.id.tvVehicle);
        tvVehicle.setText(datos.getString("Vehiculo"));

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    //Controlador de la música
    @Override
    protected void onResume() {
        super.onResume();
        // Reanudar la música al regresar al primer plano
        Intent resumeIntent = new Intent(this, MusicService.class);
        startService(resumeIntent);  // Reanudar la música si el servicio está detenido
    }

    @Override
    protected void onPause() {
        super.onPause();
        // Pausar la música cuando la actividad pase a segundo plano
        Intent pauseIntent = new Intent(this, MusicService.class);
        stopService(pauseIntent);  // Detener el servicio cuando la actividad no está visible
    }


    // Detiene el servicio de música al cerrar esta Activity
    protected void onDestroy() {
        super.onDestroy();
        Intent musicIntent = new Intent(this, MusicService.class);
        stopService(musicIntent);
    }
}
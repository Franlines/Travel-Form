package com.example.proyectoandroid;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.Switch;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Preguntas3 extends AppCompatActivity {

    //Variables de almacenamiento de datos
    private Boolean spainSelected = true, mountSelected;

    //Bundle para el traspaso de datos a la siguiente activity
    private Bundle datos;

    //Componentes del Activity
    private Switch espEuSwitch;
    private ImageButton ivPlaya, ivMount, ivEsp, ivEur;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_preguntas3);

        //Datos recibidos de la anterior Activity
        Intent intent = getIntent();
        datos = intent.getExtras();

        //Asignación de Componentes
        ivPlaya = findViewById(R.id.ivPlaya);
        ivMount = findViewById(R.id.ivMount);
        ivEsp = findViewById(R.id.ivEsp);
        ivEur = findViewById(R.id.ivEuropa);
        espEuSwitch = findViewById(R.id.EspEuSwitch);

        //Listener del Switch para saber que esta siendo checkeado
        espEuSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                spainSelected = false;
                espEuSwitch.setThumbTintList(ColorStateList.valueOf(Color.parseColor("#00339A")));
                Toast.makeText(Preguntas3.this, "Europa selected", Toast.LENGTH_SHORT).show();
            } else {
                spainSelected = true;
                espEuSwitch.setThumbTintList(ColorStateList.valueOf(Color.parseColor("#AE141A")));
                Toast.makeText(Preguntas3.this, "Spain selected", Toast.LENGTH_SHORT).show();
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    //Controlador de la musica.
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


    // Metodo para controlar los ImageButtons de España - Europa
    public void elegirEuEsp(View view) {
        ImageButton button = (ImageButton) view;
        if (button == ivEsp){
            espEuSwitch.setChecked(false);
            spainSelected = true;
            espEuSwitch.setThumbTintList(ColorStateList.valueOf(Color.parseColor("#AE141A")));
            Toast.makeText(Preguntas3.this, "Spain selected", Toast.LENGTH_SHORT).show();
        }else if (button == ivEur){
            espEuSwitch.setChecked(true);
            spainSelected = false;
            espEuSwitch.setThumbTintList(ColorStateList.valueOf(Color.parseColor("#00339A")));
            Toast.makeText(Preguntas3.this, "Europa selected", Toast.LENGTH_SHORT).show();
        }
    }


    //Controlador de los ImageButtons de Playa - Montaña
    public void elegir(View view) {
        ImageButton imageButton = (ImageButton) view;
        imageButton.requestFocus();
        imageButton.setImageTintList(ColorStateList.valueOf(Color.parseColor("#5111FF00")));
        if (imageButton == ivPlaya) {
            ivMount.setImageTintList(ColorStateList.valueOf(Color.parseColor("#00FFFFFF")));
            mountSelected = false;
        } else {
            ivPlaya.setImageTintList(ColorStateList.valueOf(Color.parseColor("#00FFFFFF")));
            mountSelected = true;
        }
    }


    //Método para pasar al siguiente Activity
    public void siguiente(View view) {
        if (mountSelected != null && spainSelected != null) {
            datos.putString("Destino", (spainSelected) ? "España" : "Europa");
            datos.putString("Terreno", (mountSelected) ? "Montaña" : "Playa");
            Intent intent = new Intent(Preguntas3.this, Preguntas4.class);
            intent.putExtras(datos);
            startActivity(intent);
        } else {
            Toast.makeText(this, "Mount/beach not selected", Toast.LENGTH_SHORT).show();
        }
    }
}
package com.example.proyectoandroid;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Preguntas4 extends AppCompatActivity {

    //Variables de almacenamiento de datos
    private String tiempo, estacion;

    //Bundle para el traspaso de datos a la siguiente activity
    private Bundle datos;

    //Componentes del Activity
    private ImageView autum, winter, spring, summer;
    private SeekBar seekBar;
    private TextView tvDuracion;
    private RadioGroup duracion;
    private String duracionString = ""; //Almacena el valor que se elige en el RadioGroup

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_preguntas4);

        //Datos recibidos de la anterior Activity
        Intent intent = getIntent();
        datos = intent.getExtras();

        //Asignación de los elementos
        autum = findViewById(R.id.ivAutum);
        winter = findViewById(R.id.ivWinter);
        spring = findViewById(R.id.ivSpring);
        summer = findViewById(R.id.ivSummer);
        duracion = findViewById(R.id.DuracionRadioGroup);
        seekBar = findViewById(R.id.seekBar);
        tvDuracion = findViewById(R.id.TVDuracion);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //Listener para controlar el cambio del RadioGroup
        duracion.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                if (checkedId == R.id.dayRadio) {
                    seekBar.setMax(30);
                    duracionString = (seekBar.getProgress() == 1) ? " Día" : "Días";
                } else if (checkedId == R.id.weekRadio) {
                    duracionString = (seekBar.getProgress() == 1) ? "Semana" : " Semanas";
                    seekBar.setMax(12);
                } else if (checkedId == R.id.monthRadio) {
                    duracionString = (seekBar.getProgress() == 1) ? "Mes" : " Meses";
                    seekBar.setMax(4);
                }
            }
        });

        //Listener para controlar el cambio del SeekBar
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                tvDuracion.setText(progress + " " + duracionString);
                tiempo = tvDuracion.getText().toString();
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        });
    }

    //Métodos para controlar la música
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

    //Método para la elección de la estación del año
    public void elegir(View view) {
        ImageButton imageButton = (ImageButton) view;
        autum.setImageTintList(ColorStateList.valueOf(Color.parseColor("#00FFFFFF")));
        summer.setImageTintList(ColorStateList.valueOf(Color.parseColor("#00FFFFFF")));
        winter.setImageTintList(ColorStateList.valueOf(Color.parseColor("#00FFFFFF")));
        spring.setImageTintList(ColorStateList.valueOf(Color.parseColor("#00FFFFFF")));
        imageButton.setImageTintList(ColorStateList.valueOf(Color.parseColor("#5111FF00")));

        if (imageButton == autum) {
            estacion = "Otoño";
        } else if (imageButton == summer) {
            estacion = "Verano";
        } else if (imageButton == spring) {
            estacion = "Primavera";
        } else {
            estacion = "Invierno";
        }
    }

    //Metodo para pasar a la siguiente Activity
    public void siguiente(View view) {
        String mensaje = "";
        if (tiempo == null || tiempo.isEmpty() || duracionString.isEmpty()){
            mensaje += "Duración no establecida\n";
        }
        if (estacion == null || estacion.isEmpty()){
            mensaje += "Estación no establecida";
        }


        if (!(tiempo == null || tiempo.isEmpty()) && !(estacion == null || estacion.isEmpty()) && !duracionString.isEmpty()) {
            datos.putString("Estación", estacion);
            datos.putString("Duración", tiempo);
            Intent intent = new Intent(Preguntas4.this, Preguntas5.class);
            intent.putExtras(datos);
            startActivity(intent);
        } else {
            Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show();
        }
    }
}
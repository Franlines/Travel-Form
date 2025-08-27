package com.example.proyectoandroid;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Preguntas5 extends AppCompatActivity {

    //Variables de almacenamiento de datos
    private String numeroPersonas;
    private String vehiculo;
    private Boolean conVehiculo = false;

    //Bundle para el traspaso de datos a la siguiente activity
    private Bundle datos;

    //Componentes del Activity
    private SeekBar seekBar;
    private TextView tvPerson;
    private CheckBox cbSpinner;
    private Spinner spinner;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_preguntas5);

        //Datos recibidos de la anterior Activity
        Intent intent = getIntent();
        datos = intent.getExtras();

        //Asignación de los Componentes.
        seekBar = findViewById(R.id.seekBarPersonas);
        tvPerson = findViewById(R.id.tvPerson);
        cbSpinner = findViewById(R.id.cbSpinner);
        spinner = findViewById(R.id.spVehiculos);

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.Vehiculos_spinner, android.R.layout.simple_list_item_1);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);

        //Listener para controlar el cambio del Spinner
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                vehiculo = parent.getItemAtPosition(position).toString();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // No hacer nada en este caso
            }
        });


        //Listiener para controlar el cambio del CheckBox
        cbSpinner.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                spinner.setVisibility(View.VISIBLE);
                conVehiculo = true;
            } else {
                spinner.setVisibility(View.GONE);
                conVehiculo = false;
            }
        });

        //Listener para controlar el cambio del SeekBar
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                String personas = (progress == 1) ? " persona" : " personas";
                tvPerson.setText(progress + personas );
                numeroPersonas = tvPerson.getText().toString();
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
                // No es necesario implementar este método en este caso
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
                // No es necesario implementar este método en este caso
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);

            return insets;
        });
    }

    //Método para controlar la música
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

    //Metodo para pasar a la siguiente Activity
    public void siguiente(View view) {
        if (numeroPersonas != null) {
            datos.putString("Numero Personas", numeroPersonas);
            datos.putString("Vehiculo", (conVehiculo) ? vehiculo : "No requerido");

            Intent intent = new Intent(Preguntas5.this, Resumen.class);
            intent.putExtras(datos);
            startActivity(intent);
        }else{
            Toast.makeText(this, "Número de personas no introducido.", Toast.LENGTH_SHORT).show();
        }
    }
}

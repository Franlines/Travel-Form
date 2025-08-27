package com.example.proyectoandroid;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Preguntas2 extends AppCompatActivity {

    //Variables de almacenamiento de datos.
    private int min,max;

    //Bundle para el traspaso de datos a la siguiente activity
    private Bundle datos;

    //Componentes del Activity
    private ImageView ivRural, ivUrbano;
    private Boolean isUrbano;
    private EditText etMin, etMax ;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_preguntas2);

        //Recopilación de los datos de la anterior Activity
        Intent intent = getIntent();
        datos = intent.getExtras();

        // Asignación de Componentes
        ivRural = findViewById(R.id.ivRural);
        ivUrbano = findViewById(R.id.ivUrbano);
        etMin = findViewById(R.id.etMin);
        etMax = findViewById(R.id.etMax);

        //Listener para controlar la salida del foco de los EditText del presupuesto para que
        // en caso de poner los valores al reves, reordenarlos.
        etMin.setOnFocusChangeListener((view, hasFocus) -> {
            if (!hasFocus) {
                String minValue = etMin.getText().toString();
                String maxValue = etMax.getText().toString();

                if (!minValue.isEmpty() && !maxValue.isEmpty()) {
                    int min = Integer.parseInt(minValue);
                    int max = Integer.parseInt(maxValue);

                    if (min > max) {
                        etMin.setText(String.valueOf(max));
                        etMax.setText(String.valueOf(min));
                    }
                }
            }
        });

        etMax.setOnFocusChangeListener((view, hasFocus) -> {
            if (!hasFocus) {
                String minValue = etMin.getText().toString();
                String maxValue = etMax.getText().toString();

                if (!minValue.isEmpty() && !maxValue.isEmpty()) {
                    min = Integer.parseInt(minValue);
                    max = Integer.parseInt(maxValue);

                    if (max < min) {
                        etMax.setText(String.valueOf(min));
                        etMin.setText(String.valueOf(max));
                    }
                }
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    //Controladores de la música
    @Override
    protected void onResume() {
        super.onResume();
        Intent resumeIntent = new Intent(this, MusicService.class);
        startService(resumeIntent);
    }

    @Override
    protected void onPause() {
        super.onPause();
        Intent pauseIntent = new Intent(this, MusicService.class);
        stopService(pauseIntent);
    }


    //Contolador de los ImageButtons Rural / Urbano
    public void elegir(View view) {
        ImageButton imageButton = (ImageButton) view;

        //Obtengo el foco para que funcione el min/max
        imageButton.requestFocus();
        etMin.clearFocus();
        etMax.clearFocus();

        //Cambio el color de fondo de las imagener y le doy un valor al boolean
        imageButton.setImageTintList(ColorStateList.valueOf(Color.parseColor("#5111FF00")));
        if (imageButton == ivRural){
            ivUrbano.setImageTintList(ColorStateList.valueOf(Color.parseColor("#00FFFFFF")));
            isUrbano = false;
        } else {
            ivRural.setImageTintList(ColorStateList.valueOf(Color.parseColor("#00FFFFFF")));
            isUrbano = true;
        }
    }


    //Método para controlar pasar de página
    public void siguiente(View view) {
        String mensajeAlerta = "";

        //Comprobamos que el presupuesto no esté vacio.
        if (etMin.getText().toString().isEmpty() || etMax.getText().toString().isEmpty()){
            mensajeAlerta += "Min/Max not Found. ";
        }

        //Comprobamos que el boolean isUrbano esté asignado.
        if (isUrbano == null){
            mensajeAlerta = "Urban/Village not selected. ";
        }

        //Comprobamos que este todo.
        if (isUrbano != null && !etMin.getText().toString().isEmpty() && !etMax.getText().toString().isEmpty()) {
            Intent intent = new Intent(Preguntas2.this, Preguntas3.class);
            min = Integer.parseInt(etMin.getText().toString());
            max = Integer.parseInt(etMax.getText().toString());
            if (min > max){
                int temp = min;
                min = max;
                max = temp;
            }
            datos.putInt("Presupuesto Minimo", min);
            datos.putInt("Presupuesto Maximo", max);
            datos.putString("Urbano_Rural", (isUrbano) ? "Urbano" : "Rural");
            intent.putExtras(datos);
            startActivity(intent);
        }else {
            Toast.makeText(this, mensajeAlerta, Toast.LENGTH_SHORT).show();
        }
    }
}
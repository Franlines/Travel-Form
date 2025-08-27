package com.example.proyectoandroid;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Preguntas1 extends AppCompatActivity {

    //Variables de almacenamiento de datos.
    private String name = "";
    private String email = "";

    //Componentes del Activity
    private EditText textName, textEmail;

    //Servicio de la música.
    private Intent musicIntent;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_preguntas1);

        //Asignación de Componentes
        textName = findViewById(R.id.etName);
        textEmail = findViewById(R.id.etEmail);

        //Inicialización de la música
        musicIntent = new Intent(this, MusicService.class);
        startService(musicIntent);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    //Metodos para el control de la música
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


    //Método para el controlar pasar de página.
    public void siguiente(View view) {
        String mensajeAlerta = "";

        //Configuramos el Toast que salga en caso de faltar algún dato.
        //EMAIL
        if (textEmail.getText() == null || textEmail.getText().toString().isEmpty()) {
            mensajeAlerta += "Email not found\n";
        } else if (!textEmail.getText().toString().contains("@")) {
            mensajeAlerta += "Wrong email format.\n";
        } else {
            email = textEmail.getText().toString();
        }

        //NOMBRE
        if (textName.getText() == null || textName.getText().toString().isEmpty()) {
            mensajeAlerta += "Name not found.\n";
        } else {
            name = textName.getText().toString();
        }

        //Comprobamos que no falta nada
        if (!(email.isEmpty() || name.isEmpty())) {
            //Creamos un Bundle para pasarlo a traves de las distintas activities.
            //Funciona de forma similar a los diccionarios con clave : valor
            Bundle datos = new Bundle();
            datos.putString("Nombre", name);
            datos.putString("Email", email);

            //Pasamos a la siguiente página pasandole el Bundle
            Intent intent = new Intent(Preguntas1.this, Preguntas2.class);
            intent.putExtras(datos);
            startActivity(intent);
        } else {
            //Lanzamos el Toast para avisar de que falta algún dato
            Toast.makeText(this, mensajeAlerta, Toast.LENGTH_LONG).show();
            mensajeAlerta = ""; //Limpiamos el mensaje de alerta para que se sobrescriba.
        }
    }

}
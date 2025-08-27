package com.example.proyectoandroid;

import android.app.Service;
import android.content.Intent;
import android.content.SharedPreferences;
import android.media.MediaPlayer;
import android.os.IBinder;
import androidx.annotation.Nullable;

public class MusicService extends Service {
    private MediaPlayer mediaPlayer;
    private int seg = 0;

    @Override
    public void onCreate() {
        super.onCreate();
        // Usamos un SharedPreferences para poder recuperar el segundo en el que se cerró el ultimo Service
        SharedPreferences preferences = getSharedPreferences("MusicPreferences", MODE_PRIVATE);
        seg = preferences.getInt("currentPosition", 0); // Seg = posicion actual o 0 en caso de no existir una posicion actual

        //Iniciamos la canción
        mediaPlayer = MediaPlayer.create(this, R.raw.music);
        mediaPlayer.setLooping(true);
        mediaPlayer.seekTo(seg);
    }

    //Al salir de la app necesitamos pausar la canción
    @Override
    public void onDestroy() {
        // Guardamos la posición actual en seg y detenemos la canción.
        if (mediaPlayer.isPlaying()) {
            seg = mediaPlayer.getCurrentPosition();
            mediaPlayer.stop();
        }

        // Guardardamos la posición en SharedPreferences para que cuando pasemos entre activities lo
        // escuchemos en el mismo momento.
        SharedPreferences preferences = getSharedPreferences("MusicPreferences", MODE_PRIVATE);
        SharedPreferences.Editor editor = preferences.edit();
        editor.putInt("currentPosition", seg);
        editor.apply();
        mediaPlayer.release();
        super.onDestroy();
    }

    //Metodo para cuando al salir de la app volvemos a entrar.
    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (!mediaPlayer.isPlaying()) {
            mediaPlayer.start();
        }
        return START_STICKY;
    }

    //Metodo obligado de Service
    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}

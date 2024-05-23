package es.selambel.tiertweak.model.service.mediaPlayer;

import android.content.Context;
import android.widget.Toast;

import java.io.IOException;

public class MusicPlayer {
    private static MusicPlayer instance = null;
    private static Context context;
    private static android.media.MediaPlayer mpMusic;
    private static int resourceId;

    private MusicPlayer(Context newContext, int newResourceId) {
        context = newContext;
        resourceId = newResourceId;
        mpMusic = android.media.MediaPlayer.create(context, newResourceId);
    }

    public static MusicPlayer getInstance(Context newContext, int newResourceId) {
        if (instance == null) {
            instance = new MusicPlayer(newContext, newResourceId);
        }
        return instance;
    }

    //region MUSIC METHODS
    public void stopMusic() {
        if(mpMusic.isPlaying()) {
            mpMusic.stop();
            try {
                mpMusic.prepare();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        } else {
            Toast.makeText(context, "Ya está parado", Toast.LENGTH_SHORT).show();
        }
    }

    public void pauseMusic() {
        if(mpMusic.isPlaying()) {
            mpMusic.pause();
            Toast.makeText(context, "Lo has pausado", Toast.LENGTH_SHORT).show();

        } else {
            Toast.makeText(context, "Ya está pausado", Toast.LENGTH_SHORT).show();
        }
    }

    public void playMusic() {
        if(!mpMusic.isPlaying()) {
            mpMusic.start();
            Toast.makeText(context, "Reproduciendo", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(context, "Ya se está reproduciendo", Toast.LENGTH_SHORT).show();

        }
    }
    //endregion
}
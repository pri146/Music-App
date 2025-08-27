package com.view.musicapp;

import android.annotation.SuppressLint;
import android.media.MediaPlayer;
import android.os.Bundle;

import android.widget.ImageButton;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    MediaPlayer mediaPlayer;
     ImageButton btnPlay, btnPause, btnNext, btnPrev;

    int[] songs = {R.raw.song_1,};
    int currentIndex = 0;

    @SuppressLint("WrongViewCast")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnPlay = findViewById(R.id.btnPlay);
        btnPause = findViewById(R.id.btnPause);
        btnNext = findViewById(R.id.btnNext);
        btnPrev = findViewById(R.id.btnPrev);

        MediaPlayer mediaPlayer = MediaPlayer.create(this, R.raw.song_1);

        btnPlay.setOnClickListener(v -> {
            if (!mediaPlayer.isPlaying()) {
                mediaPlayer.start();
            }
        });

        btnPause.setOnClickListener(v -> {
            if (mediaPlayer.isPlaying()) {
                mediaPlayer.pause();
            }
        });

        btnNext.setOnClickListener(v -> {
            playNextSong();
        });

        btnPrev.setOnClickListener(v -> {
            playPrevSong();
        });
    }

    private void playNextSong() {
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.release();
        }
        currentIndex = (currentIndex + 1) % songs.length;
        mediaPlayer = MediaPlayer.create(this, songs[currentIndex]);
        mediaPlayer.start();
    }

    private void playPrevSong() {
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.release();
        }
        currentIndex = (currentIndex - 1 + songs.length) % songs.length;
        mediaPlayer = MediaPlayer.create(this, songs[currentIndex]);
        mediaPlayer.start();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
}

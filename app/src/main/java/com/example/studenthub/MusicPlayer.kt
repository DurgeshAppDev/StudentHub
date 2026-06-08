package com.example.studenthub

import android.media.MediaPlayer
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MusicPlayer : AppCompatActivity() {
    private lateinit var playbtn: Button
    private lateinit var pausebtn: Button
    private lateinit var mediaPlayer: MediaPlayer

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_music_player)

        playbtn = findViewById(R.id.playbtn)
        pausebtn = findViewById(R.id.pausebtn)
        mediaPlayer = MediaPlayer.create(this, R.raw.song)

        playbtn.setOnClickListener {
            mediaPlayer.start()
        }

        pausebtn.setOnClickListener {
            if (mediaPlayer.isPlaying) {
                mediaPlayer.pause()
            }
        }
    }
}
package com.example.studenthub

import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.MediaController
import android.widget.VideoView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class videos : AppCompatActivity() {
    lateinit var videoview: VideoView
    lateinit var pausebtn: Button
    lateinit var stopbtn: Button
    lateinit var playbtn: Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_videos)

        videoview= findViewById(R.id.videoview)
        pausebtn= findViewById(R.id.pausebtn)
        stopbtn= findViewById(R.id.stopbtn)
        playbtn= findViewById(R.id.playbtn)
        val uri = Uri.parse("android.resource://$packageName/${R.raw.chirkut}")

        val mediaController = MediaController(this)
        mediaController.setAnchorView(videoview)

        videoview.setMediaController(mediaController)
        videoview.setVideoURI(uri)

        videoview.start()
        pausebtn.setOnClickListener {
            if(videoview.isPlaying){
                videoview.pause()
            }
        }
        stopbtn.setOnClickListener {
            if(videoview.isPlaying){
                videoview.pause()
            }
            videoview.seekTo(0)
        }
        playbtn.setOnClickListener {
            videoview.start()
        }

    }
}
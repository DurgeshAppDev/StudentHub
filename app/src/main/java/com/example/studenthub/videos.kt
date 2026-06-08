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
    lateinit var videoview1: VideoView
    lateinit var pausebtn1: Button
    lateinit var stopbtn1: Button
    lateinit var playbtn1: Button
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

        // Second video

        videoview1= findViewById<VideoView>(R.id.videoview1)
        pausebtn1= findViewById<Button>(R.id.pausebtn1)
        stopbtn1= findViewById<Button>(R.id.stopbtn1)
        playbtn1= findViewById<Button>(R.id.playbtn1)
        val uri1 = Uri.parse("android.resource://$packageName/${R.raw.roadmap}")

        val medialControler1 = MediaController(this)
        medialControler1.setAnchorView(videoview1)

        videoview1.setMediaController(medialControler1)
        videoview1.setVideoURI(uri1)

        pausebtn1.setOnClickListener {
            if (videoview1.isPlaying) {
                videoview1.pause()
            }
        }
        stopbtn1.setOnClickListener {
            if (videoview1.isPlaying) {
                videoview1.pause()
            }
            videoview1.seekTo(0)
        }
        playbtn1.setOnClickListener {
            videoview1.start()
        }

    }
}
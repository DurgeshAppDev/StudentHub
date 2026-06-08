package com.example.studenthub

import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.Locale

class MyChatActivity : AppCompatActivity(),TextToSpeech.OnInitListener {
    lateinit var e1: EditText
    lateinit var b1: Button
    lateinit var s1: String

    lateinit var textToSpeech: TextToSpeech
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_my_chat)
        e1 = findViewById(R.id.edittext)
        b1 = findViewById(R.id.button)
        textToSpeech = TextToSpeech(this, this)
        b1.setOnClickListener {
            s1 = e1.text.toString()
            textToSpeech.speak(s1, TextToSpeech.QUEUE_FLUSH, null)
        }

    }

    override fun onInit(status: Int) {
        textToSpeech.setSpeechRate(0.8f)
        textToSpeech.setLanguage(Locale.ENGLISH)
    }
}
package com.example.studenthub

import android.content.Intent
import android.os.Bundle
import android.widget.GridView
import androidx.appcompat.app.AppCompatActivity


class HomePage : AppCompatActivity() {

    lateinit var gridView: GridView
    lateinit var list: ArrayList<News>
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home_page)

        gridView = findViewById(R.id.homeGridView)
        list = ArrayList()

        list.add(
            News(R.drawable.profile,"profile")
        )
        list.add(
            News(R.drawable.book,"Courses")
        )
        list.add(
            News(R.drawable.notes,"Notes")
        )
        list.add(
            News(R.drawable.music,"Music")
        )
        list.add(
            News(R.drawable.video,"Videos")
        )
        list.add(
            News(R.drawable.chat,"Chat")
        )
        list.add(
            News(R.drawable.settings,"Settings")
        )
        list.add(
            News(R.drawable.about,"About us ")
        )
        list.add(
            News(R.drawable.logout,"Logout")
        )

        val adapter = Adapter(this, list)
        gridView.adapter = adapter

        gridView.setOnItemClickListener {parent,view, position, id ->
            when(position){
                0 ->{ startActivity(Intent(this, Profile::class.java)) }
                1 ->{ startActivity(Intent(this, Courses::class.java)) }
                2 ->{ startActivity(Intent(this, notes::class.java)) }
                3 ->{ startActivity(Intent(this, MusicPlayer::class.java)) }
                4 ->{ startActivity(Intent(this, videos::class.java)) }
                5 ->{ startActivity(Intent(this,MyChatActivity::class.java)) }
                6 ->{ startActivity(Intent(this, Settings::class.java)) }
                7 ->{ startActivity(Intent(this, About::class.java)) }
                8 ->{ startActivity(Intent(this, LoginScreen::class.java)) }

            }
        }
    }
}
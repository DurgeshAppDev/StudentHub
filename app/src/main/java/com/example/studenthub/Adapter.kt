package com.example.studenthub

import android.R.attr.title
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView

class Adapter(
    private val context: Context,
    private val list: ArrayList<News>) : BaseAdapter()
{
    override fun getCount(): Int {
        return list.size
    }

    override fun getItem(position: Int): Any {
        return list[position]
    }

    override fun getItemId(position: Int): Long {
        return position.toLong()
    }

    override fun getView(position: Int,
                         convertView: View?,
                         parent: ViewGroup?)
    : View {
        val view= LayoutInflater.from(context).inflate(R.layout.homescreengrid, parent, false)

        val news = list[position]
        val img =view.findViewById<ImageView>(R.id.gridimage)
        val title = view.findViewById<TextView>(R.id.gridtext)



        img.setImageResource(news.image)
        title.text = news.title

        return view
    }
}
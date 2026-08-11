package com.app.contactapp.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.TextView
import com.app.contactapp.model.Contact
import com.app.contactapp.R


class ContactAdapter(val context: Context, val contacts : ArrayList<Contact>) : BaseAdapter() {

    override fun getCount(): Int = contacts.size

    override fun getItem(p0: Int): Any? {
        return null
    }

    override fun getItemId(p0: Int): Long = 0L


    override fun getView(position: Int, p1: View?, p2: ViewGroup?): View? {
        val view : View = LayoutInflater.from(context).inflate(R.layout.component_contact_card, null)

        view.apply {
            val name = findViewById<TextView>(R.id.textname)
            name.text = contacts[position].name
            val number = findViewById<TextView>(R.id.textnumber)
            number.text = contacts[position].contact
        }

        return view
    }

}
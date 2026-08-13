package com.app.contactapp.activity

import android.app.Dialog
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.app.contactapp.R
import com.app.contactapp.adapter.ContactAdapter
import com.app.contactapp.model.Contact
import java.util.ArrayList

class ContactApplication : AppCompatActivity() {
    private lateinit var contactData: ArrayList<Contact>
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_contact_application)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        contactData = ArrayList<Contact>().apply {
            add(Contact("Mahi 0", "+91 983872878734"))
            add(Contact("Mahi 1", "+91 983872878734"))
            add(Contact("Mahi 2", "+91 983872878734"))
            add(Contact("Mahi 3", "+91 983872878734"))
            add(Contact("Mahi 4", "+91 983872878734"))
            add(Contact("Mahi 5", "+91 983872878734"))
        };

        val btnAddContact = findViewById<Button>(R.id.btn_add_contact)

        val adapter = ContactAdapter(this@ContactApplication, contactData)

        val contactList = findViewById<ListView>(R.id.contact_list)
        contactList.adapter = adapter
        val dialog = addContactDialog { adapter.notifyDataSetChanged() }
        btnAddContact.setOnClickListener {
//            addContactDialog(adapterAction = {
////                adapter.notifyDataSetChanged() // restart whole adpater
//            }).show()
            dialog.show()
        }
    }

    private fun addContactDialog(adapterAction : (()->Unit) ): Dialog {
        return Dialog(this@ContactApplication).apply {
            setContentView(layoutInflater.inflate(R.layout.component_contact_input_dialog, null))

            val edtName: EditText = findViewById(R.id.contact_name)
            val edtNumber: EditText = findViewById(R.id.contact_number)
            val btnSave: Button = findViewById(R.id.btn_save)
            val btnCancel: Button = findViewById(R.id.btn_cancel)

            btnSave.setOnClickListener {
                val name = edtName.text.toString()
                val contact = edtNumber.text.toString()

                if(name.isEmpty() || contact.isEmpty() || contact.length < 10){
                    Toast.makeText(this@ContactApplication, "Fill complete value", Toast.LENGTH_SHORT).show()
                    dismiss()
                    return@setOnClickListener
                }

                contactData.add(Contact(name= name, contact = contact))

                dismiss()
                adapterAction.invoke()
            }


            btnCancel.setOnClickListener {
                dismiss()
            }
        }
    }
}
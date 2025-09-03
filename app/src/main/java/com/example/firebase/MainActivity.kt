package com.example.firebase

import android.annotation.SuppressLint
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class MainActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    lateinit var database:DatabaseReference
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val sign=findViewById<Button>(R.id.button)
        val etname=findViewById<EditText>(R.id.editTextname)
        val etemail=findViewById<EditText>(R.id.editTextemail)
        val etpass=findViewById<EditText>(R.id.editTextpass)
        val etid=findViewById<EditText>(R.id.editTextid)
        database=FirebaseDatabase.getInstance().getReference("Users")
        sign.setOnClickListener {
            val name=etname.text.toString()
            val mail=etemail.text.toString()
            val pass=etpass.text.toString()
            val id=etid.text.toString()
     val user=User(name,mail,pass,id)
    database.child(id).setValue(user).addOnSuccessListener {
        Toast.makeText(this,"User registered",Toast.LENGTH_SHORT).show()
    }.addOnFailureListener {
        Toast.makeText(this,"User registration Unsuccessfull",Toast.LENGTH_SHORT).show()
    }


        }

   val so=findViewById<TextView>(R.id.tvsign)
        so.setOnClickListener{
            val intent= Intent(this,signin::class.java)
            startActivity(intent)

        }
    }
}
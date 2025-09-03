package com.example.firebase

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class signin : AppCompatActivity() {
    companion object{
        const val KEY1="com.example.firebase.signin.mail"
        const val KEY2="com.example.firebase.signin.name"
        const val KEY3="com.example.firebase.signin.id"

    }
    private lateinit var databasereference:DatabaseReference
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_signin)

        val signin=findViewById<Button>(R.id.button)
        val username=findViewById<EditText>(R.id.editTextid)
        signin.setOnClickListener {
            var uniqueid=username.text.toString()
            if(uniqueid.isNotEmpty())
            {
                readdata(uniqueid)
            }
            else
            {
                Toast.makeText(this,"Enter unique id",Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun readdata(uniqueid: String) {

        databasereference=FirebaseDatabase.getInstance().getReference("Users")
        databasereference.child(uniqueid).get().addOnSuccessListener {
     if(it.exists())
     {
         val name=it.child("name").value
         val email=it.child("email").value
         val id=it.child( "id").value
         val intentwelcome= Intent(this,Welcome::class.java)

         intentwelcome.putExtra(KEY2,name.toString())
         intentwelcome.putExtra(KEY1,email.toString())
         intentwelcome.putExtra(KEY3,id.toString())
         startActivity(intentwelcome)
     }
            else
     {
         Toast.makeText(this,"user registartion failed",Toast.LENGTH_SHORT).show()
     }
        }.addOnFailureListener{
            Toast.makeText(this,"Failed",Toast.LENGTH_SHORT).show()

        }

    }
}
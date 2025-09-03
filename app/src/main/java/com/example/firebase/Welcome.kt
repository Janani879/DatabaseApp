package com.example.firebase

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView

class Welcome : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_welcome)

        val name=intent.getStringExtra(signin.KEY2)
        val id=intent.getStringExtra(signin.KEY3)
        val mail=intent.getStringExtra(signin.KEY1)

        val name1=findViewById<TextView>(R.id.textView5)
        val  email1=findViewById<TextView>(R.id.button3)
        val id1=findViewById<TextView>(R.id.button2)
        name1.text="Welcome $name"
        id1.text="Unique id $id"
        email1.text="Email $mail"





    }
}
package com.example.nicestart2

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity

class Signup : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_signup)
    }

    fun openLogin(v: View){
        val intent = Intent(this@Signup, Login::class.java)
        startActivity(intent)
    }
    fun openMain(v: View){
        val intent = Intent(this@Signup, Login::class.java)
        startActivity(intent)
    }
}

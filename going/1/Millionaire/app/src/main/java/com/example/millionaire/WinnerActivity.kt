package com.example.millionaire

import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView

class WinnerActivity : AppCompatActivity() {
    private lateinit var btnClose: Button
    private lateinit var tvWinValue: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_winner)
        btnClose = findViewById(R.id.btnClose)
        btnClose.setOnClickListener {
            finish()

            val cash = intent.getIntExtra("cash", 0)
            tvWinValue.text = cash.toString()

        }
    }


    private val tag = this.javaClass.simpleName

    override fun onStart() {
        super.onStart()
        Log.d(tag, "_OnStart")
    }
    override fun onResume() {
        super.onResume()
        Log.d(tag, "_OnResume")
    }
    override fun onRestart(){
        super.onRestart()
        Log.d(tag, "OnRestart")
    }
    override fun onPause(){
        super.onPause()
        Log.d(tag, "OnPause")
    }
    override fun onStop(){
        super.onStop()
        Log.d(tag, "OnStop")
    }
    override fun onDestroy(){
        super.onDestroy()
        Log.d(tag, "OnDestroy")
    }

}

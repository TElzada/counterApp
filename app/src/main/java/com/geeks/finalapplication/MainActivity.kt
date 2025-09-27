package com.geeks.finalapplication

import com.geeks.finalapplication.data.local.CounterPrefs
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

class MainActivity : AppCompatActivity() {

    private lateinit var tvCounter: TextView
    private lateinit var btnIncrement: Button
    private lateinit var counterPrefs: CounterPrefs
    private var counter = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvCounter = findViewById(R.id.tvCounter)
        btnIncrement = findViewById(R.id.btnIncrement)
        counterPrefs = CounterPrefs(this)

        counter = counterPrefs.getCounter()
        tvCounter.text = counter.toString()

        btnIncrement.setOnClickListener {
            counter++
            tvCounter.text = counter.toString()
            counterPrefs.saveCounter(counter)
        }
    }
}

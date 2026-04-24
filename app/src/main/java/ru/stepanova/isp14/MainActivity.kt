package ru.stepanova.isp14

import android.app.Activity
import android.os.Bundle

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val myDrawView = MyDrawView(this)
        setContentView(myDrawView)
    }
}
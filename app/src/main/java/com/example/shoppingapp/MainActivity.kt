
package com.example.shoppingapp

import android.app.Activity
import android.os.Bundle
import android.widget.TextView
import android.view.View


class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val textView = TextView(this).apply {
            text = "ShoppingApp"
            textSize = 24f
            gravity = android.view.Gravity.CENTER
        }

        setContentView(textView)

        textView.setOnApplyWindowInsetsListener { view, insets ->
            val systemBars = insets.getInsets(
                android.view.WindowInsets.Type.systemBars()
            )

            view.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )

            insets
        }

    }
}


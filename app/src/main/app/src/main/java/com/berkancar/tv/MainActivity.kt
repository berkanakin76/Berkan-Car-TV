
package com.berkancar.tv

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        try {
            val layout = LinearLayout(this)
            layout.orientation = LinearLayout.VERTICAL
            layout.gravity = Gravity.CENTER
            layout.setPadding(30, 30, 30, 30)
            layout.setBackgroundColor(Color.rgb(16, 16, 20))

            val title = TextView(this)
            title.text = "BERKAN CAR TV"
            title.textSize = 30f
            title.setTextColor(Color.RED)
            title.gravity = Gravity.CENTER

            val subtitle = TextView(this)
            subtitle.text = "Uygulama başarıyla açıldı!"
            subtitle.textSize = 18f
            subtitle.setTextColor(Color.WHITE)
            subtitle.gravity = Gravity.CENTER

            layout.addView(title)
            layout.addView(subtitle)
            setContentView(layout)

        } catch (e: Exception) {
            val error = TextView(this)
            error.text = "HATA:\n${e.javaClass.name}\n${e.message}"
            error.textSize = 16f
            error.setTextColor(Color.RED)
            setContentView(error)
        }
    }
}

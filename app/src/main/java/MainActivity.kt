
package com.oxide.assistant

import android.app.Activity
import android.app.ActivityManager
import android.content.Context
import android.os.Bundle
import android.os.PowerManager
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Button

class MainActivity : Activity() {

    private lateinit var info: TextView
    private lateinit var powerManager: PowerManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        powerManager = getSystemService(
            Context.POWER_SERVICE
        ) as PowerManager

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(24, 30, 24, 30)
            setBackgroundColor(Color.rgb(12, 16, 25))
        }

        fun addText(text: String, size: Float, color: Int) {
            val view = TextView(this).apply {
                this.text = text
                textSize = size
                setTextColor(color)
                gravity = Gravity.CENTER
                setPadding(8, 14, 8, 14)
            }
            layout.addView(view)
        }

        addText("OXIDE STABLE FPS", 28f, Color.CYAN)
        addText("PERFORMANCE MONITOR", 14f, Color.LTGRAY)

        info = TextView(this).apply {
            textSize = 17f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(10, 30, 10, 30)
        }
        layout.addView(info)

        val button = Button(this).apply {
            text = "ОБНОВИТЬ ПОКАЗАТЕЛИ"
            setOnClickListener { updateInfo() }
        }
        layout.addView(button)

        val gameButton = Button(this).apply {
            text = "ЗАПУСТИТЬ OXIDE"
            setOnClickListener {
                val intent = packageManager
                    .getLaunchIntentForPackage(
                        "com.catsbit.oxidesurvivalisland"
                    )
                if (intent != null) {
                    startActivity(intent)
                } else {
                    info.text = "Игра не найдена. Запусти её вручную."
                }
            }
        }
        layout.addView(gameButton)

        addText(
            "No Root • Android 14 • Stable Performance",
            12f,
            Color.GRAY
        )

        setContentView(layout)
        updateInfo()
    }

    private fun updateInfo() {
        val manager = getSystemService(
            Context.ACTIVITY_SERVICE
        ) as ActivityManager

        val memory = ActivityManager.MemoryInfo()
        manager.getMemoryInfo(memory)

        val used = memory.totalMem - memory.availMem
        val total = memory.totalMem

        val thermal = if (android.os.Build.VERSION.SDK_INT >= 29) {
            when (powerManager.currentThermalStatus) {
                0 -> "Нормальная"
                1 -> "Небольшой нагрев"
                2 -> "Умеренный нагрев"
                3 -> "Сильный нагрев"
                4 -> "Критический"
                else -> "Опасный"
            }
        } else {
            "Недоступно"
        }

        info.text = """
            OXIDE DEVICE STATUS

            RAM: ${used / 1024 / 1024} MB
            Всего RAM: ${total / 1024 / 1024} MB

            Температурная нагрузка:
            $thermal

            Режим энергосбережения:
            ${if (powerManager.isPowerSaveMode) "Включён" else "Выключен"}

            Состояние: МОНИТОРИНГ
        """.trimIndent()
    }
}




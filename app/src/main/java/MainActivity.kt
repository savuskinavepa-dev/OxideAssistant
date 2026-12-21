
package com.oxide.assistant

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    private val bg = Color.rgb(17, 20, 27)
    private val green = Color.rgb(35, 190, 115)
    private val white = Color.WHITE

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(22, 28, 22, 22)
            setBackgroundColor(bg)
        }

        fun text(value: String, size: Float, color: Int = white) {
            root.addView(TextView(this).apply {
                text = value
                textSize = size
                setTextColor(color)
                setPadding(0, 12, 0, 12)
            })
        }

        fun button(value: String, action: () -> Unit) {
            root.addView(Button(this).apply {
                text = value
                setOnClickListener { action() }
            })
        }

        fun option(name: String, description: String) {
            val item = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(12, 8, 12, 8)
                background = GradientDrawable().apply {
                    setColor(Color.rgb(31, 37, 47))
                    cornerRadius = 18f
                }
            }

            item.addView(TextView(this).apply {
                text = name
                textSize = 17f
                setTextColor(white)
            })

            item.addView(TextView(this).apply {
                text = description
                textSize = 12f
                setTextColor(Color.LTGRAY)
            })

            item.addView(Switch(this).apply {
                text = "Включить"
                setTextColor(white)
            })

            val params = LinearLayout.LayoutParams(
                -1, -2
            ).apply {
                setMargins(0, 7, 0, 7)
            }

            root.addView(item, params)
        }

        text("OXIDE ASSISTANT", 27f, green)
        text("SURVIVAL ISLAND • VERSION 2.0", 13f)

        button("ЗАПУСТИТЬ ИГРУ") {
            Toast.makeText(
                this,
                "Кнопка запуска готова. Требуется настройка подключения к игре.",
                Toast.LENGTH_LONG
            ).show()
        }

        text("PLAYER ESP", 20f, green)

        option("WH — игроки", "Настройка отображения игроков")
        option("ESP — расстояние", "Настройка отображения дистанции")

        text("RESOURCE ESP", 20f, green)

        option("Сера", "Отображение ресурса")
        option("Металл", "Отображение ресурса")
        option("Камень", "Отображение ресурса")

        text("AIM SETTINGS", 20f, green)

        option("Помощь при прицеливании",
            "Настройки для собственной тестовой среды")

        text("EXTRA", 20f, green)

        option("Донат", "Раздел информации о платном контенте")

        text("OXIDE ASSISTANT 2.0", 12f, green)

        setContentView(ScrollView(this).apply {
            addView(root)
        })
    }
}

}

package ru.stepanova.isp14

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.view.View

class MyDrawView(context: Context) : View(context) {

    private val paint = Paint()

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val width = canvas.width.toFloat()
        val height = canvas.height.toFloat()

        // Фон — ночное небо
        paint.style = Paint.Style.FILL
        paint.color = Color.rgb(25, 25, 112)
        canvas.drawPaint(paint)

        // Луна
        paint.color = Color.WHITE
        paint.isAntiAlias = true
        canvas.drawCircle(width - 150f, 150f, 70f, paint)

        // Звёзды
        paint.color = Color.YELLOW
        canvas.drawCircle(100f, 100f, 5f, paint)
        canvas.drawCircle(300f, 50f, 3f, paint)
        canvas.drawCircle(600f, 180f, 6f, paint)
        canvas.drawCircle(800f, 80f, 4f, paint)

        // Дом
        paint.color = Color.rgb(139, 69, 19)
        canvas.drawRect(150f, height - 400f, 550f, height - 100f, paint)

        // Окна
        paint.color = Color.YELLOW
        canvas.drawRect(180f, height - 350f, 230f, height - 300f, paint)
        canvas.drawRect(260f, height - 350f, 310f, height - 300f, paint)
        canvas.drawRect(340f, height - 350f, 390f, height - 300f, paint)
        canvas.drawRect(260f, height - 250f, 310f, height - 200f, paint)
        canvas.drawRect(180f, height - 250f, 230f, height - 200f, paint)

        // Крыша дома (треугольник не нарисовать простым методом, поэтому используем Path или просто текст)
        // Вместо треугольника напишем "Дом"
        paint.color = Color.WHITE
        paint.textSize = 30f
        canvas.drawText("Дом", 330f, height - 410f, paint)

        // Дорога
        paint.color = Color.DKGRAY
        canvas.drawRect(0f, height - 100f, width, height, paint)

        // Разметка на дороге
        paint.color = Color.WHITE
        var i = 0f
        while (i < width) {
            canvas.drawRect(i, height - 50f, i + 40f, height - 45f, paint)
            i += 80f
        }

        // Название сюжета
        paint.textSize = 50f
        paint.isFakeBoldText = true
        paint.color = Color.WHITE
        canvas.drawText("Ночной город", 50f, height - 150f, paint)
    }
}
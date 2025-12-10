package com.atifs.magenticfield.science

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.AttributeSet
import android.view.View
import java.util.*

class MagnetGraphView @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null
) : View(context, attrs) {

    private val maxPoints = 240

    // Separate lists for X, Y, Z values
    private val xValues: LinkedList<Float> = LinkedList()
    private val yValues: LinkedList<Float> = LinkedList()
    private val zValues: LinkedList<Float> = LinkedList()

    // Grid paint
    private val gridPaint = Paint().apply {
        strokeWidth = 1f
        isAntiAlias = true
        color = Color.LTGRAY
    }

    // Paint for X/Y/Z
    private val xPaint = Paint().apply {
        strokeWidth = 3f
        isAntiAlias = true
        color = Color.RED
    }
    private val yPaint = Paint().apply {
        strokeWidth = 3f
        isAntiAlias = true
        color = Color.GREEN
    }
    private val zPaint = Paint().apply {
        strokeWidth = 3f
        isAntiAlias = true
        color = Color.CYAN
    }

    init {
        for (i in 0 until maxPoints) {
            xValues.add(0f)
            yValues.add(0f)
            zValues.add(0f)
        }
        gridPaint.textSize = 24f
    }

    // Add new X/Y/Z values
    fun addValues(x: Float, y: Float, z: Float) {
        if (xValues.size >= maxPoints) {
            xValues.removeFirst()
            yValues.removeFirst()
            zValues.removeFirst()
        }
        xValues.add(x)
        yValues.add(y)
        zValues.add(z)
        postInvalidateOnAnimation()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val w = width.toFloat()
        val h = height.toFloat()

        // Draw grid lines
        val lines = 4
        gridPaint.alpha = 100
        for (i in 0..lines) {
            val y = i * h / lines
            canvas.drawLine(0f, y, w, y, gridPaint)
        }

        // Find maximum value among all axes to scale graph
        val maxVal = listOf(
            xValues.maxOrNull() ?: 1f,
            yValues.maxOrNull() ?: 1f,
            zValues.maxOrNull() ?: 1f
        ).maxOrNull()?.coerceAtLeast(1f) ?: 1f

        val step = w / (maxPoints - 1)

        // Draw X line
        drawLine(canvas, xValues, xPaint, step, h, maxVal)

        // Draw Y line
        drawLine(canvas, yValues, yPaint, step, h, maxVal)

        // Draw Z line
        drawLine(canvas, zValues, zPaint, step, h, maxVal)
    }

    // Helper function to draw a line for a value list
    private fun drawLine(canvas: Canvas, values: List<Float>, paint: Paint, step: Float, height: Float, maxVal: Float) {
        var xPos = 0f
        var prevY = height - (values[0] / maxVal) * height
        for (i in 1 until values.size) {
            xPos += step
            val yPos = height - (values[i] / maxVal) * height
            canvas.drawLine(xPos - step, prevY, xPos, yPos, paint)
            prevY = yPos
        }
    }
}

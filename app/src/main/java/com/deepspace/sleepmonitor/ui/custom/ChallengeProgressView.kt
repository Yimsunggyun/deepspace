package com.deepspace.sleepmonitor.ui.custom

import android.content.Context
import android.graphics.*
import android.util.AttributeSet
import android.view.View

class ChallengeProgressView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null
) : View(context, attrs) {

    var progress: Float = 0f
        set(value) { field = value; invalidate() }
    var centerText: String = "0/21"
        set(value) { field = value; invalidate() }
    var subText: String = "진행도"
        set(value) { field = value; invalidate() }

    private val bgPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeWidth = 24f
        color = Color.parseColor("#2A2F5A")
        strokeCap = Paint.Cap.ROUND
    }

    private val progressPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeWidth = 24f
        color = Color.parseColor("#A78BFA")
        strokeCap = Paint.Cap.ROUND
    }

    private val mainTextPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.WHITE
        textSize = 52f
        textAlign = Paint.Align.CENTER
        typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
    }

    private val subTextPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.parseColor("#4B5280")
        textSize = 28f
        textAlign = Paint.Align.CENTER
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val cx = width / 2f
        val cy = height / 2f
        val radius = (minOf(width, height) / 2f) - 30f
        val oval = RectF(cx - radius, cy - radius, cx + radius, cy + radius)

        canvas.drawOval(oval, bgPaint)

        val sweep = progress * 360f
        canvas.drawArc(oval, -90f, sweep, false, progressPaint)

        canvas.drawText(centerText, cx, cy + 18f, mainTextPaint)
        canvas.drawText(subText, cx, cy + 50f, subTextPaint)
    }
}

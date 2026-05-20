package com.deepspace.sleepmonitor.ui.custom

import android.content.Context
import android.graphics.*
import android.util.AttributeSet
import android.view.View

class SleepCircleGauge @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    var scorePercent: Float = 0f
        set(value) { field = value; invalidate() }

    var sleepTimeText: String = "--"
        set(value) { field = value; invalidate() }

    private val strokeWidth get() = width * 0.08f

    private val backgroundPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        color = Color.parseColor("#2A2F5A")
        strokeCap = Paint.Cap.ROUND
    }

    private val progressPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        color = Color.parseColor("#818CF8")
        strokeCap = Paint.Cap.ROUND
    }

    private val timePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.WHITE
        textAlign = Paint.Align.CENTER
        typeface = Typeface.DEFAULT_BOLD
    }

    private val labelPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.parseColor("#9CA3AF")
        textAlign = Paint.Align.CENTER
    }

    private val oval = RectF()

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val sw = strokeWidth
        backgroundPaint.strokeWidth = sw
        progressPaint.strokeWidth = sw

        val padding = sw / 2f
        val size = minOf(width, height).toFloat()
        oval.set(padding, padding, size - padding, size - padding)

        canvas.drawArc(oval, -90f, 360f, false, backgroundPaint)
        canvas.drawArc(oval, -90f, scorePercent * 3.6f, false, progressPaint)

        val cx = size / 2f
        val cy = size / 2f

        timePaint.textSize = size * 0.18f
        labelPaint.textSize = size * 0.09f

        val gap = size * 0.04f
        val totalH = timePaint.textSize + gap + labelPaint.textSize
        val topY = cy - totalH / 2f

        canvas.drawText(sleepTimeText, cx, topY + timePaint.textSize, timePaint)
        canvas.drawText("수면 시간", cx, topY + timePaint.textSize + gap + labelPaint.textSize, labelPaint)
    }
}

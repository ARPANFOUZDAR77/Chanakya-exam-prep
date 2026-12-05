package com.example.ui

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.RectF
import android.util.AttributeSet
import android.view.View
import androidx.core.content.ContextCompat
import com.example.R
import kotlin.math.min

class CircularAccuracyView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    private var percentage: Int = 0
    private var activeColor: Int = ContextCompat.getColor(context, R.color.correct_green)
    private var showLabel: Boolean = true

    private val trackPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        color = ContextCompat.getColor(context, R.color.border_subtle)
        strokeCap = Paint.Cap.ROUND
    }

    private val progressPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        color = activeColor
        strokeCap = Paint.Cap.ROUND
    }

    private val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = ContextCompat.getColor(context, R.color.text_primary)
        textAlign = Paint.Align.CENTER
        isFakeBoldText = true
    }

    private val arcRect = RectF()

    fun setProgress(percent: Int, showText: Boolean = true) {
        percentage = percent.coerceIn(0, 100)
        showLabel = showText
        activeColor = when {
            percentage >= 70 -> ContextCompat.getColor(context, R.color.correct_green)
            percentage >= 45 -> ContextCompat.getColor(context, R.color.warning_orange)
            else -> ContextCompat.getColor(context, R.color.incorrect_red)
        }
        trackPaint.color = ContextCompat.getColor(context, R.color.border_subtle)
        textPaint.color = ContextCompat.getColor(context, R.color.text_primary)
        progressPaint.color = activeColor
        invalidate()
    }

    fun setAccentProgress(percent: Int) {
        percentage = percent.coerceIn(0, 100)
        activeColor = ContextCompat.getColor(context, R.color.accent_blue)
        trackPaint.color = ContextCompat.getColor(context, R.color.border_subtle)
        textPaint.color = ContextCompat.getColor(context, R.color.text_primary)
        progressPaint.color = activeColor
        invalidate()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val size = min(width, height).toFloat()
        if (size <= 0f) return

        val stroke = (size * 0.11f).coerceAtLeast(6f)
        trackPaint.strokeWidth = stroke
        progressPaint.strokeWidth = stroke

        val pad = stroke / 2f + 4f
        val cx = width / 2f
        val cy = height / 2f
        val radius = (size / 2f) - pad

        arcRect.set(cx - radius, cy - radius, cx + radius, cy + radius)

        canvas.drawOval(arcRect, trackPaint)
        val sweepAngle = (percentage / 100f) * 360f
        canvas.drawArc(arcRect, -90f, sweepAngle, false, progressPaint)

        if (showLabel) {
            textPaint.textSize = size * 0.25f
            val textY = cy - (textPaint.descent() + textPaint.ascent()) / 2f
            canvas.drawText("$percentage%", cx, textY, textPaint)
        }
    }
}

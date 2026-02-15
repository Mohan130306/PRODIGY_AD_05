package com.example.qrcode

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.AttributeSet
import android.view.View

class ScannerOverlay(context: Context, attrs: AttributeSet?) :
    View(context, attrs) {

    private val overlayPaint = Paint().apply {
        color = Color.parseColor("#80000000") // 50% transparent black
    }

    private val borderPaint = Paint().apply {
        color = Color.WHITE
        style = Paint.Style.STROKE
        strokeWidth = 6f
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val width = width
        val height = height

        val frameSize = 600
        val left = (width - frameSize) / 2
        val top = (height - frameSize) / 2
        val right = left + frameSize
        val bottom = top + frameSize

        // Draw dark areas
        canvas.drawRect(0f, 0f, width.toFloat(), top.toFloat(), overlayPaint)
        canvas.drawRect(0f, bottom.toFloat(), width.toFloat(), height.toFloat(), overlayPaint)
        canvas.drawRect(0f, top.toFloat(), left.toFloat(), bottom.toFloat(), overlayPaint)
        canvas.drawRect(right.toFloat(), top.toFloat(), width.toFloat(), bottom.toFloat(), overlayPaint)

        // Draw white border
        canvas.drawRect(
            left.toFloat(),
            top.toFloat(),
            right.toFloat(),
            bottom.toFloat(),
            borderPaint
        )
    }
}

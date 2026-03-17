package com.campus.navigator

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Typeface
import android.util.AttributeSet
import android.view.View
import androidx.core.content.ContextCompat

class FloorPlanView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    var locationName: String = "Location"
        set(value) {
            field = value
            invalidate()
        }

    private val outerWallPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeWidth = 6f
    }

    private val innerWallPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeWidth = 3f
    }

    private val corridorPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeWidth = 2f
        pathEffect = android.graphics.DashPathEffect(floatArrayOf(10f, 5f), 0f)
    }

    private val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL
    }

    private val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        textSize = 28f
        typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
    }

    private val headerPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        textSize = 36f
        typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
    }

    private val dotPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL
    }

    private val roomLabelPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        textSize = 24f
        typeface = Typeface.create(Typeface.DEFAULT, Typeface.NORMAL)
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val colorPrimary = ContextCompat.getColor(context, R.color.colorPrimary)
        val colorAccent = ContextCompat.getColor(context, R.color.colorAccent)
        val colorCardSurface = ContextCompat.getColor(context, R.color.colorCardSurface)
        val colorTextSecondary = ContextCompat.getColor(context, R.color.colorTextSecondary)
        val colorBackground = ContextCompat.getColor(context, R.color.colorBackground)

        val w = width.toFloat()
        val h = height.toFloat()

        // Background
        fillPaint.color = colorBackground
        canvas.drawRect(0f, 0f, w, h, fillPaint)

        // Header: location name
        headerPaint.color = colorPrimary
        val headerText = locationName
        val headerX = (w - headerPaint.measureText(headerText)) / 2f
        canvas.drawText(headerText, headerX, 44f, headerPaint)

        val topOffset = 60f
        val padding = 24f

        // Outer building boundary
        outerWallPaint.color = colorPrimary
        canvas.drawRect(padding, topOffset + padding, w - padding, h - padding, outerWallPaint)

        // Room A (top-left)
        innerWallPaint.color = colorPrimary
        fillPaint.color = colorCardSurface
        val roomALeft = padding
        val roomATop = topOffset + padding
        val roomARight = w * 0.45f
        val roomABottom = topOffset + padding + (h - topOffset - 2 * padding) * 0.45f
        canvas.drawRect(roomALeft, roomATop, roomARight, roomABottom, fillPaint)
        canvas.drawRect(roomALeft, roomATop, roomARight, roomABottom, innerWallPaint)

        // Room B (top-right)
        val roomBLeft = w * 0.55f
        val roomBTop = topOffset + padding
        val roomBRight = w - padding
        val roomBBottom = topOffset + padding + (h - topOffset - 2 * padding) * 0.45f
        canvas.drawRect(roomBLeft, roomBTop, roomBRight, roomBBottom, fillPaint)
        canvas.drawRect(roomBLeft, roomBTop, roomBRight, roomBBottom, innerWallPaint)

        // Room C (bottom-left)
        val roomCLeft = padding
        val roomCTop = h - padding - (h - topOffset - 2 * padding) * 0.40f
        val roomCRight = w * 0.40f
        val roomCBottom = h - padding
        canvas.drawRect(roomCLeft, roomCTop, roomCRight, roomCBottom, fillPaint)
        canvas.drawRect(roomCLeft, roomCTop, roomCRight, roomCBottom, innerWallPaint)

        // Corridor lines
        corridorPaint.color = colorTextSecondary
        // Horizontal corridor
        val corridorY = topOffset + padding + (h - topOffset - 2 * padding) * 0.50f
        canvas.drawLine(padding, corridorY, w - padding, corridorY, corridorPaint)
        // Vertical corridor
        val corridorX = w * 0.50f
        canvas.drawLine(corridorX, topOffset + padding, corridorX, h - padding, corridorPaint)

        // Room labels
        roomLabelPaint.color = colorPrimary
        canvas.drawText("Room A", roomALeft + 10f, (roomATop + roomABottom) / 2f, roomLabelPaint)
        canvas.drawText("Room B", roomBLeft + 10f, (roomBTop + roomBBottom) / 2f, roomLabelPaint)
        canvas.drawText("Room C", roomCLeft + 10f, (roomCTop + roomCBottom) / 2f, roomLabelPaint)

        // Entrance label at bottom-center
        textPaint.color = colorPrimary
        val entranceText = "Entrance"
        val entranceX = (w - textPaint.measureText(entranceText)) / 2f
        canvas.drawText(entranceText, entranceX, h - padding - 8f, textPaint)

        // Exit label at top-right area
        val exitText = "Exit"
        canvas.drawText(exitText, w - padding - textPaint.measureText(exitText) - 8f, topOffset + padding + 24f, textPaint)

        // Entrance circle (colorAccent dot)
        dotPaint.color = colorAccent
        canvas.drawCircle(w / 2f, h - padding - 4f, 10f, dotPaint)
    }
}


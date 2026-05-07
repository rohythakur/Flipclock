package com.rohythakur.flipclock

import android.content.Context
import android.os.Handler
import android.os.Looper
import android.util.AttributeSet
import android.widget.LinearLayout
import java.util.Calendar

class FlipClockView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : LinearLayout(context, attrs, defStyleAttr) {

    private val handler = Handler(Looper.getMainLooper())
    private var running = false

    private lateinit var hourTens: FlipDigitView
    private lateinit var hourUnits: FlipDigitView
    private lateinit var minuteTens: FlipDigitView
    private lateinit var minuteUnits: FlipDigitView

    private var prevHour = -1
    private var prevMinute = -1

    private val ticker = object : Runnable {
        override fun run() {
            updateTime()
            handler.postDelayed(this, 1000L)
        }
    }

    init {
        orientation = HORIZONTAL
        inflate(context, R.layout.view_flip_clock, this)

        hourTens   = findViewById(R.id.digitHourTens)
        hourUnits  = findViewById(R.id.digitHourUnits)
        minuteTens = findViewById(R.id.digitMinuteTens)
        minuteUnits = findViewById(R.id.digitMinuteUnits)
    }

    fun startClock() {
        if (running) return
        running = true
        updateTime()
        handler.postDelayed(ticker, 1000L)
    }

    fun stopClock() {
        running = false
        handler.removeCallbacks(ticker)
    }

    private fun updateTime() {
        val cal = Calendar.getInstance()
        val hour   = cal.get(Calendar.HOUR_OF_DAY)
        val minute = cal.get(Calendar.MINUTE)

        if (hour != prevHour) {
            hourTens.setDigit(hour / 10, prevHour / 10 != hour / 10 && prevHour != -1)
            hourUnits.setDigit(hour % 10, prevHour % 10 != hour % 10 && prevHour != -1)
            prevHour = hour
        }
        if (minute != prevMinute) {
            minuteTens.setDigit(minute / 10, prevMinute / 10 != minute / 10 && prevMinute != -1)
            minuteUnits.setDigit(minute % 10, prevMinute % 10 != minute % 10 && prevMinute != -1)
            prevMinute = minute
        }
    }
}

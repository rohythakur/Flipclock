package com.rohythakur.flipclock

import android.service.dreams.DreamService
import android.view.LayoutInflater
import android.view.View

class FlipClockDreamService : DreamService() {

    private var flipClockView: FlipClockView? = null

    override fun onAttachedToWindow() {
        super.onAttachedToWindow()
        isFullscreen = true
        isInteractive = false

        val view = LayoutInflater.from(this).inflate(R.layout.dream_layout, null)
        flipClockView = view.findViewById(R.id.dreamFlipClock)
        setContentView(view)
    }

    override fun onDreamingStarted() {
        super.onDreamingStarted()
        flipClockView?.startClock()
    }

    override fun onDreamingStopped() {
        super.onDreamingStopped()
        flipClockView?.stopClock()
    }

    override fun onDetachedFromWindow() {
        super.onDetachedFromWindow()
        flipClockView?.stopClock()
        flipClockView = null
    }
}

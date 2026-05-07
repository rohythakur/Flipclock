package com.rohythakur.flipclock

import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.content.Context
import android.util.AttributeSet
import android.view.animation.AccelerateInterpolator
import android.view.animation.DecelerateInterpolator
import android.widget.FrameLayout
import android.widget.TextView

class FlipDigitView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : FrameLayout(context, attrs, defStyleAttr) {

    private lateinit var topHalf: TextView
    private lateinit var bottomHalf: TextView
    private lateinit var flipTop: TextView
    private lateinit var flipBottom: TextView

    private var currentDigit = 0

    init {
        inflate(context, R.layout.view_flip_digit, this)
        topHalf    = findViewById(R.id.textTop)
        bottomHalf = findViewById(R.id.textBottom)
        flipTop    = findViewById(R.id.textFlipTop)
        flipBottom = findViewById(R.id.textFlipBottom)
    }

    fun setDigit(digit: Int, animate: Boolean) {
        if (digit == currentDigit && animate) return
        val old = currentDigit
        currentDigit = digit

        topHalf.text    = digit.toString()
        bottomHalf.text = digit.toString()

        if (!animate) {
            flipTop.visibility    = GONE
            flipBottom.visibility = GONE
            return
        }

        flipTop.text    = old.toString()
        flipBottom.text = digit.toString()
        flipTop.visibility    = VISIBLE
        flipBottom.visibility = VISIBLE
        flipBottom.rotationX  = 90f

        val flipDownTop = ObjectAnimator.ofFloat(flipTop, "rotationX", 0f, -90f).apply {
            duration = 150
            interpolator = AccelerateInterpolator()
        }
        val flipDownBottom = ObjectAnimator.ofFloat(flipBottom, "rotationX", 90f, 0f).apply {
            duration = 150
            interpolator = DecelerateInterpolator()
        }

        AnimatorSet().apply {
            playSequentially(flipDownTop, flipDownBottom)
            start()
        }.also {
            it.addListener(object : android.animation.AnimatorListenerAdapter() {
                override fun onAnimationEnd(animation: android.animation.Animator) {
                    flipTop.visibility    = GONE
                    flipBottom.visibility = GONE
                }
            })
        }
    }
}

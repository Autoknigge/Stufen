package de.autoknigge.stufen

import android.app.Activity
import android.content.Context
import android.graphics.Color
import android.graphics.Matrix
import android.os.Bundle
import android.view.GestureDetector
import android.view.MotionEvent
import android.view.ScaleGestureDetector
import android.widget.ImageView

/** Vollbild-Schaubild mit Zoomen (zwei Finger) und Verschieben. Doppeltippen vergroessert. */
class SchaubildActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.BLACK
        val iv = ZoomImage(this)
        iv.setImageResource(R.drawable.img_frequenz)
        iv.contentDescription = "Schaubild Emotionale Frequenz"
        setContentView(iv)
    }
}

class ZoomImage(ctx: Context) : ImageView(ctx) {
    private val m = Matrix()
    private var minScale = 1f
    private var scale = 1f
    private val vals = FloatArray(9)

    private val sd = ScaleGestureDetector(ctx, object : ScaleGestureDetector.SimpleOnScaleGestureListener() {
        override fun onScale(d: ScaleGestureDetector): Boolean {
            val ns = (scale * d.scaleFactor).coerceIn(minScale, minScale * 5f)
            val r = ns / scale
            m.postScale(r, r, d.focusX, d.focusY)
            scale = ns; fix(); imageMatrix = m
            return true
        }
    })

    private val gd = GestureDetector(ctx, object : GestureDetector.SimpleOnGestureListener() {
        override fun onScroll(e1: MotionEvent?, e2: MotionEvent, dx: Float, dy: Float): Boolean {
            m.postTranslate(-dx, -dy); fix(); imageMatrix = m; return true
        }
        override fun onDoubleTap(e: MotionEvent): Boolean {
            val target = if (scale > minScale * 1.5f) minScale else minScale * 2.5f
            val r = target / scale
            m.postScale(r, r, e.x, e.y); scale = target; fix(); imageMatrix = m
            return true
        }
    })

    init { scaleType = ScaleType.MATRIX; setBackgroundColor(Color.BLACK) }

    override fun onSizeChanged(w: Int, h: Int, ow: Int, oh: Int) {
        super.onSizeChanged(w, h, ow, oh)
        val d = drawable ?: return
        val dw = d.intrinsicWidth.toFloat(); val dh = d.intrinsicHeight.toFloat()
        minScale = minOf(w / dw, h / dh); scale = minScale
        m.reset(); m.postScale(scale, scale)
        m.postTranslate((w - dw * scale) / 2f, (h - dh * scale) / 2f)
        imageMatrix = m
    }

    private fun fix() {
        val d = drawable ?: return
        m.getValues(vals)
        val w = d.intrinsicWidth * vals[Matrix.MSCALE_X]; val h = d.intrinsicHeight * vals[Matrix.MSCALE_Y]
        var tx = vals[Matrix.MTRANS_X]; var ty = vals[Matrix.MTRANS_Y]
        tx = if (w <= width) (width - w) / 2f else tx.coerceIn(width - w, 0f)
        ty = if (h <= height) (height - h) / 2f else ty.coerceIn(height - h, 0f)
        m.postTranslate(tx - vals[Matrix.MTRANS_X], ty - vals[Matrix.MTRANS_Y])
    }

    override fun onTouchEvent(e: MotionEvent): Boolean {
        sd.onTouchEvent(e); gd.onTouchEvent(e)
        if (e.action == MotionEvent.ACTION_UP) performClick()
        return true
    }

    override fun performClick(): Boolean = super.performClick()
}

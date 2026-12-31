package de.autoknigge.stufen

import android.app.Activity
import android.content.Context
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import org.json.JSONArray
import org.json.JSONObject

const val GOLD = 0xFFD4AF37.toInt()
const val TEXT = 0xFFF8E7A4.toInt()
const val DIM = 0xFFCFC38E.toInt()
const val INK = 0xFF1B3A2B.toInt()
const val PANEL = 0xFF243A2C.toInt()

fun Context.dp(v: Int) = (v * resources.displayMetrics.density).toInt()

/** Grundgerüst: Titel, scrollbarer Inhalt, Banner am Fuß. */
open class BaseActivity : AppCompatActivity() {
    lateinit var content: LinearLayout
    lateinit var ads: AdManager
    lateinit var adLink: TextView
    lateinit var rootView: LinearLayout
    lateinit var adBox: FrameLayout

    fun page(title: String, startAd: Boolean = false, autoStart: Boolean = true) {
        val root = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setBackgroundResource(R.drawable.bg_screen) }
        rootView = root
        val head = TextView(this).apply {
            text = title; setTextColor(GOLD); textSize = 21f; setTypeface(typeface, Typeface.BOLD)
            gravity = Gravity.CENTER; setPadding(dp(14), dp(12), dp(14), dp(8))
        }
        if (title.isNotEmpty()) root.addView(head)
        val scroll = ScrollView(this)
        content = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(dp(14), dp(4), dp(14), dp(14)) }
        scroll.addView(content)
        root.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))
        adBox = FrameLayout(this).apply { setBackgroundResource(R.drawable.bg_ad); minimumHeight = dp(60) }
        root.addView(adBox, LinearLayout.LayoutParams(-1, -2))
        adLink = TextView(this)
        setContentView(root)
        Ui.insets(root)
        ads = AdManager(this, adBox, adLink, startAd)
        if (autoStart) ads.start()
    }

    override fun onResume() { super.onResume(); if (::ads.isInitialized) ads.resume() }
    override fun onPause() { if (::ads.isInitialized) ads.pause(); voiceOrNull?.stop(); super.onPause() }
    override fun onDestroy() { if (::ads.isInitialized) ads.destroy(); voiceOrNull?.shutdown(); super.onDestroy() }

    // Sprachausgabe (Android-Sprachsynthese, lokal, ohne Berechtigung)
    private var voiceOrNull: Voice? = null
    val voice: Voice get() = voiceOrNull ?: Voice(this).also { voiceOrNull = it }

    /** Schalter fuer das Vorlesen. */
    fun voiceToggle(): TextView {
        fun label() = if (voice.on) "🔊 Vorlesen: an" else "🔈 Vorlesen: aus"
        return text(label(), 14f, GOLD, true, 8).apply {
            gravity = Gravity.CENTER; setPadding(dp(8), dp(10), dp(8), dp(10))
            setOnClickListener { voice.on = !voice.on; this.text = label(); if (voice.on) speakScreen() }
        }
    }

    /** Liest alle Textfelder des aktuellen Inhalts vor (ohne Knoepfe, Zaehler, Punkte). */
    fun speakScreen() {
        if (!voice.on) return
        val parts = ArrayList<String>()
        fun walk(v: View) {
            if (v is ViewGroup) { for (i in 0 until v.childCount) walk(v.getChildAt(i)); return }
            if (v is TextView && !v.isClickable) {
                val t = v.text.toString().trim()
                if (t.length > 3 && !t.contains("●") && !t.startsWith("Vorlesen") && !t.matches(Regex("[0-9 /✓]+"))) parts.add(t)
            }
        }
        walk(content)
        voice.say(parts)
    }

    fun text(s: String, size: Float = 16f, color: Int = TEXT, bold: Boolean = false, top: Int = 8): TextView =
        TextView(this).apply {
            text = s; textSize = size; setTextColor(color)
            if (bold) setTypeface(typeface, Typeface.BOLD)
            setLineSpacing(0f, 1.1f)
            layoutParams = LinearLayout.LayoutParams(-1, -2).apply { topMargin = dp(top) }
        }

    fun card(vararg views: View, accent: Int = 0): LinearLayout =
        LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundResource(R.drawable.bg_card)
            setPadding(dp(16), dp(12), dp(18), dp(16))
            layoutParams = LinearLayout.LayoutParams(-1, -2).apply { topMargin = dp(10) }
            if (accent != 0) {
                val bar = View(this@BaseActivity).apply { setBackgroundColor(accent); layoutParams = LinearLayout.LayoutParams(-1, dp(5)).apply { bottomMargin = dp(4) } }
                addView(bar)
            }
            views.forEach { addView(it) }
        }

    fun button(label: String, tile: Int = R.drawable.bg_btn_gold, onClick: () -> Unit): TextView =
        TextView(this).apply {
            text = label; textSize = 18f; setTypeface(typeface, Typeface.BOLD); setTextColor(INK)
            gravity = Gravity.CENTER; setBackgroundResource(tile)
            minHeight = dp(56); setPadding(dp(16), dp(6), dp(16), dp(12))
            layoutParams = LinearLayout.LayoutParams(-1, -2).apply { topMargin = dp(12) }
            setOnClickListener { onClick() }
        }

    fun tile(emoji: String, label: String, sub: String, bg: Int, onClick: () -> Unit): LinearLayout =
        LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL; gravity = Gravity.CENTER; setBackgroundResource(bg)
            setPadding(dp(8), dp(12), dp(12), dp(18)); minimumHeight = dp(130)
            addView(TextView(context).apply { text = emoji; textSize = 34f; gravity = Gravity.CENTER })
            addView(TextView(context).apply { text = label; textSize = 17f; setTypeface(typeface, Typeface.BOLD); setTextColor(0xFFF8E7A4.toInt()); gravity = Gravity.CENTER })
            addView(TextView(context).apply { text = sub; textSize = 12.5f; setTextColor(0xFFCFC38E.toInt()); gravity = Gravity.CENTER })
            setOnClickListener { onClick() }
        }

    fun row(a: View, b: View): LinearLayout = LinearLayout(this).apply {
        orientation = LinearLayout.HORIZONTAL
        layoutParams = LinearLayout.LayoutParams(-1, -2).apply { topMargin = dp(6) }
        addView(a, LinearLayout.LayoutParams(0, -2, 1f)); addView(b, LinearLayout.LayoutParams(0, -2, 1f))
    }

    /** Glänzende 3D-Kachel in Stufenfarbe: Schatten, Goldrahmen, gewölbte Fläche, Glanzlicht. */
    private fun tile3d(base: Int): android.graphics.drawable.Drawable {
        fun g(o: GradientDrawable.Orientation, vararg c: Int, r: Float) = GradientDrawable(o, c).apply { cornerRadius = r }
        val r = dp(18).toFloat(); val r2 = dp(15).toFloat()
        val light = androidx.core.graphics.ColorUtils.blendARGB(base, Color.WHITE, 0.28f)
        val dark = androidx.core.graphics.ColorUtils.blendARGB(base, Color.BLACK, 0.45f)
        val layers = arrayOf<android.graphics.drawable.Drawable>(
            GradientDrawable().apply { setColor(0x99000000.toInt()); cornerRadius = r },
            g(GradientDrawable.Orientation.TL_BR, 0xFFFFF3BD.toInt(), 0xFFD9A93A.toInt(), 0xFF4A2E10.toInt(), r = r),
            g(GradientDrawable.Orientation.TOP_BOTTOM, light, base, dark, r = r2),
            g(GradientDrawable.Orientation.TL_BR, 0x33FFFFFF, 0x00FFFFFF, 0x33000000, r = r2),
            GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, intArrayOf(0x80FFFFFF.toInt(), 0x05FFFFFF)).apply {
                cornerRadii = floatArrayOf(dp(12).toFloat(), dp(12).toFloat(), dp(12).toFloat(), dp(12).toFloat(), dp(24).toFloat(), dp(24).toFloat(), dp(24).toFloat(), dp(24).toFloat())
            }
        )
        return android.graphics.drawable.LayerDrawable(layers).apply {
            setLayerInset(0, dp(3), dp(7), 0, 0)
            setLayerInset(1, 0, 0, dp(3), dp(6))
            setLayerInset(2, dp(3), dp(3), dp(6), dp(9))
            setLayerInset(3, dp(3), dp(3), dp(6), dp(9))
            setLayerInset(4, dp(9), dp(6), dp(12), 0)
            setLayerHeight(4, dp(30)); setLayerGravity(4, Gravity.TOP)
        }
    }

    fun levelChip(l: Level, tag: String = "", onClick: () -> Unit): LinearLayout = LinearLayout(this).apply {
        orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER_VERTICAL
        background = tile3d(l.color)
        setPadding(dp(18), dp(14), dp(22), dp(24))
        layoutParams = LinearLayout.LayoutParams(-1, -2).apply { topMargin = dp(8) }
        addView(TextView(context).apply { text = "${l.v}"; textSize = 15f; setTextColor(Color.WHITE); setTypeface(typeface, Typeface.BOLD); minWidth = dp(46); setShadowLayer(3f, 0f, 2f, 0xAA000000.toInt()) })
        addView(TextView(context).apply { text = l.name + tag; textSize = 18f; setTextColor(Color.WHITE); setTypeface(typeface, Typeface.BOLD); setShadowLayer(3f, 0f, 2f, 0xAA000000.toInt()) }, LinearLayout.LayoutParams(0, -2, 1f))
        addView(TextView(context).apply { text = "›"; textSize = 22f; setTextColor(Color.WHITE) })
        setOnClickListener { onClick() }
    }

    fun image(res: Int, heightDp: Int, top: Int = 6): android.widget.ImageView = android.widget.ImageView(this).apply {
        setImageResource(res); scaleType = android.widget.ImageView.ScaleType.CENTER_CROP
        outlineProvider = object : android.view.ViewOutlineProvider() {
            override fun getOutline(v: View, o: android.graphics.Outline) { o.setRoundRect(0, 0, v.width, v.height, dp(16).toFloat()) }
        }
        clipToOutline = true
        layoutParams = LinearLayout.LayoutParams(-1, dp(heightDp)).apply { topMargin = dp(top) }
    }

    /** Bild-Kachel mit Titel und Dauer, wie im Entwurf. */
    fun imageTile(res: Int, title: String, sub: String, onClick: () -> Unit): LinearLayout = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        setPadding(dp(5), dp(5), dp(5), dp(8))
        addView(image(res, 120, 0))
        addView(TextView(context).apply { text = title; textSize = 16f; setTypeface(typeface, Typeface.BOLD); setTextColor(TEXT); setPadding(dp(2), dp(6), 0, 0) })
        addView(TextView(context).apply { text = sub; textSize = 12.5f; setTextColor(DIM); setPadding(dp(2), 0, 0, 0) })
        setOnClickListener { onClick() }
    }

    fun input(hint: String, lines: Int = 3): android.widget.EditText = android.widget.EditText(this).apply {
        this.hint = hint; minLines = lines; gravity = Gravity.TOP or Gravity.START; textSize = 16f
        setTextColor(TEXT); setHintTextColor(DIM); setBackgroundResource(R.drawable.bg_chip)
        setPadding(dp(14), dp(12), dp(14), dp(12))
        inputType = android.text.InputType.TYPE_CLASS_TEXT or android.text.InputType.TYPE_TEXT_FLAG_MULTI_LINE or android.text.InputType.TYPE_TEXT_FLAG_CAP_SENTENCES
        layoutParams = LinearLayout.LayoutParams(-1, -2).apply { topMargin = dp(12) }
    }

    fun hintBox() { content.addView(text(Data.HINT, 12.5f, DIM, top = 14)) }
}

/** Tagebuch: Einträge als JSON in den privaten App-Einstellungen. */
object Diary {
    class Entry(val t: Long, val v: Int, val note: String, val trig: String = "")
    private const val P = "stufen"
    private const val K = "diary"

    fun all(c: Context): List<Entry> {
        val s = c.getSharedPreferences(P, Context.MODE_PRIVATE).getString(K, "[]") ?: "[]"
        val a = JSONArray(s)
        return (0 until a.length()).map { val o = a.getJSONObject(it); Entry(o.getLong("t"), o.getInt("v"), o.optString("n"), o.optString("g")) }
    }

    fun add(c: Context, v: Int, note: String, trig: String = "") {
        val list = all(c).toMutableList(); list.add(Entry(System.currentTimeMillis(), v, note, trig))
        save(c, list)
    }

    fun export(c: Context): String =
        c.getSharedPreferences(P, Context.MODE_PRIVATE).getString(K, "[]") ?: "[]"

    /** Fügt Einträge aus einer Sicherung hinzu. Gibt die Zahl der neuen Einträge zurück, -1 bei ungültigem Text. */
    fun import(c: Context, json: String): Int {
        return try {
            val a = JSONArray(json.trim()); val have = all(c).map { it.t }.toSet()
            val add = (0 until a.length()).map { a.getJSONObject(it) }
                .filter { it.has("t") && it.has("v") && it.getLong("t") !in have }
                .map { Entry(it.getLong("t"), it.getInt("v"), it.optString("n"), it.optString("g")) }
            save(c, (all(c) + add).sortedBy { it.t }); add.size
        } catch (e: Exception) { -1 }
    }

    fun clear(c: Context) = save(c, emptyList())

    fun remove(c: Context, t: Long) = save(c, all(c).filter { it.t != t })

    private fun save(c: Context, list: List<Entry>) {
        val a = JSONArray(); list.forEach { a.put(JSONObject().put("t", it.t).put("v", it.v).put("n", it.note).put("g", it.trig)) }
        c.getSharedPreferences(P, Context.MODE_PRIVATE).edit().putString(K, a.toString()).apply()
    }
}


/** Einfache Sprachausgabe ueber die Android-Sprachsynthese (Deutsch, langsam, mit Pausen). */
class Voice(ctx: Context) {
    private val prefs = ctx.applicationContext.getSharedPreferences("stufen", Context.MODE_PRIVATE)
    private var tts: android.speech.tts.TextToSpeech? = null
    private var ready = false
    private var pending: List<String>? = null
    var on: Boolean
        get() = prefs.getBoolean("voice", false)
        set(v) { prefs.edit().putBoolean("voice", v).apply(); if (!v) stop() }

    init {
        tts = android.speech.tts.TextToSpeech(ctx.applicationContext) { st ->
            if (st == android.speech.tts.TextToSpeech.SUCCESS) {
                val r = tts?.setLanguage(java.util.Locale.GERMAN)
                ready = r != android.speech.tts.TextToSpeech.LANG_MISSING_DATA && r != android.speech.tts.TextToSpeech.LANG_NOT_SUPPORTED
                tts?.setSpeechRate(0.85f)
                pending?.let { p -> pending = null; say(p) }
            }
        }
    }

    private fun clean(t: String) = t.replace(Regex("[•●○✓⏸‹›👁✨🌊🔊🔈]"), "").replace("„", "").replace("“", "").replace("…", ", ").trim()

    fun say(parts: List<String>) {
        if (!on) return
        if (!ready) { pending = parts; return }
        val e = tts ?: return
        e.stop()
        var first = true
        parts.forEach { block ->
            block.split("\n").map { clean(it) }.filter { it.isNotEmpty() }.forEach { line ->
                e.speak(line, if (first) android.speech.tts.TextToSpeech.QUEUE_FLUSH else android.speech.tts.TextToSpeech.QUEUE_ADD, null, "v")
                e.playSilentUtterance(900, android.speech.tts.TextToSpeech.QUEUE_ADD, "p")
                first = false
            }
        }
    }

    private var mp: android.media.MediaPlayer? = null
    private val h = android.os.Handler(android.os.Looper.getMainLooper())
    private var gen = 0

    /** Spielt aufgenommene Saetze nacheinander ab (mit Pause dazwischen). */
    fun playClips(ctx: Context, ids: List<Int>, gap: Long = 2500) {
        if (!on) return
        stop()
        val g = ++gen
        fun next(i: Int) {
            if (g != gen || i >= ids.size) return
            val m = android.media.MediaPlayer.create(ctx, ids[i]) ?: return
            mp = m
            m.setOnCompletionListener { it.release(); if (mp === it) mp = null; h.postDelayed({ next(i + 1) }, gap) }
            m.start()
        }
        next(0)
    }

    fun stop() { gen++; h.removeCallbacksAndMessages(null); try { mp?.release() } catch (_: Exception) {}; mp = null; tts?.stop() }
    fun shutdown() { stop(); tts?.shutdown(); tts = null }
}

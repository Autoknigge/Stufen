package de.autoknigge.stufen

import android.app.AlertDialog
import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Path
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Spinner
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class ChartView(c: Context, private val data: List<Diary.Entry>) : View(c) {
    private val line = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = GOLD; strokeWidth = 4f * c.resources.displayMetrics.density; style = Paint.Style.STROKE }
    private val dot = Paint(Paint.ANTI_ALIAS_FLAG)
    private val grid = Paint().apply { color = 0x33F8E7A4; strokeWidth = 1f }
    private val txt = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = DIM; textSize = 11f * c.resources.displayMetrics.density }
    override fun onDraw(cv: Canvas) {
        val w = width.toFloat(); val h = height.toFloat(); val padL = 44f * resources.displayMetrics.density; val pad = 12f
        val max = 700f
        listOf(0, 200, 400, 600).forEach { v ->
            val y = h - pad - (h - 2 * pad) * v / max
            cv.drawLine(padL, y, w - pad, y, grid); cv.drawText("$v", 4f, y + txt.textSize / 3, txt)
        }
        if (data.isEmpty()) return
        val pts = data.takeLast(30)
        val step = if (pts.size > 1) (w - padL - pad) / (pts.size - 1) else 0f
        val path = Path()
        pts.forEachIndexed { i, e ->
            val x = if (pts.size == 1) (w + padL) / 2 else padL + step * i
            val y = h - pad - (h - 2 * pad) * e.v / max
            if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
        }
        cv.drawPath(path, line)
        pts.forEachIndexed { i, e ->
            val x = if (pts.size == 1) (w + padL) / 2 else padL + step * i
            val y = h - pad - (h - 2 * pad) * e.v / max
            dot.color = Data.nearest(e.v).color; cv.drawCircle(x, y, 7f * resources.displayMetrics.density, dot)
        }
    }
}

class DiaryActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        page("Tagebuch")
        render()
    }

    private fun render() {
        content.removeAllViews()
        val all = Diary.all(this)
        content.addView(image(R.drawable.img_tagebuch, 130, 0))
        content.addView(text("Dein Verlauf bleibt auf diesem Handy. Du bist nicht deine Kurve: Du bist die, die sie anschaut.", 14f, DIM, top = 0))
        content.addView(button("＋ Eintrag hinzufügen") { add() })
        if (all.isEmpty()) {
            content.addView(text("Noch keine Einträge. Ordne dich ein oder füge heute einen Eintrag hinzu.", 16f, TEXT, top = 16))
        } else {
            val under = all.count { it.v < 200 }; val over = all.size - under
            val tags = all.flatMap { Regex("#[\\p{L}0-9_]+").findAll(it.note).map { m -> m.value }.toList() }
                .groupingBy { it }.eachCount().entries.sortedByDescending { it.value }.take(5)
            content.addView(card(
                text("Auswertung", 15f, GOLD, true, 0),
                text("Durchschnitt: " + Data.nearest(all.sumOf { it.v } / all.size).name + " (${all.sumOf { it.v } / all.size})", 15f, TEXT, top = 6),
                text("Unter 200 (Überleben): $under Einträge\nAb 200 (Wandel und Gestalten): $over Einträge", 15f, TEXT, top = 4),
                text(run {
                    val now = System.currentTimeMillis(); val d7 = 7L * 24 * 3600 * 1000
                    val a = all.filter { it.t > now - d7 }; val b = all.filter { it.t <= now - d7 && it.t > now - 2 * d7 }
                    if (a.isNotEmpty() && b.isNotEmpty()) "Letzte 7 Tage: Ø ${a.sumOf { it.v } / a.size}, davor: Ø ${b.sumOf { it.v } / b.size}. Schwankungen sind normal, auch das Erkennen schwieriger Gefühle ist ein Fortschritt." else "Schwankungen sind normal. Auch das Erkennen schwieriger Gefühle ist ein Fortschritt."
                }, 13.5f, DIM, top = 6),
                text(if (tags.isEmpty()) "Tipp: Schreibe in Notizen Schlagworte mit #, zum Beispiel #arbeit, #schlaf." else "Häufige Schlagworte: " + tags.joinToString("  ") { "${it.key} (${it.value})" }, 13.5f, DIM, top = 8)
            ))
            val week = all.filter { it.t > System.currentTimeMillis() - 7L * 24 * 3600 * 1000 }
            val typ = Types.get(this)
            val lines = mutableListOf<String>()
            Types.triggers.forEach { tg ->
                val w = week.filter { it.trig == tg }
                if (w.size >= 2) lines.add("Nach „$tg“ lagst du in ${w.count { it.v < 200 }} von ${w.size} Einträgen unter 200.")
            }
            if (typ != null) { val n = week.count { it.v in typ.stress }; if (n > 0) lines.add("$n Einträge lagen in deinem typischen Stress-Sog (Typ ${typ.n}).") }
            content.addView(card(
                text("Wochen-Spiegel", 15f, GOLD, true, 0),
                text(if (week.size < 3) "Noch zu wenig Einträge in den letzten 7 Tagen. Ab 3 Einträgen zeigt sich ein Muster." else (if (lines.isEmpty()) "${week.size} Einträge in den letzten 7 Tagen. Noch kein klares Muster." else lines.joinToString("\n")), 14.5f, TEXT, top = 6),
                text("Muster statt Urteil: Sie zeigen, was dir hilft, nicht was falsch ist.", 12.5f, DIM, top = 6)
            ))
            content.addView(card(text("Verlauf (letzte 30 Einträge)", 15f, GOLD, true, 0), ChartView(this, all).apply {
                layoutParams = LinearLayout.LayoutParams(-1, dp(190)).apply { topMargin = dp(8) } }))
            val f = SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.GERMANY)
            all.reversed().forEach { e ->
                val l = Data.nearest(e.v)
                content.addView(card(
                    text("${l.name} (${l.v})", 17f, TEXT, true, 0),
                    text(f.format(Date(e.t)) + (if (e.trig.isNotBlank()) " · " + e.trig else "") + (if (e.note.isNotBlank()) "\n" + e.note else ""), 14f, DIM, top = 4),
                    text("Löschen", 13f, GOLD, top = 8).apply { setPadding(0, dp(6), dp(12), dp(6)); setOnClickListener {
                        AlertDialog.Builder(this@DiaryActivity).setMessage("Eintrag löschen?").setPositiveButton("Löschen") { _, _ -> Diary.remove(this@DiaryActivity, e.t); render() }.setNegativeButton("Abbrechen", null).show() } },
                    accent = l.color
                ))
            }
        }
        hintBox()
    }

    private fun add() {
        val box = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(dp(20), dp(12), dp(20), 0) }
        val sp = Spinner(this).apply { adapter = ArrayAdapter(this@DiaryActivity, android.R.layout.simple_spinner_dropdown_item, Data.levels.map { "${it.name} (${it.v})" }); setSelection(Data.levels.indexOfFirst { it.v == 200 }) }
        val note = EditText(this).apply { hint = "Notiz, Schlagworte mit # (freiwillig)" }
        box.addView(sp); box.addView(note)
        AlertDialog.Builder(this).setTitle("Wo war ich heute?").setView(box)
            .setPositiveButton("Speichern") { _, _ -> Diary.add(this, Data.levels[sp.selectedItemPosition].v, note.text.toString().trim()); render() }
            .setNegativeButton("Abbrechen", null).show()
    }
}

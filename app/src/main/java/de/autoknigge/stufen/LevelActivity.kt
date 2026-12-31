package de.autoknigge.stufen

import android.content.Intent
import android.os.Bundle

class LevelActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val l = Data.byValue(intent.getIntExtra("v", 200))
        page("${l.name} (${l.v})")
        content.addView(card(
            text(l.group, 13f, DIM, top = 0),
            text("So fühlt es sich an", 15f, GOLD, true, 8), text(l.feel),
            text("Typische Gedanken", 15f, GOLD, true, 12), text(l.thoughts),
            text("Begleitgefühl", 15f, GOLD, true, 12), text(Data.extra(l).emotion),
            text("Lebensbild", 15f, GOLD, true, 12), text(Data.extra(l).view),
            text("Frage zum Nachdenken", 15f, GOLD, true, 12), text("„" + Data.extra(l).ask + "“"),
            accent = l.color
        ))
        val n = Data.next(l)
        content.addView(card(
            text(if (n != null) "Konkret: so kommst du in Richtung ${n.name}" else "Konkret: so bleibst du auf dem Weg", 15f, GOLD, true, 0),
            *l.steps.mapIndexed { i, s -> text("${i + 1}. $s", 16f, TEXT, top = 10) }.toTypedArray()
        ))
        content.addView(text("Bildlich gesprochen: " + (if (l.v < 200) "eine enge, schwere Schwingung" else if (l.v < 400) "eine mittlere, tragende Schwingung" else "eine weite, leichte Schwingung") + ". Das ist ein Bild, kein Messwert.", 13.5f, DIM, top = 12))
        content.addView(text("Passende Übungen", 16f, GOLD, true, 16))
        l.practices.forEach { id ->
            val p = Data.practice(id)
            content.addView(button("${p.title} · ${p.minutes} Min.", R.drawable.bg_tile_ocker) {
                startActivity(Intent(this, PracticeActivity::class.java).putExtra("id", id))
            })
        }
        content.addView(button("Ins Tagebuch: heute war ich hier") {
            Diary.add(this, l.v, ""); android.widget.Toast.makeText(this, "Gespeichert.", android.widget.Toast.LENGTH_SHORT).show()
        })
        hintBox()
    }
}

package de.autoknigge.stufen

import android.content.Intent
import android.os.Bundle

class LebensbereicheActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val idx = intent.getIntExtra("i", -1)
        if (idx < 0) {
            page("Sieben Lebensbereiche")
            content.addView(text("Wähle einen Bereich und reflektiere eine typische Alltagssituation.", 15.5f, TEXT))
            Life.areas.forEachIndexed { i, a ->
                content.addView(card(text("${a.emoji} ${a.title}", 18f, GOLD, true, 0), text(a.ask, 14.5f, TEXT, top = 4),
                    button("Situation ansehen", R.drawable.bg_tile_ocker) { startActivity(Intent(this, LebensbereicheActivity::class.java).putExtra("i", i)) }))
            }
        } else {
            val a = Life.areas[idx]
            page(a.title)
            content.addView(card(text("Bewusstheitsfrage", 13f, DIM, top = 0), text(a.ask, 18f, GOLD, true, 2)))
            content.addView(card(text("Die Situation", 15f, GOLD, true, 0), text(a.scene, 17f, TEXT, top = 6)))
            content.addView(text("Fragen an dich", 16f, GOLD, true, 14))
            a.qs.forEach { q -> content.addView(text(q, 16f, TEXT, top = 14)); content.addView(input("Meine Gedanken …", 2)) }
            content.addView(text("Es gibt keine richtigen oder falschen Antworten. Deine Antworten werden nicht gespeichert.", 12.5f, DIM, top = 12))
        }
        hintBox()
    }
}

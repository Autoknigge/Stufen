package de.autoknigge.stufen

import android.os.Bundle

class TypeActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        page("Mein Enneagramm-Typ")
        render()
    }

    private fun render() {
        content.removeAllViews()
        val cur = Types.get(this)
        content.addView(text("Das Enneagramm beschreibt deine feste Brille, die Skala deinen Zustand von heute. Wenn du deinen Typ nicht sicher kennst, lass ihn offen.", 14.5f, TEXT))
        content.addView(button(if (cur == null) "✓ Noch unsicher / offen" else "Noch unsicher / offen", R.drawable.bg_tile_braun) { Types.set(this, 0); render() }.apply { setTextColor(TEXT) })
        Types.all.forEach { t ->
            content.addView(button((if (cur?.n == t.n) "✓ " else "") + "Typ ${t.n}: ${t.name}", R.drawable.bg_tile_gruen) { Types.set(this, t.n); render() }.apply { setTextColor(TEXT); textSize = 16f })
        }
        if (cur != null) {
            content.addView(card(
                text("Typ ${cur.n}: ${cur.name}", 18f, GOLD, true, 0),
                text("Typische Verengung", 14f, GOLD, true, 10), text(cur.trap),
                text("Wachstumseinladung", 14f, GOLD, true, 10), text(cur.growth),
                text("Frage zum Nachdenken", 14f, GOLD, true, 10), text("„" + cur.ask + "“"),
                text("Typischer Stress-Sog: " + cur.stress.joinToString(", ") { Data.byValue(it).name }, 14f, DIM, top = 10),
                text("Mögliche Schein-Höhe: " + cur.fake.joinToString(", ") { Data.byValue(it).name }, 14f, DIM, top = 4),
                text("Wachstumsfenster: " + cur.window.joinToString(", ") { Data.byValue(it).name }, 14f, DIM, top = 4)
            ))
        }
        content.addView(text("Das Enneagramm ist ein Reflexionsmodell, keine Diagnose. Die Wege sind Einladungen, kein Pflichtprogramm. Dein Typ bleibt auf diesem Handy.", 12.5f, DIM, top = 14))
    }
}

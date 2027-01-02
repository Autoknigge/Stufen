package de.autoknigge.stufen

import android.content.Intent
import android.os.Bundle

class ScaleActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        page("Die Stufen")
        content.addView(image(R.drawable.img_stufen, 150))
        content.addView(text("Von unten nach oben: von Überleben über Wandel zu Gestalten. Tippe auf eine Stufe.", 15f, TEXT))
        content.addView(button("Schaubild: Emotionale Frequenz", R.drawable.bg_tile_ocker) { startActivity(android.content.Intent(this, SchaubildActivity::class.java)) })
        content.addView(text("Die Skala führt nicht zu etwas, das du noch nicht bist. Sie beschreibt, wie sich deine Wahrnehmung gerade anfühlt, nicht den Wert deines Seins.", 13.5f, GOLD, top = 4))
        val typ = Types.get(this)
        val lens = intent.getBooleanExtra("lens", false) && typ != null
        if (typ != null) {
            content.addView(button(if (lens) "Typ-Linse ausschalten" else "Typ-Linse einschalten (Typ ${typ.n})", R.drawable.bg_tile_ocker) {
                finish(); startActivity(Intent(this, ScaleActivity::class.java).putExtra("lens", !lens))
            })
            if (lens) content.addView(text("⚠ typischer Stress-Sog   🎭 mögliche Schein-Höhe   🌱 Wachstumsfenster. Das sind Einladungen zum Hinschauen, keine Festlegung.", 13f, DIM))
        } else content.addView(text("Tipp: Wähle auf dem Startbildschirm deinen Enneagramm-Typ, dann zeigt die Skala deine typischen Muster.", 13f, DIM))
        Data.levels.reversed().forEach { l ->
            if (l.v == 175) {
                content.addView(text("Schwelle bei 200 (Mut)", 14f, GOLD, true, 14).apply { gravity = android.view.Gravity.CENTER })
                content.addView(android.view.View(this).apply { setBackgroundColor(GOLD); layoutParams = android.widget.LinearLayout.LayoutParams(-1, dp(3)).apply { topMargin = dp(4) } })
                content.addView(text("Darüber trägt dich deine Energie (Wandel und Gestalten). Darunter kostet vieles viel Kraft und bringt wenig (Überleben). Das ist keine Wertung: Auch dort schützt du dich.", 13f, DIM, top = 6).apply { gravity = android.view.Gravity.CENTER })
                content.addView(android.view.View(this).apply { setBackgroundColor(GOLD); layoutParams = android.widget.LinearLayout.LayoutParams(-1, dp(3)).apply { topMargin = dp(6); bottomMargin = dp(2) } })
            }
            val tag = if (!lens) "" else buildString { if (l.v in typ!!.stress) append("  ⚠"); if (l.v in typ.fake) append("  🎭"); if (l.v in typ.window) append("  🌱") }
            content.addView(levelChip(l, tag) { startActivity(Intent(this, LevelActivity::class.java).putExtra("v", l.v)) })
        }
        hintBox()
    }
}

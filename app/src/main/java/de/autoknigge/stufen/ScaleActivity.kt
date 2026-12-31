package de.autoknigge.stufen

import android.content.Intent
import android.os.Bundle

class ScaleActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        page("Die Stufen")
        content.addView(text("Von unten nach oben: vom Überleben zum Gestalten. Tippe auf eine Stufe.", 15f, TEXT))
        Data.levels.reversed().forEach { l ->
            if (l.v == 175) {
                content.addView(text("Schwelle bei 200 (Mut)", 14f, GOLD, true, 14).apply { gravity = android.view.Gravity.CENTER })
                content.addView(android.view.View(this).apply { setBackgroundColor(GOLD); layoutParams = android.widget.LinearLayout.LayoutParams(-1, dp(3)).apply { topMargin = dp(4) } })
                content.addView(text("Darüber trägt dich deine Energie (Gestalten). Darunter kostet vieles viel Kraft und bringt wenig (Überleben). Das ist keine Wertung: Auch dort schützt du dich.", 13f, DIM, top = 6).apply { gravity = android.view.Gravity.CENTER })
                content.addView(android.view.View(this).apply { setBackgroundColor(GOLD); layoutParams = android.widget.LinearLayout.LayoutParams(-1, dp(3)).apply { topMargin = dp(6); bottomMargin = dp(2) } })
            }
            content.addView(levelChip(l) { startActivity(Intent(this, LevelActivity::class.java).putExtra("v", l.v)) })
        }
        hintBox()
    }
}

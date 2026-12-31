package de.autoknigge.stufen

import android.os.Bundle
import java.util.Calendar

class WirActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        page("Vom Ich zum Wir")
        content.addView(image(R.drawable.img_verbinden, 150))
        val w = Calendar.getInstance().get(Calendar.WEEK_OF_YEAR)
        content.addView(card(text("🌿 Wochenaufgabe", 16f, GOLD, true, 0), text(Life.weekly[w % Life.weekly.size], 16.5f, TEXT, top = 8),
            text("Die Aufgabe wechselt jede Woche. Auch wenig ist genug.", 12.5f, DIM, top = 8)))
        content.addView(text("Sieben Fähigkeiten für mehr Verbundenheit", 17f, GOLD, true, 16))
        Life.skills.forEach { (t, d) -> content.addView(card(text(t, 16f, TEXT, true, 0), text(d, 14.5f, DIM, top = 4))) }
        hintBox()
    }
}

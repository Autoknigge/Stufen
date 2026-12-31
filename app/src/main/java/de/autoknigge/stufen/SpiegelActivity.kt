package de.autoknigge.stufen

import android.os.Bundle

/** Der Spiegel anderer Menschen: sanfte Schattenarbeit ohne pauschale Deutung. */
class SpiegelActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        page("Der Spiegel")
        content.addView(image(R.drawable.img_schatten, 150))
        content.addView(text("Wenn dich jemand besonders ärgert, kann das etwas über dich erzählen. Es muss aber nicht. Prüfe nur mit offenen Fragen.", 15.5f, TEXT))
        val qs = listOf("Was genau stört mich?", "Welches Gefühl löst das in mir aus?", "Kenne ich einen ähnlichen Anteil von mir, vielleicht in kleinerer Form?", "Was könnte ich daraus über mich lernen?")
        qs.forEach { q -> content.addView(text(q, 17f, GOLD, true, 16)); content.addView(input("Meine Gedanken dazu …", 2)) }
        content.addView(card(
            text("Wichtig", 15f, GOLD, true, 0),
            text("Nicht jede Kritik an anderen ist Projektion. Manchmal verhält sich jemand wirklich unangemessen. Dann sind Klarheit und eine Grenze richtig. Die App liefert keine Deutung, sie stellt nur Fragen.", 14.5f, TEXT, top = 6)
        ))
        content.addView(text("Deine Antworten werden nicht gespeichert.", 12.5f, DIM, top = 8))
        hintBox()
    }
}

package de.autoknigge.stufen

import android.content.Intent
import android.os.Bundle

class SchwingungActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        page("Schwingung anheben")
        content.addView(image(R.drawable.img_stufen2, 160))
        content.addView(card(
            text("Ein Bild für deine innere Weite", 17f, GOLD, true, 0),
            text("„Schwingung“ ist hier eine Bildsprache für Stimmung und innere Weite. Du kannst sie nicht messen, aber du kannst spüren, ob du dich gerade eng oder weit fühlst. Es gibt keine Hertz-Zahl und keine Garantie. Die Übungen sind einfache Aufmerksamkeitsübungen.", 15f, TEXT, top = 8)
        ))
        content.addView(text("Der Weg in fünf Schritten", 18f, GOLD, true, 18))
        val steps = listOf(
            Triple("1. Innehalten", "Unterbrich, was du tust. Schon ein Moment Pause öffnet Raum.", "praesenz"),
            Triple("2. Atmen", "Länger ausatmen als einatmen. Das beruhigt den Körper.", "atmen"),
            Triple("3. Den Körper spüren", "Gehe mit der Aufmerksamkeit aus dem Kopf in den Körper. Dort bist du im Jetzt.", "innenkoerper"),
            Triple("4. Beobachten", "Nimm Gedanken und Gefühle wahr, ohne dich mit ihnen zu verwechseln.", "beobachter"),
            Triple("5. Annehmen", "Sage dem Moment innerlich Ja. Weniger Widerstand heißt oft mehr Weite.", "jetzt_ja")
        )
        steps.forEach { (t, d, id) ->
            content.addView(card(text(t, 17f, GOLD, true, 0), text(d, 15f, TEXT, top = 6),
                button("Übung starten", R.drawable.bg_tile_ocker) { startActivity(Intent(this, PracticeActivity::class.java).putExtra("id", id)) }))
        }
        content.addView(card(
            text("Im Alltag", 16f, GOLD, true, 0),
            text("• Nutze Wartezeiten als Übung.\n• Spüre beim Gehen deine Füße.\n• Lege vor dem Einschlafen kurz eine Hand aufs Herz und atme ruhig.\n• Wenn du dich eng fühlst: nicht kämpfen, nur bemerken.", 15f, TEXT, top = 8)
        ))
        content.addView(text("Ein Weg, kein Zwang: Auch enge Tage gehören dazu. Bei starker Belastung hilft ein Gespräch mit einem Arzt oder der Telefonseelsorge (0800 111 0 111).", 13f, DIM, top = 12))
        hintBox()
    }
}

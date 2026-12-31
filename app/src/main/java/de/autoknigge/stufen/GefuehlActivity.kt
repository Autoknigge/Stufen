package de.autoknigge.stufen

import android.content.Intent
import android.os.Bundle

/** Was liegt unter meinem Gefühl? Eine geführte Entdeckungsreise. */
class GefuehlActivity : BaseActivity() {
    private var feeling = ""
    private val answers = arrayOfNulls<String>(6)
    private val qs = listOf(
        "Was hat das Gefühl ausgelöst?" to "Kurz und sachlich: Was ist passiert?",
        "Was habe ich in diesem Moment gedacht?" to "Der Gedanke, der als Erstes kam.",
        "Was habe ich körperlich wahrgenommen?" to "Zum Beispiel Enge in der Brust, Hitze, Anspannung im Kiefer.",
        "Was könnte unter dem Gefühl liegen?" to "",
        "Was hätte ich in dieser Situation eigentlich gebraucht?" to "Zum Beispiel Respekt, Ruhe, Sicherheit, Verständnis, Unterstützung.",
        "Wie könnte ich jetzt bewusst handeln?" to "Ein kleiner, machbarer Schritt."
    )
    private val under = mapOf(
        "Wut" to "Enttäuschung, Angst, Hilflosigkeit, ein verletzter Wert, fehlender Respekt",
        "Angst" to "Unsicherheit, Verlustangst, das Bedürfnis nach Sicherheit oder Halt",
        "Traurigkeit" to "Verlust, Sehnsucht, unerfüllte Nähe, etwas, das dir wichtig war",
        "Scham" to "Angst, nicht dazuzugehören, Selbstkritik, der Wunsch nach Annahme",
        "Eifersucht" to "Angst, nicht genug zu sein, Verlustangst, Wunsch nach Nähe",
        "Überforderung" to "Zu viel auf einmal, fehlende Grenzen, Bedürfnis nach Ruhe und Pause",
        "Enttäuschung" to "Eine Erwartung, die sich nicht erfüllt hat, und ein Wunsch dahinter",
        "Einsamkeit" to "Bedürfnis nach Verbindung, gesehen und verstanden zu werden"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        page("Was liegt unter meinem Gefühl?")
        start()
    }

    private fun start() {
        content.removeAllViews()
        content.addView(image(R.drawable.img_gefuehl, 140))
        content.addView(text("Viele Gefühle sind die Spitze eines Eisbergs. Welches Gefühl ist gerade da?", 16f, TEXT))
        under.keys.forEach { f -> content.addView(button(f, R.drawable.bg_tile_gruen) { feeling = f; ask(0) }.apply { textSize = 16f; minHeight = dp(46); setTextColor(TEXT) }) }
        hintBox()
    }

    private fun ask(i: Int) {
        content.removeAllViews()
        content.addView(text("Frage ${i + 1} von ${qs.size} · $feeling", 13f, DIM, top = 0))
        content.addView(text(qs[i].first, 20f, GOLD, true, 6))
        if (i == 3) content.addView(card(text("Mögliche Hinweise zu „$feeling“", 14f, GOLD, true, 0), text(under[feeling] ?: "", 15f, TEXT, top = 6), text("Das sind nur Vorschläge. Du entscheidest, was stimmt.", 12.5f, DIM, top = 6)))
        val et = input(qs[i].second.ifEmpty { "Was könnte noch darunter liegen?" }).apply { setText(answers[i] ?: "") }
        content.addView(et)
        content.addView(button(if (i + 1 < qs.size) "Weiter" else "Zum Ergebnis") { answers[i] = et.text.toString().trim(); if (i + 1 < qs.size) ask(i + 1) else result() })
        if (i > 0) content.addView(text("‹ Zurück", 15f, GOLD, top = 10).apply { setPadding(dp(8), dp(8), dp(8), dp(8)); setOnClickListener { answers[i] = et.text.toString().trim(); ask(i - 1) } })
    }

    private fun result() {
        content.removeAllViews()
        content.addView(text("Dein Gefühl: $feeling", 20f, GOLD, true, 0))
        qs.forEachIndexed { i, q ->
            val a = answers[i].orEmpty()
            if (a.isNotEmpty()) content.addView(card(text(q.first, 14f, DIM, top = 0), text(a, 16f, TEXT, top = 4)))
        }
        content.addView(card(text("Ich bin nicht meine Gefühle. Ich kann sie wahrnehmen, verstehen und entscheiden, wie ich mit ihnen umgehe.", 16f, GOLD, true, 0)))
        content.addView(button("Als Text sichern / teilen", R.drawable.bg_tile_ocker) {
            val t = "Gefühl: $feeling\n" + qs.indices.filter { !answers[it].isNullOrEmpty() }.joinToString("\n") { qs[it].first + "\n" + answers[it] }
            startActivity(Intent.createChooser(Intent(Intent.ACTION_SEND).setType("text/plain").putExtra(Intent.EXTRA_TEXT, t), "Teilen"))
        })
        content.addView(button("Fertig") { finish() })
        content.addView(text("Wenn ein Gefühl dich dauerhaft überwältigt, hol dir bitte Unterstützung von einem Arzt oder einer Therapeutin. Die Telefonseelsorge: 0800 111 0 111.", 13f, DIM, top = 14))
    }
}

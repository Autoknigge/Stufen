package de.autoknigge.stufen

import android.os.Bundle
import android.os.CountDownTimer

/** Das Bewusstsein hinter dem Erleben: Beobachterposition. */
class BeobachterActivity : BaseActivity() {
    private var timer: CountDownTimer? = null
    private val steps = listOf(
        "Nimm wahr, was du gerade denkst." to "Du musst deine Gedanken nicht verändern. Beobachte lediglich, was auftaucht.",
        "Nimm wahr, was du gerade fühlst." to "Lass das Gefühl da sein. Du musst es weder festhalten noch wegschieben.",
        "Nimm deinen Körper wahr." to "Spüre deine Füße, deine Hände und deinen Atem.",
        "Bemerke das Wahrnehmen selbst." to "Für einen Augenblick musst du nichts erreichen, nichts erklären und nichts verbessern."
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        page("Das Bewusstsein hinter dem Erleben")
        overview()
    }

    override fun onDestroy() { timer?.cancel(); super.onDestroy() }

    private fun overview() {
        content.removeAllViews()
        content.addView(image(R.drawable.img_gefuehl, 140))
        content.addView(text("Wir erleben Gedanken, Gefühle, Körperempfindungen und Wahrnehmungen. Und wir können sie beobachten.", 16f, TEXT))
        content.addView(card(
            text("Was bleibt, wenn du aufhörst, dich mit deinen Gedanken zu beschäftigen?", 17f, GOLD, true, 0),
            button("Geführte Übung (4 Schritte)") { guided(0) }
        ))
        content.addView(text("Identifikation oder Beobachtung?", 18f, GOLD, true, 16))
        listOf(
            "Ich bin meine Angst." to "Ich nehme Angst wahr.",
            "Ich bin wütend." to "Wut entsteht in mir.",
            "Ich bin ein Versager." to "Ich habe gerade einen abwertenden Gedanken über mich.",
            "Ich muss mich verteidigen." to "Ich bemerke meinen Verteidigungsimpuls.",
            "Ich brauche Anerkennung." to "Ich erkenne mein Bedürfnis nach Anerkennung."
        ).forEach { (a, b) -> content.addView(card(text("Identifikation", 12f, DIM, top = 0), text(a, 15.5f, TEXT, top = 0), text("Beobachtung", 12f, DIM, top = 8), text(b, 15.5f, GOLD, true, 0))) }
        content.addView(text("Das bedeutet nicht, dass Gefühle unwirklich sind oder verschwinden sollen. Es bedeutet, dass du ihnen nicht vollständig ausgeliefert sein musst.", 14.5f, TEXT, top = 14))
        content.addView(text("Die fünf Schritte", 18f, GOLD, true, 16))
        listOf("1. Wahrnehmen" to "Was erlebe ich gerade?", "2. Unterscheiden" to "Ist es ein Gefühl, ein Gedanke oder eine Körperempfindung?",
            "3. Beobachten" to "Kann ich es wahrnehmen, ohne es sofort zu bewerten?", "4. Raum geben" to "Kann ich es zulassen, ohne automatisch zu reagieren?",
            "5. Zurückkehren" to "Wie fühlt es sich an, einfach gegenwärtig zu sein?"
        ).forEach { (a, b) -> content.addView(card(text(a, 16f, TEXT, true, 0), text(b, 14.5f, DIM, top = 2))) }
        content.addView(card(
            text("Ein Hinweis", 14f, GOLD, true, 0),
            text("Das ist eine Übungsperspektive aus der Achtsamkeit und der Philosophie, keine wissenschaftliche Behauptung. Wenn sich die Übung unwirklich, abgetrennt oder beängstigend anfühlt, höre auf, öffne die Augen und spüre deine Füße. Bei Beschwerden hole bitte ärztliche Hilfe.", 13.5f, TEXT, top = 6)
        ))
        hintBox()
    }

    private fun guided(i: Int) {
        timer?.cancel(); content.removeAllViews()
        content.addView(text("${i + 1} / ${steps.size}", 15f, GOLD, true, 0).apply { gravity = android.view.Gravity.CENTER })
        content.addView(text("Was bleibt, wenn du aufhörst, dich mit deinen Gedanken zu beschäftigen?", 13.5f, DIM, top = 10).apply { gravity = android.view.Gravity.CENTER })
        content.addView(text(steps[i].first, 24f, TEXT, true, 28).apply { gravity = android.view.Gravity.CENTER })
        content.addView(text(steps[i].second, 17f, TEXT, top = 14).apply { gravity = android.view.Gravity.CENTER })
        val clock = text("30", 36f, GOLD, true, 24).apply { gravity = android.view.Gravity.CENTER }
        content.addView(clock)
        timer = object : CountDownTimer(30000, 1000) {
            override fun onTick(ms: Long) { clock.text = "${ms / 1000}" }
            override fun onFinish() { clock.text = "✓" }
        }.start()
        content.addView(button(if (i + 1 < steps.size) "Weiter" else "Abschließen") { if (i + 1 < steps.size) guided(i + 1) else done() })
        content.addView(text("Beende die Übung jederzeit mit der Zurück-Taste.", 12.5f, DIM, top = 10).apply { gravity = android.view.Gravity.CENTER })
    }

    private fun done() {
        timer?.cancel(); content.removeAllViews()
        content.addView(card(
            text("Danke dir.", 20f, GOLD, true, 0),
            text("Du bist nicht nur das, was du denkst, fühlst und erlebst. Du kannst dein eigenes Erleben bewusst wahrnehmen und dadurch freier mit dir selbst und der Welt umgehen.", 16.5f, TEXT, top = 10)
        ))
        content.addView(button("Fertig") { finish() })
    }
}

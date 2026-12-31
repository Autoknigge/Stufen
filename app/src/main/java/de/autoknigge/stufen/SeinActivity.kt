package de.autoknigge.stufen

import android.os.Bundle
import android.os.CountDownTimer
import android.view.Gravity

/** Kernmodul: Zurück zum Sein. */
class SeinActivity : BaseActivity() {
    private var timer: CountDownTimer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        page("Zurück zum Sein")
        hub()
    }

    override fun onDestroy() { timer?.cancel(); super.onDestroy() }

    private fun start(speak: Boolean = false) {
        timer?.cancel(); content.removeAllViews()
        content.post { content.addView(voiceToggle(), 0); if (speak) speakScreen() }
    }

    private fun back() = text("‹ Zurück zur Übersicht", 14f, GOLD, top = 14).apply { gravity = Gravity.CENTER; setPadding(dp(8), dp(10), dp(8), dp(10)); setOnClickListener { hub() } }

    private fun clock(s: Int): android.widget.TextView {
        val c = text("$s", 32f, GOLD, true, 14).apply { gravity = Gravity.CENTER }
        timer = object : CountDownTimer(s * 1000L, 1000) {
            override fun onTick(ms: Long) { c.text = "${ms / 1000}" }
            override fun onFinish() { c.text = "✓" }
        }.start()
        return c
    }

    private fun hub() {
        start()
        content.addView(image(R.drawable.img_stufen2, 140, 0))
        content.addView(text("Wer bin ich, wenn ich für einen Augenblick aufhöre, mich mit meinen Gedanken, Gefühlen und meiner Geschichte zu identifizieren?", 19f, GOLD, true, 8).apply { gravity = Gravity.CENTER })
        content.addView(card(
            text("Du musst nicht werden, was du bereits bist.", 17f, TEXT, true, 0),
            text("Gedanken kommen und gehen. Gefühle entstehen und vergehen. Der Körper verändert sich. Rollen wechseln. Was bleibt, ist das Wahrnehmen, in dem all das stattfindet.", 15.5f, TEXT, top = 8)
        ))
        content.addView(card(
            text("Ein ehrlicher Hinweis", 14f, GOLD, true, 0),
            text("Das ist eine spirituell-philosophische Grundannahme dieser App, keine wissenschaftlich nachgewiesene Aussage über das Wesen des Bewusstseins. Du musst sie nicht glauben. Prüfe sie an deiner eigenen Erfahrung.", 13.5f, TEXT, top = 6)
        ))
        content.addView(button("Die fünf Erkenntnisschritte") { step(0) })
        content.addView(button("Die größte Verwechslung", R.drawable.bg_tile_ocker) { verwechslung() })
        content.addView(button("Du hast einen Körper. Bist du dein Körper?", R.drawable.bg_tile_gruen) { koerper(0) }.apply { setTextColor(TEXT) })
        content.addView(button("Das Ego verstehen", R.drawable.bg_tile_ocker) { ego() })
        content.addView(button("Die vier Ebenen der App", R.drawable.bg_tile_gruen) { ebenen() }.apply { setTextColor(TEXT) })
        content.addView(button("Das Leitbild") { leitbild() })
        hintBox()
    }

    private val steps = listOf(
        Triple("Ich bemerke meine Gedanken.", "Gedanken tauchen auf, ohne dass du sie rufst. Schau eine halbe Minute zu, wie sie kommen und gehen, wie Wolken.", "Welcher Gedanke war gerade da?"),
        Triple("Gedanken sind nicht automatisch wahr.", "Ein Gedanke ist ein Gedanke. „Ich bin nicht gut genug“ ist kein Urteil über dich, sondern ein Satz, der gerade in deinem Erleben erscheint. Du darfst ihn prüfen, bevor du ihm glaubst.", "Welchen Gedanken nimmst du heute oft zu ernst?"),
        Triple("Ich nehme Gefühle wahr, ohne mich ganz mit ihnen gleichzusetzen.", "Statt „Ich bin Angst“ kannst du sagen: „Da ist Angst.“ Das Gefühl darf da sein. Du bist weiter als das Gefühl.", "Welches Gefühl ist gerade da, und wo im Körper?"),
        Triple("Ich erkenne meinen Körper als Instrument.", "Dein Körper ist dein Zugang zur Welt, dein vorübergehendes Zuhause. Du darfst ihn pflegen und schätzen und musst ihn doch nicht mit dir gleichsetzen.", "Was kann dein Körper heute für dich tun?"),
        Triple("Ich ruhe in der Wahrnehmung des Seins.", "Lass alle Selbstbeschreibungen für einen Augenblick los. Du musst nichts sein und nichts darstellen. Bemerke nur, dass du da bist und wahrnimmst.", "Wie fühlt sich das an, einfach da zu sein?")
    )

    private fun step(i: Int) {
        start(true)
        val s = steps[i]
        content.addView(text((0 until steps.size).joinToString("  ") { if (it <= i) "●" else "○" }, 14f, GOLD, top = 0).apply { gravity = Gravity.CENTER })
        content.addView(text("Schritt ${i + 1} von ${steps.size}", 13f, DIM, top = 6).apply { gravity = Gravity.CENTER })
        content.addView(text(s.first, 23f, GOLD, true, 14).apply { gravity = Gravity.CENTER })
        content.addView(card(text(s.second, 17f, TEXT, top = 0).apply { setLineSpacing(0f, 1.2f) }))
        content.addView(text(s.third, 16f, GOLD, true, 10).apply { gravity = Gravity.CENTER })
        content.addView(clock(30))
        content.addView(button(if (i + 1 < steps.size) "Weiter" else "Abschließen") { if (i + 1 < steps.size) step(i + 1) else fertig() })
        content.addView(back())
    }

    private fun fertig() {
        start(true)
        content.addView(card(
            text("Danke dir.", 22f, GOLD, true, 0),
            text("Du musst nicht werden, was du bereits bist. Es genügt, die Verwechslungen zu bemerken, die dich davon ablenken. Komm gern täglich für einen Moment hierher zurück.", 17f, TEXT, top = 10)
        ))
        content.addView(button("Zur Übersicht") { hub() })
    }

    private fun verwechslung() {
        start()
        content.addView(text("Die größte Verwechslung", 22f, GOLD, true, 0))
        content.addView(text("Wir halten uns für das, was wir erleben, statt zu bemerken, dass wir das Erleben wahrnehmen.", 16f, TEXT))
        content.addView(card(
            text("Ein Beispiel", 14f, GOLD, true, 0),
            text("Der Gedanke „Ich bin nicht gut genug“ wird nicht als vorübergehender Gedanke erkannt, sondern als Wahrheit über das eigene Dasein.\n\nDaraus können entstehen: Minderwertigkeitsgefühle, Angst vor Ablehnung, Rechtfertigungsdrang, Anpassung, Kontrollverhalten.\n\nAusgangspunkt war nur ein Gedanke.", 15.5f, TEXT, top = 6)
        ))
        content.addView(text("Von der Identifikation zur neuen Perspektive", 17f, GOLD, true, 14))
        listOf(
            "Ich bin meine Gedanken." to "Gedanken erscheinen in meinem Erleben.",
            "Ich bin meine Angst." to "Ich nehme Angst wahr.",
            "Ich bin meine Vergangenheit." to "Meine Vergangenheit ist Teil meiner Erfahrung.",
            "Ich muss meine Identität verteidigen." to "Meine Identität ist eine Vorstellung von mir.",
            "Ich muss alles kontrollieren." to "Ich kann lernen, dem Leben mehr Raum zu geben.",
            "Ich muss etwas darstellen." to "Mein Sein braucht keine Darstellung."
        ).forEach { (a, b) -> content.addView(card(text("Bisher", 12f, DIM, top = 0), text(a, 15.5f, TEXT, top = 0), text("Neue Perspektive", 12f, DIM, top = 8), text(b, 15.5f, GOLD, true, 0))) }
        content.addView(back())
    }

    private val qs = listOf(
        "Kannst du deinen Körper wahrnehmen, jetzt gerade?",
        "Kannst du beobachten, wie er sich verändert, im Lauf des Tages und der Jahre?",
        "Bist du heute derselbe Mensch wie vor 20 Jahren?",
        "Was ist in dir gleich geblieben, obwohl sich dein Körper verändert hat?",
        "Was bleibt, wenn du deine gewohnten Selbstbeschreibungen für einen Moment beiseitelässt?"
    )

    private fun koerper(i: Int) {
        start(true)
        if (i == 0) {
            content.addView(text("Du hast einen Körper. Aber bist du dein Körper?", 22f, GOLD, true, 0).apply { gravity = Gravity.CENTER })
            content.addView(text("Der Körper ist kein Feind und nichts, das man überwinden müsste. Er ist dein vorübergehendes Instrument und dein Zugang zur Welt. Du wirst eingeladen, selbst zu erforschen. Die App gibt keine Antwort vor.", 15.5f, TEXT, top = 12))
        }
        content.addView(text("Frage ${i + 1} von ${qs.size}", 13f, DIM, top = 14).apply { gravity = Gravity.CENTER })
        content.addView(text(qs[i], 21f, TEXT, true, 10).apply { gravity = Gravity.CENTER })
        content.addView(input("Meine Gedanken dazu (wird nicht gespeichert) …", 3))
        content.addView(button(if (i + 1 < qs.size) "Nächste Frage" else "Fertig") { if (i + 1 < qs.size) koerper(i + 1) else hub() })
        content.addView(back())
    }

    private fun ego() {
        start()
        content.addView(text("Das Ego verstehen", 22f, GOLD, true, 0))
        content.addView(text("Das Ego ist kein Feind. Es ist die Struktur, über die wir uns als bestimmte Person erleben: unsere Geschichte, Rollen, Überzeugungen, Abgrenzungen und Selbstbilder.\n\nProblematisch wird es, wenn wir glauben, ausschließlich diese Identität zu sein.", 16f, TEXT))
        content.addView(card(
            text("Sätze, die du vielleicht kennst", 14f, GOLD, true, 0),
            text("Ich muss Recht haben.\nIch muss besser sein.\nIch darf keine Schwäche zeigen.\nIch brauche Anerkennung.\nIch muss mich verteidigen.\nIch darf nicht verlieren.", 16f, TEXT, top = 6)
        ))
        content.addView(card(
            text("Die Frage", 14f, GOLD, true, 0),
            text("Wer wäre ich in diesem Moment, wenn ich diesen Gedanken nicht für meine Identität halten würde?", 19f, GOLD, true, 6)
        ))
        content.addView(text("Den Ego-Check findest du unter Selbsterkenntnis.", 13.5f, DIM, top = 10))
        content.addView(back())
    }

    private fun ebenen() {
        start()
        content.addView(text("Die vier Ebenen", 22f, GOLD, true, 0))
        listOf(
            "1. Das Sein erkennen" to "Ich bin nicht meine Gedanken, Gefühle und körperlichen Veränderungen.",
            "2. Das Ego durchschauen" to "Identifikationen, Ängste, Schatten, Projektionen und automatische Reaktionen erkennen.",
            "3. Bewusstheit entwickeln" to "Die 17 Stufen, emotionale Entwicklung, innere Freiheit, vertikale und horizontale Entwicklung.",
            "4. Bewusstheit verkörpern" to "Mitgefühl, Beziehungen, Kommunikation, Verantwortung und bewusstes Handeln im Alltag."
        ).forEach { (a, b) -> content.addView(card(text(a, 17f, GOLD, true, 0), text(b, 15f, TEXT, top = 4))) }
        content.addView(card(text("Die Entwicklung führt nicht zu etwas, das wir noch nicht sind. Sie führt uns zu einer Erkenntnis dessen, was wir immer schon waren.\n\nDie Skala beschreibt Veränderungen unserer inneren Erfahrungs- und Wahrnehmungsweise, nicht den Wert oder die Vollständigkeit deines Seins.", 15.5f, TEXT, top = 0)))
        content.addView(back())
    }

    private fun leitbild() {
        start(true)
        content.addView(card(
            text("Unser Körper ist unser vorübergehendes Zuhause, das Instrument, durch das wir das Leben erfahren und gestalten.", 17f, TEXT, top = 0),
            text("Bewusstheit bedeutet nicht nur, sich weiterzuentwickeln. Sie bedeutet auch, sich an das zu erinnern, was jenseits der eigenen Vorstellungen liegt.", 17f, TEXT, top = 12),
            text("Es geht nicht darum, jemand anderes zu werden. Es geht darum, immer weniger mit dem verwechselt zu werden, was wir nicht sind.", 17f, TEXT, top = 12),
            text("Erkenne das Sein. Durchschaue die Identifikation. Erlebe das Leben bewusst.", 18f, GOLD, true, 14)
        ))
        content.addView(text("Eine Einladung zur Selbsterkenntnis, keine Selbstoptimierung.", 13.5f, DIM, top = 8).apply { gravity = Gravity.CENTER })
        content.addView(back())
    }
}

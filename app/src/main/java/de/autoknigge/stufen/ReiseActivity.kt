package de.autoknigge.stufen

import android.content.Intent
import android.os.Bundle
import android.view.Gravity

/** Die Reise: eine ruhige Lese-Erfahrung zum Kern der App. */
class ReiseActivity : BaseActivity() {
    class P(val title: String, val body: String, val img: Int = 0)

    private val pages = listOf(
        P("Du erlebst", "Gerade jetzt denkst du etwas. Du fühlst etwas. Dein Körper meldet sich, vielleicht mit Wärme, Enge oder Müdigkeit.\n\nGedanken, Gefühle und Empfindungen: Das alles gehört zu deinem Erleben."),
        P("Und du kannst es bemerken", "Du kannst feststellen:\n„Da ist Anspannung.“\n„Da ist ein Gedanke.“\n„Da ist Ärger.“\n\nDu kannst dein Erleben wahrnehmen.", R.drawable.img_gefuehl),
        P("Wer bemerkt das?", "Das Bemerken ist selbst kein Gedanke und kein Gefühl. Es ist still, wach und einfach da.\n\nDu kannst es das Wahrnehmen nennen, oder Bewusstsein. Es nimmt Gedanken wahr, wie ein Raum, in dem alles stattfindet."),
        P("Ohne festen Mittelpunkt", "Wenn du genau hinschaust, findest du dort keine feste Figur. Kein Ich als Punkt, den man greifen könnte.\n\nDas Wahrnehmen ist weit und hat keinen Rand. Du kannst es nicht festhalten, aber du kannst es erleben.\n\nDas ist eine Betrachtungsweise aus Achtsamkeit und Philosophie. Prüfe sie an deiner eigenen Erfahrung."),
        P("Zu Gast im Körper", "Dein Körper verändert sich. Gedanken kommen und gehen. Gefühle entstehen und vergehen. Rollen wechseln, Überzeugungen wandeln sich.\n\nDu kannst deinen Körper als dein vorübergehendes Zuhause sehen, als Instrument, durch das du das Leben erfährst. Du musst ihn nicht ablehnen. Du musst dich nur nicht mit ihm gleichsetzen.\n\nDas ist eine Grundannahme dieser App, die du an deiner Erfahrung prüfen darfst."),
        P("Wenn wir verschmelzen", "Meist verschmelzen wir mit dem, was wir erleben:\n„Ich bin ängstlich.“\n„Ich bin ein Versager.“\n„Ich muss mich verteidigen.“\n\nDann bestimmt der Moment, wer wir sind. Aus Beobachtung wird ein anderer Satz:\n„Da ist Angst.“\n„Ich habe gerade einen abwertenden Gedanken.“\n„Ich bemerke meinen Verteidigungsimpuls.“"),
        P("Nicht weg, sondern frei", "Gefühle sind nicht unwirklich. Sie sollen nicht verschwinden.\n\nDu musst ihnen nur nicht vollständig ausgeliefert sein. Zwischen Reiz und Reaktion entsteht ein kleiner Raum. In diesem Raum liegt deine Freiheit."),
        P("Zwei Richtungen", "Horizontal verändern wir unser Leben: Erfahrungen, Beziehungen, Handlungen.\n\nVertikal verändern wir unsere Wahrnehmung: erkennen, verstehen, verwandeln.\n\nDu kannst dein Leben verändern, ohne dich selbst zu erkennen. Du kannst dich selbst erkennen, ohne dein Leben zu verändern.\n\nWirkliche Entwicklung beginnt dort, wo beides zusammenkommt.", R.drawable.img_stufen2),
        P("Wo die Skala hineinpasst", "Die 17 Stufen beschreiben, wie sich dein Zustand gerade anfühlt, wie eine Landkarte.\n\nDu bist nicht die Stelle auf der Karte. Du bist die, die sie anschaut. Heute stehst du hier, morgen woanders.\n\nDie Entwicklung führt nicht zu etwas, das du noch nicht bist. Sie führt zur Erkenntnis dessen, was du immer schon warst.\n\nDie Skala gibt Orientierung. Sie ist keine Rangordnung und kein Maß für deinen Wert.", R.drawable.img_stufen),
        P("Du bist mehr", "Du bist nicht nur das, was du denkst, fühlst und erlebst.\n\nDu kannst lernen, dein eigenes Erleben bewusst wahrzunehmen und dadurch freier mit dir selbst und der Welt umzugehen."),
        P("Zurück zum Sein", "Du musst nicht werden, was du bereits bist. Es geht darum, immer weniger mit dem verwechselt zu werden, was du nicht bist.\n\nDie Frage, die dich begleiten kann:\n„Wer bin ich, wenn ich für einen Augenblick aufhöre, mich mit meinen Gedanken, Gefühlen und meiner Geschichte zu identifizieren?“"),
        P("Spüre es kurz", "Atme einmal langsam aus.\nSpüre deine Füße.\nBemerke, dass du bemerkst.\n\nMehr ist es nicht. Alles Weitere sind Übungen, die du jederzeit wiederholen kannst.")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        page("Die Reise")
        show(0)
    }

    private fun show(i: Int) {
        content.removeAllViews()
        val p = pages[i]
        content.addView(text((0 until pages.size).joinToString(" ") { if (it == i) "●" else "○" }, 12f, GOLD, top = 0).apply { gravity = Gravity.CENTER })
        if (p.img != 0) content.addView(image(p.img, 150, 12))
        content.addView(text(p.title, 25f, GOLD, true, 18).apply { gravity = Gravity.CENTER })
        content.addView(card(text(p.body, 18f, TEXT, top = 4).apply { setLineSpacing(0f, 1.25f) }))
        if (i + 1 < pages.size) {
            content.addView(button("Weiter") { show(i + 1) })
        } else {
            content.addView(button("Die fünf Übungen") { startActivity(Intent(this, BeobachterActivity::class.java)); finish() })
            content.addView(button("Zum Start", R.drawable.bg_tile_ocker) { finish() })
        }
        if (i > 0) content.addView(text("‹ Zurück", 15f, GOLD, top = 12).apply { gravity = Gravity.CENTER; setPadding(dp(8), dp(10), dp(8), dp(10)); setOnClickListener { show(i - 1) } })
        content.addView(text("Eine Einladung zum Nachspüren, keine Lehre und keine Diagnose.", 12f, DIM, top = 14).apply { gravity = Gravity.CENTER })
        content.addView(voiceToggle())
        speakScreen()
    }
}

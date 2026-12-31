package de.autoknigge.stufen

import android.os.Bundle

class EntwicklungActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        page("Wie entwickelt sich Bewusstsein?")
        content.addView(image(R.drawable.img_stufen2, 160))
        fun mid(t: String) = text(t, 26f, GOLD, true, 8).apply { gravity = android.view.Gravity.CENTER }
        content.addView(text("Zwei Dimensionen – eine Bewusstheit", 22f, GOLD, true, 18).apply { gravity = android.view.Gravity.CENTER })
        content.addView(card(
            text("VERTIKALE ENTWICKLUNG", 18f, TEXT, true, 0).apply { gravity = android.view.Gravity.CENTER },
            text("Wie verändert sich meine Wahrnehmung und mein innerer Entwicklungsstand?", 14.5f, DIM, top = 8).apply { gravity = android.view.Gravity.CENTER },
            mid("↑"),
            text("Erkennen – Verstehen – Transformieren", 16.5f, TEXT, true, 4).apply { gravity = android.view.Gravity.CENTER }
        ))
        content.addView(mid("+"))
        content.addView(card(
            text("HORIZONTALE ENTWICKLUNG", 18f, TEXT, true, 0).apply { gravity = android.view.Gravity.CENTER },
            text("Wie entwickle ich mich in meinem konkreten Leben?", 14.5f, DIM, top = 8).apply { gravity = android.view.Gravity.CENTER },
            mid("→"),
            text("Erfahrungen – Beziehungen – Handlungen", 16.5f, TEXT, true, 4).apply { gravity = android.view.Gravity.CENTER }
        ))
        content.addView(mid("↓"))
        content.addView(card(
            text("DIE BEWUSSTE WAHRNEHMUNG", 18f, GOLD, true, 0).apply { gravity = android.view.Gravity.CENTER },
            text("Die Fähigkeit, das eigene Erleben wahrzunehmen, ohne sich vollständig damit zu identifizieren.", 16.5f, TEXT, top = 8).apply { gravity = android.view.Gravity.CENTER }
        ))
        content.addView(card(
            text("Horizontal: mein Leben gestalten", 17f, GOLD, true, 0),
            text("Ich lerne mehr, kann mehr, erreiche mehr. Ich bewege mich innerhalb meiner bisherigen Vorstellung von mir und der Welt: Wissen, Fähigkeiten, Beruf, Erfolg.", 15f, TEXT, top = 6)
        ))
        content.addView(card(
            text("Vertikal: meine Perspektive verändern", 17f, GOLD, true, 0),
            text("Ich verändere, wie ich wahrnehme:\n• Überzeugungen hinterfragen\n• Die Identifikation mit dem Ego erkennen\n• Automatische Reaktionen durchschauen\n• Mir selbst mit mehr Abstand begegnen\n• Mehr innere Freiheit gewinnen\n• Die Welt weniger durch eigene Erwartungen sehen", 15f, TEXT, top = 6)
        ))
        content.addView(card(
            text("Beides ist unabhängig", 16f, GOLD, true, 0),
            text("Ein Mensch kann hochgebildet und erfolgreich sein und trotzdem aus Angst, Anerkennungsbedürfnis oder Kontrollzwang handeln. Persönliche Entwicklung und Bewusstseinsentwicklung sind nicht dasselbe.", 15f, TEXT, top = 6),
            text("Du kannst dein Leben verändern, ohne dich selbst zu erkennen. Du kannst dich selbst erkennen, ohne dein Leben zu verändern. Wirkliche Entwicklung beginnt dort, wo beides zusammenkommt.", 15f, GOLD, true, 10)
        ))
        content.addView(text("Die Landkarte der App", 18f, GOLD, true, 18))
        listOf(
            "Bewusstseinsskala" to "Wo stehe ich gerade?",
            "Vertikale Entwicklung" to "Wie verändert sich meine Wahrnehmung?",
            "Horizontale Entwicklung" to "Wie gestalte ich mein Leben?",
            "Beobachterposition" to "Wer nimmt mein Erleben wahr?",
            "Schattenarbeit" to "Was möchte ich an mir nicht erkennen?",
            "Menschlichkeit" to "Wie begegne ich anderen?"
        ).forEach { (a, q) -> content.addView(card(text(a, 16f, TEXT, true, 0), text(q, 15f, GOLD, top = 2))) }
        content.addView(text("Die Stufenskala beantwortet die Frage nach dem momentanen inneren Zustand. Sie ist nur eine Orientierung innerhalb eines größeren Entwicklungsverständnisses.", 13.5f, DIM, top = 12))
        hintBox()
    }
}

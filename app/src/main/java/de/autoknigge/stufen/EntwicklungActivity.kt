package de.autoknigge.stufen

import android.os.Bundle

class EntwicklungActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        page("Wie entwickelt sich Bewusstsein?")
        content.addView(image(R.drawable.img_stufen2, 160))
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

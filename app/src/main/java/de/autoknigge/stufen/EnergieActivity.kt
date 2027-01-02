package de.autoknigge.stufen

import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import android.view.Gravity

/** Energie-Landkarte: Überblick über Energiearbeit und vier Übungen zum Selbsterleben. */
class EnergieActivity : BaseActivity() {
    private var timer: CountDownTimer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        page("Energie-Landkarte")
        hub()
    }

    override fun onDestroy() { timer?.cancel(); super.onDestroy() }

    private fun start() { timer?.cancel(); content.removeAllViews() }

    private fun back() = text("‹ Zurück zur Übersicht", 14f, GOLD, top = 14).apply {
        gravity = Gravity.CENTER; setPadding(dp(8), dp(10), dp(8), dp(10)); setOnClickListener { hub() }
    }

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
        content.addView(image(R.drawable.img_stufen, 140, 0))
        content.addView(text("Energiearbeit ist ein Sammelbegriff für Praktiken, die davon ausgehen, dass der Mensch neben dem Körper ein energetisches System besitzt: Lebensenergie, Qi, Prana, Aura, feinstofflicher Körper. Hier lernst du die wichtigsten Ansätze kennen und kannst vier einfache Übungen selbst erleben.", 15.5f, TEXT).apply { setLineSpacing(0f, 1.15f) })
        content.addView(button("Die Grundannahmen") { annahmen() })
        content.addView(button("Die wichtigsten Techniken", R.drawable.bg_tile_ocker) { techniken() })
        content.addView(button("Die sieben Chakren", R.drawable.bg_tile_gruen) { chakren() }.apply { setTextColor(TEXT) })
        content.addView(text("Übungen zum Selbsterleben", 18f, GOLD, true, 18))
        content.addView(button("1  Handauflegen") { ex("Handauflegen", "Eine einfache Form des Healing Touch: Du legst dir selbst die Hände auf und spürst, was geschieht.",
            listOf("Setze oder lege dich bequem hin und atme zweimal aus.", "Lege eine Hand auf dein Herz und die andere auf den Bauch.", "Spüre Wärme, Druck, Pulsieren oder deinen Atem unter den Händen.", "Lass die Hände einfach ruhen, ohne etwas zu wollen.", "Nimm wahr, was sich verändert, und lass es sein."), 90) })
        content.addView(button("2  Chakra-Spürreise", R.drawable.bg_tile_ocker) { reise(0) })
        content.addView(button("3  Atem und Visualisierung", R.drawable.bg_tile_gruen) { ex("Atem und Visualisierung", "Mit dem Atem Energie sammeln und loslassen.",
            listOf("Atme langsam ein und stell dir vor, wie helles, warmes Licht in dich strömt.", "Lass es sich beim Einatmen im ganzen Körper ausbreiten.", "Atme aus und stell dir vor, wie Anspannung als Dunst den Körper verlässt.", "Wiederhole das ruhig, jeden Atemzug ein wenig weicher.", "Bemerke zum Schluss die Ruhe, die zurückbleibt."), 90) }.apply { setTextColor(TEXT) })
        content.addView(button("4  Raum klären", R.drawable.bg_tile_ocker) { ex("Raum klären (Aura)", "Die Aura gilt in der Energiearbeit als das Feld um den Körper. Mit einer inneren Geste kannst du dir einen klaren Raum schaffen.",
            listOf("Stehe aufrecht, die Füße am Boden.", "Streiche mit den Händen langsam von Kopf bis Fuß an deinem Körper entlang, ohne ihn zu berühren.", "Stell dir vor, wie alles Belastende abgestreift wird und zu Boden fällt.", "Schüttle die Hände aus, als würdest du etwas abwerfen.", "Atme tief ein und stell dir einen klaren, ruhigen Raum um dich vor."), 60) })
        content.addView(text("Wohin das führen kann: Nach einer Übung kannst du in der Tiefen Gefühlsarbeit weiter in die Stille und den Frieden gehen.", 13.5f, DIM, top = 14))
        content.addView(button("Zur Tiefen Gefühlsarbeit", R.drawable.bg_tile_gruen) { startActivity(Intent(this, TiefeActivity::class.java)) }.apply { setTextColor(TEXT) })
        hintBox()
    }

    private fun annahmen() {
        start()
        content.addView(text("Die Grundannahmen", 22f, GOLD, true, 0))
        listOf(
            "Der Mensch hat neben dem physischen Körper ein energetisches Feld (Aura) und Energiezentren (Chakren).",
            "Energie fließt in Bahnen, die Meridiane oder Nadis heißen.",
            "Störungen oder Blockaden in diesem Fluss können sich, so die Vorstellung, als Beschwerden zeigen.",
            "Der Praktizierende kann diese Energie wahrnehmen, lenken oder verstärken."
        ).forEachIndexed { i, s -> content.addView(card(text("${i + 1}. $s", 16f, TEXT, top = 0))) }
        content.addView(text("So beschreiben es die Anhänger dieser Praktiken.", 13.5f, DIM, top = 10))
        content.addView(back())
    }

    private fun techniken() {
        start()
        content.addView(text("Die wichtigsten Techniken", 22f, GOLD, true, 0))
        listOf(
            Triple("Handauflegen / Healing Touch", "Hände werden auf oder knapp über dem Körper gehalten, um Energie zu übertragen oder zu harmonisieren.", "Wohlbefinden, Entspannung"),
            Triple("Reiki", "Japanische Methode, bei der „universelle Lebensenergie“ durch den Praktizierenden fließt, mit festen Handpositionen.", "Stressabbau, Entspannung"),
            Triple("Aura-Arbeit", "Wahrnehmen und „Reinigen“ des Feldes um den Körper, etwa durch Streichen oder Visualisierung.", "Klärung, Schutz"),
            Triple("Chakra-Arbeit", "Aufmerksamkeit auf die sieben Hauptenergiezentren, die „ausbalanciert“ werden.", "Emotionale Themen"),
            Triple("Meridian-Arbeit / Akupressur", "Stimulation von Energiepunkten und -bahnen, ähnlich der Traditionellen Chinesischen Medizin, aber ohne Nadeln.", "Energiefluss"),
            Triple("Atemtechniken und Visualisierung", "Bewusste Atmung und innere Bilder, um Energie zu lenken oder zu verstärken.", "Meditation"),
            Triple("Pendeln / Dowsing", "Ein Pendel dient zur „Abfrage“ von Zuständen oder als Entscheidungshilfe.", "Entscheidungen"),
            Triple("Kristall- und Steinarbeit", "Kristallen werden bestimmte energetische Eigenschaften zugeschrieben.", "Unterstützung anderer Techniken")
        ).forEach { (a, b, c) -> content.addView(card(text(a, 16.5f, GOLD, true, 0), text(b, 15f, TEXT, top = 4), text("Typisch: $c", 13f, DIM, top = 6))) }
        content.addView(text("Weitere Formen", 17f, GOLD, true, 14))
        content.addView(card(text("Prana Healing (Pranic Healing), Quantum Touch, Therapeutic Touch, schamanische Energiearbeit (Trommeln, Räucherungen, Seelenrückholung) und Bioenergetik, ein körperorientierter Ansatz nach Alexander Lowen.", 15f, TEXT, top = 0)))
        content.addView(text("Die Beschreibungen geben wieder, wie diese Praktiken selbst verstanden werden.", 13.5f, DIM, top = 10))
        content.addView(back())
    }

    private class Chakra(val name: String, val ort: String, val thema: String, val spuer: String)

    private val chakras = listOf(
        Chakra("Wurzel-Chakra", "Beckenboden, Basis der Wirbelsäule", "Sicherheit, Verwurzelung, Körper", "Spüre den Kontakt zum Boden, das Gewicht deines Beckens und das Getragensein."),
        Chakra("Sakral-Chakra", "Unterbauch", "Lebendigkeit, Gefühle, Genuss", "Spüre Wärme und Bewegung im Unterbauch. Lass den Atem dort weich fließen."),
        Chakra("Solarplexus-Chakra", "Oberbauch", "Kraft, Wille, Selbstwert", "Spüre den Raum über dem Nabel, Wärme oder Spannung, und lass ihn weich werden."),
        Chakra("Herz-Chakra", "Mitte der Brust", "Mitgefühl, Liebe, Verbundenheit", "Spüre dein Herz, die Weite in der Brust. Lass Wärme dort entstehen."),
        Chakra("Hals-Chakra", "Kehle", "Ausdruck, Wahrheit", "Spüre die Kehle, den Nacken, den Kiefer. Lass alles weich werden."),
        Chakra("Stirn-Chakra (Drittes Auge)", "Stirnmitte", "Einsicht, Klarheit", "Spüre den Raum zwischen den Augenbrauen. Lass den Blick nach innen ruhen."),
        Chakra("Kronen-Chakra", "Scheitel", "Weite, Verbundenheit", "Spüre den höchsten Punkt des Kopfes. Lass Weite über dir entstehen.")
    )

    private fun chakren() {
        start()
        content.addView(text("Die sieben Chakren", 22f, GOLD, true, 0))
        content.addView(text("Traditionell werden sieben Energiezentren entlang der Wirbelsäule beschrieben. Hier die üblichen Zuordnungen:", 15f, TEXT))
        chakras.forEachIndexed { i, c -> content.addView(card(text("${i + 1}. ${c.name}", 17f, GOLD, true, 0), text(c.ort, 13.5f, DIM, top = 2), text("Thema: ${c.thema}", 15f, TEXT, top = 4))) }
        content.addView(button("Chakra-Spürreise starten") { reise(0) })
        content.addView(back())
    }

    private fun reise(i: Int) {
        start()
        val c = chakras[i]
        content.addView(text((0 until chakras.size).joinToString(" ") { if (it <= i) "●" else "○" }, 14f, GOLD, top = 0).apply { gravity = Gravity.CENTER })
        content.addView(text("Chakra-Spürreise ${i + 1} von ${chakras.size}", 13f, DIM, top = 6).apply { gravity = Gravity.CENTER })
        content.addView(text(c.name, 24f, GOLD, true, 10).apply { gravity = Gravity.CENTER })
        content.addView(text(c.ort, 14f, DIM, top = 2).apply { gravity = Gravity.CENTER })
        content.addView(card(text(c.spuer + "\n\nWärme, Druck, Kribbeln, Weite oder nichts: Alles ist richtig. Nicht bewerten, nur spüren und sein lassen.", 17f, TEXT, top = 0).apply { setLineSpacing(0f, 1.2f) }))
        content.addView(text("Thema: ${c.thema}", 14f, GOLD, top = 6).apply { gravity = Gravity.CENTER })
        content.addView(clock(40))
        if (i + 1 < chakras.size) content.addView(button("Weiter nach oben") { reise(i + 1) })
        else content.addView(button("Abschließen") { ende() })
        content.addView(back())
    }

    private fun ex(title: String, intro: String, steps: List<String>, secs: Int) {
        start()
        content.addView(text(title, 24f, GOLD, true, 0).apply { gravity = Gravity.CENTER })
        content.addView(text(intro, 15.5f, TEXT, top = 10).apply { gravity = Gravity.CENTER })
        content.addView(card(text(steps.mapIndexed { k, s -> "${k + 1}. $s" }.joinToString("\n\n"), 16.5f, TEXT, top = 0).apply { setLineSpacing(0f, 1.15f) }))
        content.addView(text("Nicht bewerten. Nur spüren und sein lassen.", 14f, GOLD, top = 6).apply { gravity = Gravity.CENTER })
        content.addView(clock(secs))
        content.addView(button("Abschließen") { ende() })
        content.addView(back())
    }

    private fun ende() {
        start()
        content.addView(card(
            text("Danke dir.", 22f, GOLD, true, 0),
            text("Bleibe noch einen Moment in dem, was du spürst. Wenn du magst, kannst du in der Tiefen Gefühlsarbeit weiter in die Stille gehen.", 17f, TEXT, top = 10)
        ))
        content.addView(button("Zur Tiefen Gefühlsarbeit", R.drawable.bg_tile_gruen) { startActivity(Intent(this, TiefeActivity::class.java)) }.apply { setTextColor(TEXT) })
        content.addView(button("Zur Übersicht") { hub() })
    }
}

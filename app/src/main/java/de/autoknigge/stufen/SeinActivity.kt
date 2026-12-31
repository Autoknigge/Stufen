package de.autoknigge.stufen

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import android.view.Gravity
import android.widget.EditText

/** Kernmodul: Zurück zum Sein. Erkenntnisschritte, Verwechslungs-Detektor, Körper, Ego, vier Ebenen, Leitbild. */
class SeinActivity : BaseActivity() {
    private var timer: CountDownTimer? = null
    private val prefs get() = getSharedPreferences("stufen", Context.MODE_PRIVATE)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        page("Zurück zum Sein")
        hub()
    }

    override fun onDestroy() { timer?.cancel(); super.onDestroy() }

    // ---------- Hilfen ----------
    private fun start(speak: Boolean = false) {
        timer?.cancel(); content.removeAllViews()
        content.post { content.addView(voiceToggle(), 0); if (speak) speakScreen() }
    }

    private fun back() = text("‹ Zurück zur Übersicht", 14f, GOLD, top = 14).apply {
        gravity = Gravity.CENTER; setPadding(dp(8), dp(10), dp(8), dp(10)); setOnClickListener { hub() }
    }

    private fun centered(s: String, size: Float, color: Int = TEXT, bold: Boolean = false, top: Int = 8) =
        text(s, size, color, bold, top).apply { gravity = Gravity.CENTER }

    private fun clock(s: Int): android.widget.TextView {
        val c = text("$s", 32f, GOLD, true, 14).apply { gravity = Gravity.CENTER }
        timer = object : CountDownTimer(s * 1000L, 1000) {
            override fun onTick(ms: Long) { c.text = "${ms / 1000}" }
            override fun onFinish() { c.text = "✓" }
        }.start()
        return c
    }

    private fun safety() = text("Wenn sich eine Übung unwirklich, abgetrennt oder beängstigend anfühlt: aufhören, die Füße spüren, die Augen öffnen und dich im Raum umsehen.", 12.5f, DIM, top = 14)

    private fun notes() = org.json.JSONArray(prefs.getString("sein_notes", "[]"))

    private fun addNote(head: String, body: String) {
        if (body.isBlank()) return
        val a = notes()
        a.put(org.json.JSONObject().put("t", System.currentTimeMillis()).put("h", head).put("b", body.trim()))
        prefs.edit().putString("sein_notes", a.toString()).apply()
    }

    // ---------- Übersicht ----------
    private fun hub() {
        start()
        content.addView(image(R.drawable.img_stufen2, 140, 0))
        content.addView(centered("Wer bin ich, wenn ich für einen Augenblick aufhöre, mich mit meinen Gedanken, Gefühlen und meiner Geschichte zu identifizieren?", 19f, GOLD, true, 8))
        content.addView(card(
            text("Du musst nicht werden, was du bereits bist.", 17f, TEXT, true, 0),
            text("Gedanken kommen und gehen. Gefühle entstehen und vergehen. Dein Körper verändert sich, Rollen wechseln, Überzeugungen wandeln sich. Was bleibt, ist das Wahrnehmen, in dem all das stattfindet.\n\nDein Körper ist dabei kein Feind. Er ist dein vorübergehendes Zuhause und das Instrument, durch das du das Leben erfährst. Du bist Gast in ihm.", 15.5f, TEXT, top = 8).apply { setLineSpacing(0f, 1.15f) }
        ))
        content.addView(card(
            text("Ein ehrlicher Hinweis", 14f, GOLD, true, 0),
            text("Das ist eine spirituell-philosophische Grundannahme dieser App, keine wissenschaftlich nachgewiesene Aussage über das Wesen des Bewusstseins. Du musst sie nicht glauben. Prüfe sie an deiner eigenen Erfahrung. Die App ersetzt keine Therapie.", 13.5f, TEXT, top = 6)
        ))
        content.addView(button("1  Die fünf Erkenntnisschritte") { step(0) })
        content.addView(button("2  Verwechslungs-Detektor", R.drawable.bg_tile_ocker) { detDo(0) })
        content.addView(button("3  Du hast einen Körper. Bist du dein Körper?", R.drawable.bg_tile_gruen) { koerper(0) }.apply { setTextColor(TEXT) })
        content.addView(button("4  Das Ego verstehen", R.drawable.bg_tile_ocker) { ego() })
        content.addView(button("5  Die vier Ebenen der App", R.drawable.bg_tile_gruen) { ebenen() }.apply { setTextColor(TEXT) })
        content.addView(button("6  Das Leitbild") { leitbild() })
        val n = notes().length()
        content.addView(button("Meine Erkenntnisse ($n)", R.drawable.bg_tile_ocker) { erkenntnisse() })
        hintBox()
    }

    // ---------- 1. Fünf Erkenntnisschritte ----------
    private class St(val title: String, val why: String, val how: List<String>, val ask: String, val notice: String, val secs: Int)

    private val steps = listOf(
        St("Ich bemerke meine Gedanken.",
            "Meist denken wir, ohne zu bemerken, dass wir denken. Der erste Schritt ist, den Gedankenstrom als Strom zu sehen, wie einen Fluss, an dessen Ufer du sitzt.",
            listOf("Setze dich bequem hin und atme zweimal langsam aus.", "Schau eine halbe Minute zu, welche Gedanken auftauchen.", "Gib jedem Gedanken innerlich ein Etikett: Planen, Sorge, Erinnern, Urteilen.", "Lass ihn weiterziehen und warte auf den nächsten."),
            "Welcher Gedanke war als Erstes da?",
            "Dass Gedanken von selbst kommen, auch ungerufen, und dass du sie bemerken kannst, ohne dass sie aufhören müssen.", 40),
        St("Gedanken sind nicht automatisch wahr.",
            "Ein Gedanke fühlt sich oft wie eine Tatsache an. Doch er ist ein inneres Ereignis. Manchmal hilfreich, manchmal alt, manchmal schlicht falsch. Du darfst ihn prüfen, bevor du ihm glaubst.",
            listOf("Wähle einen Gedanken, der dich oft belastet, zum Beispiel „Ich bin nicht gut genug“.", "Setze davor: „Ich habe den Gedanken, dass …“", "Frage dich: Ist das sicher wahr? Was spricht dagegen?", "Spüre nach: Wie fühle ich mich mit diesem Satz, und wie ohne ihn?"),
            "Wie verändert sich der Satz, wenn du ihn mit „Ich habe den Gedanken, dass“ beginnst?",
            "Dass zwischen dir und dem Gedanken ein kleiner Raum entsteht.", 40),
        St("Ich nehme Gefühle wahr, ohne mich ganz mit ihnen gleichzusetzen.",
            "Statt „Ich bin Angst“ kannst du sagen: „Da ist Angst.“ Das Gefühl darf da sein, es ist echt. Aber du bist größer als das Gefühl, weil du es wahrnimmst.",
            listOf("Nimm wahr, wo im Körper das Gefühl sitzt: Brust, Bauch, Kehle, Schultern.", "Gib ihm einen Namen: „Da ist Anspannung.“ „Da ist Traurigkeit.“", "Atme aus und lass es da sein, ohne es zu verändern.", "Bemerke: Du bist der Raum, in dem es sich zeigt."),
            "Welches Gefühl war da, und wo im Körper hast du es gespürt?",
            "Dass ein Gefühl Wellen schlägt, ansteigt und wieder abnimmt, wenn du es nicht festhältst.", 45),
        St("Ich erkenne meinen Körper als Instrument.",
            "Dein Körper ist dein Zugang zur Welt und dein vorübergehendes Zuhause. Du darfst ihn pflegen und wertschätzen und musst ihn doch nicht mit dir gleichsetzen.",
            listOf("Spüre deine Hände. Danke ihnen innerlich für das, was sie tun.", "Wandere mit der Aufmerksamkeit durch Füße, Beine, Rücken und Brust.", "Sage innerlich: „Ich habe einen Körper, den ich pflege. Ich bin Gast in ihm.“", "Bemerke, wer da spürt."),
            "Was hat dein Körper heute für dich getan?",
            "Dass Dankbarkeit für den Körper möglich ist, ohne dich auf ihn zu reduzieren.", 45),
        St("Ich ruhe in der Wahrnehmung des Seins.",
            "Lass für einen Moment alle Selbstbeschreibungen los: Beruf, Rolle, Geschichte, Meinung. Du musst nichts sein und nichts darstellen. Bemerke einfach, dass du da bist und wahrnimmst.",
            listOf("Lass alle Aufgaben für eine Minute los.", "Richte die Aufmerksamkeit auf das Wahrnehmen selbst, nicht auf das Wahrgenommene.", "Wenn Gedanken kommen, bemerke sie freundlich und kehre zurück.", "Ruhe darin, einfach da zu sein."),
            "Wie fühlt es sich an, einfach da zu sein?",
            "Dass es einen Moment gibt, in dem nichts fehlt, auch wenn kurz.", 60)
    )

    private fun step(i: Int) {
        start(true)
        val s = steps[i]
        content.addView(centered((0 until steps.size).joinToString("  ") { if (it <= i) "●" else "○" }, 14f, GOLD, top = 0))
        content.addView(centered("Schritt ${i + 1} von ${steps.size}", 13f, DIM, top = 6))
        content.addView(centered(s.title, 23f, GOLD, true, 14))
        content.addView(card(text("Worum es geht", 13f, GOLD, true, 0), text(s.why, 16f, TEXT, top = 4).apply { setLineSpacing(0f, 1.15f) }))
        content.addView(card(text("Die Übung", 13f, GOLD, true, 0), text(s.how.mapIndexed { k, l -> "${k + 1}. $l" }.joinToString("\n\n"), 16f, TEXT, top = 4).apply { setLineSpacing(0f, 1.1f) }))
        content.addView(clock(s.secs))
        content.addView(text("Was du bemerken könntest", 13f, GOLD, true, 12))
        content.addView(text(s.notice, 15f, TEXT, top = 2))
        content.addView(text(s.ask, 16f, GOLD, true, 14))
        val inp = input("Meine Erkenntnis (bleibt auf diesem Handy) …", 3)
        content.addView(inp)
        content.addView(button(if (i + 1 < steps.size) "Speichern und weiter" else "Speichern und abschließen") { addNote(s.title, inp.text.toString()); if (i + 1 < steps.size) step(i + 1) else fertig() })
        content.addView(button("Weiter ohne Notiz", R.drawable.bg_tile_ocker) { if (i + 1 < steps.size) step(i + 1) else fertig() })
        content.addView(safety())
        content.addView(back())
    }

    private fun fertig() {
        start(true)
        content.addView(card(
            text("Danke dir.", 22f, GOLD, true, 0),
            text("Du musst nicht werden, was du bereits bist. Es genügt, die Verwechslungen zu bemerken, die dich davon ablenken. Komm gern täglich für einen Moment hierher zurück.\n\nWenn dir ein Gedanke zu ernst vorkommt, erinnere dich: Gedanken kommen und gehen. Du bist der, der sie bemerkt.", 17f, TEXT, top = 10).apply { setLineSpacing(0f, 1.15f) }
        ))
        content.addView(button("Meine Erkenntnisse ansehen", R.drawable.bg_tile_ocker) { erkenntnisse() })
        content.addView(button("Zur Übersicht") { hub() })
    }

    // ---------- 2. Verwechslungs-Detektor ----------
    private var detSatz = ""
    private var detGefuehl = ""
    private var detVerhalten = ""

    private fun detHead(n: Int) {
        content.addView(centered((0..4).joinToString("  ") { if (it <= n) "●" else "○" }, 14f, GOLD, top = 0))
        content.addView(centered("Verwechslungs-Detektor", 13f, DIM, top = 6))
    }

    private fun detDo(n: Int) {
        start(true)
        detHead(n)
        when (n) {
            0 -> {
                content.addView(centered("Welchen Satz hältst du über dich für wahr?", 22f, GOLD, true, 12))
                content.addView(text("Zum Beispiel: „Ich bin nicht gut genug.“ „Ich muss stark sein.“ „Auf mich hört niemand.“ Schreibe ihn so auf, wie er in dir klingt. Er bleibt auf diesem Handy.", 15.5f, TEXT, top = 8))
                val inp = input("Mein Satz …", 2)
                content.addView(inp)
                content.addView(button("Weiter") { if (inp.text.isNotBlank()) { detSatz = inp.text.toString().trim().trimEnd('.', '!'); detDo(1) } })
            }
            1 -> {
                content.addView(centered("Ist das ein Gedanke?", 22f, GOLD, true, 12))
                content.addView(card(centered("„$detSatz.“", 19f, TEXT, true, 0)))
                content.addView(text("Das ist ein Satz in deinem Kopf, nicht automatisch eine Tatsache. Sprich ihn einmal so:", 15.5f, TEXT, top = 8))
                content.addView(card(centered("Ich habe den Gedanken, dass ${detSatz.replaceFirstChar { it.lowercase() }}.", 18f, GOLD, true, 0)))
                content.addView(text("Spürst du einen kleinen Abstand?", 15.5f, TEXT, top = 8))
                content.addView(button("Weiter") { detDo(2) })
            }
            2 -> {
                content.addView(centered("Welches Gefühl folgt daraus?", 22f, GOLD, true, 12))
                listOf("Angst", "Scham", "Wut", "Traurigkeit", "Druck", "Leere", "Kein Gefühl bemerkbar").forEach { f ->
                    content.addView(button(f, R.drawable.bg_tile_gruen) { detGefuehl = f; detDo(3) }.apply { setTextColor(TEXT); textSize = 16f; minHeight = dp(46) })
                }
            }
            3 -> {
                content.addView(centered("Wie reagierst du dann meistens?", 22f, GOLD, true, 12))
                listOf("Ich passe mich an", "Ich rechtfertige mich", "Ich will alles kontrollieren", "Ich ziehe mich zurück", "Ich will mich beweisen", "Ich werde laut oder greife an").forEach { v ->
                    content.addView(button(v, R.drawable.bg_tile_gruen) { detVerhalten = v; detDo(4) }.apply { setTextColor(TEXT); textSize = 16f; minHeight = dp(46) })
                }
            }
            4 -> {
                content.addView(centered("Die Kette", 22f, GOLD, true, 12))
                content.addView(card(
                    text("Gedanke", 12f, DIM, top = 0), text("„$detSatz“", 16f, TEXT, true, 0),
                    text("Gefühl", 12f, DIM, top = 8), text(detGefuehl, 16f, TEXT, true, 0),
                    text("Verhalten", 12f, DIM, top = 8), text(detVerhalten, 16f, TEXT, true, 0)
                ))
                content.addView(text("Der Ausgangspunkt war ein Gedanke. Ein Gedanke, der geglaubt wird, erzeugt Gefühle, und diese erzeugen Verhalten. Wenn du ihn nicht mehr für deine Identität hältst, verliert die Kette ihre Kraft.", 15.5f, TEXT, top = 10))
                content.addView(card(
                    text("Die Frage", 13f, GOLD, true, 0),
                    text("Wer wäre ich in diesem Moment, wenn ich diesen Gedanken nicht für meine Identität halten würde?", 19f, GOLD, true, 6)
                ))
                content.addView(clock(30))
                val inp = input("Meine Antwort (bleibt auf diesem Handy) …", 3)
                content.addView(inp)
                content.addView(button("Als Erkenntnis speichern") { addNote("Verwechslung: $detSatz", "Gefühl: $detGefuehl. Verhalten: $detVerhalten. ${inp.text}"); erkenntnisse() })
                content.addView(button("Zur Übersicht", R.drawable.bg_tile_ocker) { hub() })
            }
        }
        if (n < 4) content.addView(back())
    }

    // ---------- 3. Körper ----------
    private val qs = listOf(
        "Kannst du deinen Körper wahrnehmen, jetzt gerade?",
        "Kannst du beobachten, wie er sich verändert, im Lauf eines Tages und im Lauf der Jahre?",
        "Bist du heute derselbe Mensch wie vor 20 Jahren?",
        "Was ist in dir gleich geblieben, obwohl sich dein Körper verändert hat?",
        "Was bleibt, wenn du deine gewohnten Selbstbeschreibungen für einen Moment beiseitelässt?"
    )

    private fun koerper(i: Int) {
        start(true)
        if (i == 0) {
            content.addView(centered("Du hast einen Körper. Aber bist du dein Körper?", 22f, GOLD, true, 0))
            content.addView(text("Der Körper ist kein Feind und nichts, das man überwinden müsste. Er ist dein vorübergehendes Instrument, dein Erfahrungsraum und dein Zugang zur Welt. Du darfst ihn lieben und pflegen.\n\nDie App gibt keine Antwort vor. Sie lädt dich ein, selbst zu erforschen.", 15.5f, TEXT, top = 12).apply { setLineSpacing(0f, 1.15f) })
        }
        content.addView(centered("Frage ${i + 1} von ${qs.size}", 13f, DIM, top = 16))
        content.addView(centered(qs[i], 21f, TEXT, true, 10))
        content.addView(text("Nimm dir Zeit. Es gibt keine richtige Antwort.", 13.5f, DIM, top = 6).apply { gravity = Gravity.CENTER })
        val inp = input("Meine Gedanken dazu …", 3)
        content.addView(inp)
        content.addView(button(if (i + 1 < qs.size) "Speichern und weiter" else "Speichern und abschließen") { addNote("Körper: ${qs[i]}", inp.text.toString()); if (i + 1 < qs.size) koerper(i + 1) else hub() })
        content.addView(button("Weiter ohne Notiz", R.drawable.bg_tile_ocker) { if (i + 1 < qs.size) koerper(i + 1) else hub() })
        content.addView(back())
    }

    // ---------- 4. Ego ----------
    private class Ego(val satz: String, val dahinter: String, val frage: String, val beobachtung: String)

    private val egos = listOf(
        Ego("Ich muss Recht haben.", "Oft steht dahinter die Sorge, falsch, unbedeutend oder nicht ernst genommen zu sein.", "Was verliere ich wirklich, wenn ich nicht Recht habe?", "Ich bemerke den Drang, Recht zu haben."),
        Ego("Ich muss besser sein.", "Dahinter liegt häufig die Angst, nicht zu genügen. Der Vergleich soll den eigenen Wert sichern.", "Woran würde ich merken, dass ich genug bin, ganz ohne Vergleich?", "Ich bemerke den Impuls, mich zu vergleichen."),
        Ego("Ich darf keine Schwäche zeigen.", "Hier schützt sich oft die Angst vor Ablehnung oder Verletzung.", "Was würde passieren, wenn ich mich einmal verletzlich zeige? Was davon ist wahrscheinlich?", "Ich bemerke den Wunsch, stark zu wirken."),
        Ego("Ich brauche Anerkennung.", "Das Bedürfnis nach Zugehörigkeit und Wertschätzung ist zutiefst menschlich. Schwierig wird es, wenn mein Wert davon abhängt.", "Was gibt mir Wert, unabhängig davon, wie andere mich sehen?", "Ich erkenne mein Bedürfnis nach Anerkennung."),
        Ego("Ich muss mich verteidigen.", "Meist fühlt sich mein Selbstbild angegriffen, nicht mein Sein.", "Wird gerade wirklich mein Sein angegriffen oder meine Vorstellung von mir?", "Ich bemerke meinen Verteidigungsimpuls."),
        Ego("Ich darf nicht verlieren.", "Verlieren wird oft als Verlust von Wert erlebt, nicht als Ergebnis eines Spiels.", "Was bliebe von mir, wenn ich verliere?", "Ich bemerke die Angst vor dem Verlieren.")
    )

    private fun ego() {
        start()
        content.addView(text("Das Ego verstehen", 22f, GOLD, true, 0))
        content.addView(text("Das Ego ist kein Feind. Es ist die Struktur, über die wir uns als bestimmte Person erleben: unsere Geschichte, Rollen, Überzeugungen, Abgrenzungen und Selbstbilder. Ohne sie könnten wir im Alltag nicht handeln.\n\nProblematisch wird es erst, wenn wir glauben, ausschließlich diese Identität zu sein. Tippe auf einen Satz, den du vielleicht kennst.", 15.5f, TEXT).apply { setLineSpacing(0f, 1.15f) })
        val detail = android.widget.LinearLayout(this).apply { orientation = android.widget.LinearLayout.VERTICAL }
        egos.forEach { e ->
            content.addView(card(text(e.satz, 17f, TEXT, true, 0)).apply {
                setOnClickListener {
                    detail.removeAllViews()
                    detail.addView(card(
                        text(e.satz, 16f, GOLD, true, 0),
                        text("Was oft dahinter liegt", 12f, DIM, top = 8), text(e.dahinter, 15.5f, TEXT, top = 2),
                        text("Eine Frage an dich", 12f, DIM, top = 10), text(e.frage, 15.5f, GOLD, true, 2),
                        text("Beobachtend gesagt", 12f, DIM, top = 10), text(e.beobachtung, 15.5f, TEXT, top = 2)
                    ))
                    speakScreen()
                }
            })
        }
        content.addView(detail)
        content.addView(card(
            text("Die Leitfrage", 13f, GOLD, true, 0),
            text("Wer wäre ich in diesem Moment, wenn ich diesen Gedanken nicht für meine Identität halten würde?", 19f, GOLD, true, 6)
        ))
        content.addView(button("Verwechslungs-Detektor starten", R.drawable.bg_tile_ocker) { detDo(0) })
        content.addView(text("Den Ego-Check findest du unter Selbsterkenntnis.", 13.5f, DIM, top = 10))
        content.addView(back())
    }

    // ---------- 5. Vier Ebenen ----------
    private fun ebenen() {
        start()
        content.addView(text("Die vier Ebenen der App", 22f, GOLD, true, 0))
        content.addView(text("Alles in dieser App lässt sich einer von vier Ebenen zuordnen.", 15.5f, TEXT))
        content.addView(card(
            text("1. Das Sein erkennen", 18f, GOLD, true, 0),
            text("Ich bin nicht meine Gedanken, Gefühle und körperlichen Veränderungen.", 15f, TEXT, top = 4),
            button("Die Reise") { startActivity(Intent(this, ReiseActivity::class.java)) },
            button("Das Bewusstsein hinter dem Erleben", R.drawable.bg_tile_gruen) { startActivity(Intent(this, BeobachterActivity::class.java)) }.apply { setTextColor(TEXT) }
        ))
        content.addView(card(
            text("2. Das Ego durchschauen", 18f, GOLD, true, 0),
            text("Identifikationen, Ängste, Schatten, Projektionen und automatische Reaktionen erkennen.", 15f, TEXT, top = 4),
            button("Verwechslungs-Detektor", R.drawable.bg_tile_ocker) { detDo(0) },
            button("Selbsterkenntnis", R.drawable.bg_tile_gruen) { startActivity(Intent(this, SelbstActivity::class.java)) }.apply { setTextColor(TEXT) }
        ))
        content.addView(card(
            text("3. Bewusstheit entwickeln", 18f, GOLD, true, 0),
            text("Die 17 Stufen, emotionale Entwicklung, innere Freiheit, vertikale und horizontale Entwicklung.", 15f, TEXT, top = 4),
            button("Die 17 Stufen", R.drawable.bg_tile_ocker) { startActivity(Intent(this, ScaleActivity::class.java)) },
            button("Standort bestimmen", R.drawable.bg_tile_gruen) { startActivity(Intent(this, CheckActivity::class.java)) }.apply { setTextColor(TEXT) }
        ))
        content.addView(card(
            text("4. Bewusstheit verkörpern", 18f, GOLD, true, 0),
            text("Mitgefühl, Beziehungen, Kommunikation, Verantwortung und bewusstes Handeln im Alltag.", 15f, TEXT, top = 4),
            button("Bewusst leben", R.drawable.bg_tile_ocker) { startActivity(Intent(this, BewusstActivity::class.java)) },
            button("Praxis", R.drawable.bg_tile_gruen) { startActivity(Intent(this, PraxisActivity::class.java)) }.apply { setTextColor(TEXT) }
        ))
        content.addView(card(
            text("Wichtig", 14f, GOLD, true, 0),
            text("Die Entwicklung führt nicht zu etwas, das wir noch nicht sind. Sie führt uns zu einer Erkenntnis dessen, was wir immer schon waren.\n\nDie Skala beschreibt Veränderungen unserer inneren Erfahrungs- und Wahrnehmungsweise, nicht den Wert oder die Vollständigkeit unseres Seins.", 15.5f, TEXT, top = 6).apply { setLineSpacing(0f, 1.15f) }
        ))
        content.addView(back())
    }

    // ---------- 6. Leitbild ----------
    private fun leitbild() {
        start(true)
        content.addView(card(
            text("Unser Körper ist unser vorübergehendes Zuhause, das Instrument, durch das wir das Leben erfahren und gestalten.", 17.5f, TEXT, top = 0),
            text("Bewusstheit bedeutet nicht nur, sich weiterzuentwickeln. Sie bedeutet auch, sich an das zu erinnern, was jenseits der eigenen Vorstellungen liegt.", 17.5f, TEXT, top = 14),
            text("Es geht nicht darum, jemand anderes zu werden. Es geht darum, immer weniger mit dem verwechselt zu werden, was wir nicht sind.", 17.5f, TEXT, top = 14),
            text("Erkenne das Sein. Durchschaue die Identifikation. Erlebe das Leben bewusst.", 19f, GOLD, true, 16)
        ))
        content.addView(centered("Eine Einladung zur Selbsterkenntnis, keine Selbstoptimierung.", 13.5f, DIM, top = 10))
        content.addView(centered("Eine spirituell-philosophische Grundannahme, keine wissenschaftliche Aussage.", 12.5f, DIM, top = 4))
        content.addView(back())
    }

    // ---------- Meine Erkenntnisse ----------
    private fun erkenntnisse() {
        start()
        content.addView(text("Meine Erkenntnisse", 22f, GOLD, true, 0))
        val a = notes()
        if (a.length() == 0) {
            content.addView(text("Noch nichts gesammelt. Wenn du in den Schritten etwas notierst, erscheint es hier. Alles bleibt auf diesem Handy.", 15.5f, TEXT, top = 10))
        } else {
            val fmt = java.text.SimpleDateFormat("dd.MM.yyyy", java.util.Locale.GERMANY)
            for (k in a.length() - 1 downTo 0) {
                val o = a.getJSONObject(k)
                content.addView(card(
                    text(fmt.format(java.util.Date(o.optLong("t"))), 12f, DIM, top = 0),
                    text(o.optString("h"), 14.5f, GOLD, true, 2),
                    text(o.optString("b"), 16f, TEXT, top = 4)
                ))
            }
            content.addView(button("Alle löschen", R.drawable.bg_tile_ocker) {
                android.app.AlertDialog.Builder(this).setMessage("Alle gesammelten Erkenntnisse löschen?").setPositiveButton("Löschen") { _, _ -> prefs.edit().remove("sein_notes").apply(); erkenntnisse() }.setNegativeButton("Abbrechen", null).show()
            })
        }
        content.addView(back())
    }
}

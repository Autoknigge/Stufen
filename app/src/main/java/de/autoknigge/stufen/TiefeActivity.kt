package de.autoknigge.stufen

import android.os.Bundle
import android.os.CountDownTimer
import android.view.Gravity

/** Tiefe Gefühlsarbeit: Tiefen-Leiter, geführte Übung allein, Anleitung zu zweit. */
class TiefeActivity : BaseActivity() {
    private var timer: CountDownTimer? = null
    private var aware = ""
    private var feeling = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        page("Tiefe Gefühlsarbeit")
        hub()
    }

    override fun onDestroy() { timer?.cancel(); super.onDestroy() }

    private fun reset() { timer?.cancel(); content.removeAllViews(); clips = null; loopClips = null; silent = false; content.post { content.addView(voiceToggle(), 0); if (!inHub) { val c = clips; if (c != null && voice.on) voice.playClips(this, c, loop = loopClips) else if (!silent) speakScreen() } } }
    private var clips: List<Int>? = null
    private var silent = false
    private var loopClips: List<Int>? = null
    private var awareClip = 0
    private var inHub = false

    private fun back() = text("‹ Zurück zur Übersicht", 14f, GOLD, top = 14).apply { gravity = Gravity.CENTER; setPadding(dp(8), dp(10), dp(8), dp(10)); setOnClickListener { hub() } }

    private fun pause() = button("⏸ Pause: zurück ins Hier", R.drawable.bg_tile_braun) { grounding() }.apply { setTextColor(TEXT); textSize = 15f; minHeight = dp(46) }

    private fun clock(s: Int): android.widget.TextView {
        val c = text("$s", 32f, GOLD, true, 14).apply { gravity = Gravity.CENTER }
        timer = object : CountDownTimer(s * 1000L, 1000) {
            override fun onTick(ms: Long) { c.text = "${ms / 1000}" }
            override fun onFinish() { c.text = "✓" }
        }.start()
        return c
    }

    private fun hub() {
        inHub = true; reset()
        content.addView(image(R.drawable.img_gefuehl, 140, 0))
        content.addView(text("Es geht nicht um Verstehen oder Verändern. Es geht um Fallenlassen: nicht bewerten, sondern spüren und sein lassen. Wenn ein Gefühl da sein darf, öffnet sich darunter oft Ruhe, Stille und Frieden.", 15.5f, TEXT))
        content.addView(button("Allein mit der App") { intro() })
        content.addView(button("Zu zweit: Begleitung", R.drawable.bg_tile_ocker) { partner() })
        content.addView(button("Die Tiefen-Leiter", R.drawable.bg_tile_gruen) { leiter() }.apply { setTextColor(TEXT) })
        hintBox()
    }

    private fun leiter() {
        inHub = true; reset()
        content.addView(text("Die Tiefen-Leiter", 22f, GOLD, true, 0))
        content.addView(text("Meist beginnen wir oben, im Kopf. Wenn wir bei uns bleiben, öffnet sich darunter Schicht für Schicht mehr. Tippe an, wo du gerade bist.", 15f, TEXT))
        val hint = text("", 15.5f, GOLD, true, 14)
        listOf(
            Triple("1. Gedanken und Bilder", "Du bist im Denken. Wende dich dem Körper zu: Wo spürst du gerade etwas?", 0xFF7A8CA8.toInt()),
            Triple("2. Körperempfindungen", "Bleibe bei der Empfindung. Frage dich: Gehört dazu ein Gefühl?", 0xFFB88A3E.toInt()),
            Triple("3. Gefühle", "Unruhe, Scham · Angst · Wut, Ekel · Verzweiflung, Hilflosigkeit · Schmerz. Daneben auch Lust und Freude. Lass das Gefühl da sein und nimm es an.", 0xFFC0643A.toInt()),
            Triple("4. Tiefere Erfahrungen", "Leere, Stille, Ruhe, Frieden, Liebe, Wohligkeit. Das ist das, wohin diese Übung führt. Sie zeigen sich von selbst, wenn das Gefühl vollständig da sein darf.", 0xFF3E8F7A.toInt())
        ).forEach { (t, h, col) ->
            content.addView(card(text(t, 18f, TEXT, true, 0), accent = col).apply { setOnClickListener { hint.text = h } })
        }
        content.addView(hint)
        content.addView(text("Du musst nichts erzwingen. Manchmal bleibt es bei Schicht 1 oder 2, und auch das ist in Ordnung. Dieselben Gefühle kennst du aus den Stufen: zum Beispiel Scham (20), Angst (100), Wut (150).", 13.5f, DIM, top = 14))
        content.addView(back())
    }

    private fun intro() {
        inHub = false; reset()
        content.addView(text("Vorbereitung", 22f, GOLD, true, 0))
        content.addView(card(
            text("Der Kern dieser Übung", 13f, GOLD, true, 0),
            text("Nicht bewerten.\nSpüren.\nSein lassen.\nFallen lassen.", 22f, GOLD, true, 6).apply { setLineSpacing(0f, 1.2f) },
            text("Nichts muss anders werden. Kein Gefühl ist falsch. Du musst nichts herbeiführen, nur zulassen, was da ist, und dich hineinsinken lassen.", 15.5f, TEXT, top = 10)
        ))
        content.addView(card(text("• Sitze bequem, die Füße am Boden.\n• Nimm dir 10 bis 15 Minuten Ruhe.\n• Du entscheidest, wie tief du gehst.\n• Du kannst jederzeit auf „Pause“ tippen.\n• Danach trinkst du etwas Wasser und gehst langsam in den Alltag zurück.", 16f, TEXT, top = 0)))
        content.addView(button("Ich bin bereit") { seufzer() })
        content.addView(back())
    }

    private fun seufzer() {
        inHub = false; reset()
        silent = true
        content.addView(text("Schritt 1 von 6", 13f, DIM, top = 0).apply { gravity = Gravity.CENTER })
        content.addView(text("Ausatmen", 24f, GOLD, true, 6).apply { gravity = Gravity.CENTER })
        content.addView(text("Atme zweimal hörbar mit einem Seufzer durch den geöffneten Mund aus. Lass die Schultern sinken.", 18f, TEXT, top = 16).apply { gravity = Gravity.CENTER })
        content.addView(clock(20))
        content.addView(button("Weiter") { frage() })
        content.addView(pause())
    }

    private class Obj(val gen: String, val nom: String, val clip: Int)
    private val objects = listOf(
        Obj("deines Atems", "Atem", R.raw.n02),
        Obj("deiner Körperempfindung", "Körperempfindung", R.raw.obj_koerper),
        Obj("eines Gedankens", "Gedanke", R.raw.obj_gedanke),
        Obj("eines Gefühls", "Gefühl", R.raw.obj_gefuehl),
        Obj("der Stille", "Stille", R.raw.obj_stille)
    )

    private fun frage() {
        inHub = false; reset()
        clips = listOf(R.raw.n01)
        content.addView(text("Schritt 2 von 6", 13f, DIM, top = 0).apply { gravity = Gravity.CENTER })
        content.addView(text("Wessen bist du dir bewusst?", 24f, GOLD, true, 6).apply { gravity = Gravity.CENTER })
        content.addView(text("Wähle, was gerade am deutlichsten da ist.", 15.5f, TEXT, top = 10).apply { gravity = Gravity.CENTER })
        objects.forEach { o -> content.addView(button(o.nom, R.drawable.bg_tile_gruen) { aware = o.gen; awareClip = o.clip; spiegeln() }.apply { setTextColor(TEXT) }) }
        content.addView(pause())
    }

    private fun spiegeln(loopOnly: Boolean = false) {
        inHub = false; reset()
        val atem = aware.contains("Atems")
        val first = if (atem) listOf(R.raw.n02, R.raw.n03, R.raw.n04, R.raw.n05) else listOf(awareClip, R.raw.n04, R.raw.n05)
        val loop = listOf(R.raw.loop_gefuehl, R.raw.n05)
        loopClips = loop
        clips = if (loopOnly) loop else first
        content.addView(text("Schritt 3 von 6", 13f, DIM, top = 0).apply { gravity = Gravity.CENTER })
        content.addView(text("Du bist dir $aware bewusst.", 24f, TEXT, true, 14).apply { gravity = Gravity.CENTER })
        content.addView(text("Nicht bewerten. Nur spüren und sein lassen.", 13.5f, GOLD, top = 8).apply { gravity = Gravity.CENTER })
        val body = (if (atem) "Du kannst dir auch deines Atems bewusst werden.\n\n" else "") +
            "Du kannst auch tiefer fühlen.\n\nDu kannst gespannt sein, ob sich ein Gefühl zeigt.\n\nDu kannst dir auch eines Gefühls bewusst werden."
        content.addView(text(body, 17f, TEXT, top = 16).apply { gravity = Gravity.CENTER; setLineSpacing(0f, 1.2f) })
        content.addView(text("Die letzten beiden Sätze wiederholen sich, bis ein Gefühl da ist.", 12.5f, DIM, top = 8).apply { gravity = Gravity.CENTER })
        content.addView(button("Ein Gefühl zeigt sich") { gefuehl() })
        content.addView(button("Noch nicht: dabei bleiben", R.drawable.bg_tile_ocker) { spiegeln(true) })
        content.addView(button("Es zeigt sich Stille oder Ruhe", R.drawable.bg_tile_gruen) { tiefer("Stille") }.apply { setTextColor(TEXT) })
        content.addView(pause())
    }

    private fun gefuehl() {
        inHub = false; reset()
        content.addView(text("Schritt 4 von 6", 13f, DIM, top = 0).apply { gravity = Gravity.CENTER })
        content.addView(text("Welches Gefühl ist da?", 24f, GOLD, true, 6).apply { gravity = Gravity.CENTER })
        content.addView(text("Jedes Gefühl darf sein. Nichts davon ist falsch. Wähle es nicht aus, um es loszuwerden, sondern um es zu spüren.", 14.5f, TEXT, top = 8).apply { gravity = Gravity.CENTER })
        listOf("Unruhe", "Scham", "Angst", "Wut", "Ekel", "Verzweiflung", "Hilflosigkeit", "Schmerz", "Lust", "Freude").forEach { f ->
            content.addView(button(f, R.drawable.bg_tile_gruen) { feeling = f; ueberlassen() }.apply { setTextColor(TEXT); textSize = 16f; minHeight = dp(46) })
        }
        content.addView(pause())
    }

    private fun ueberlassen() {
        inHub = false; reset()
        clips = listOf(R.raw.n06, R.raw.n07, R.raw.n08, R.raw.n09)
        content.addView(text("Schritt 5 von 6", 13f, DIM, top = 0).apply { gravity = Gravity.CENTER })
        content.addView(text(feeling, 26f, GOLD, true, 6).apply { gravity = Gravity.CENTER })
        content.addView(text("Du musst es nicht verstehen und nicht ändern. Spüre es, lass es sein und lass dich hineinfallen.", 14.5f, GOLD, top = 8).apply { gravity = Gravity.CENTER })
        content.addView(text("Du kannst das Gefühl vollständig annehmen.\n\nDu kannst dich dem Gefühl überlassen.\n\nDu kannst gespannt sein, wie stark es in dir ist.\n\nUnd das kann dir helfen, tiefer zu fallen.", 18f, TEXT, top = 18).apply { gravity = Gravity.CENTER; setLineSpacing(0f, 1.25f) })
        content.addView(clock(60))
        content.addView(button("Weiter") { tiefer("") })
        content.addView(pause())
    }

    private val tiefe = listOf(
        "Leere" to "Leere ist kein Mangel. Sie ist weiter Raum, in dem nichts gebraucht wird. Lass sie weit werden.",
        "Stille" to "Stille liegt unter dem Lärm der Gedanken und Gefühle. Sie war die ganze Zeit da. Ruhe darin.",
        "Ruhe" to "Ruhe breitet sich aus, wenn nichts mehr getan werden muss. Lass deinen Körper schwer werden und getragen sein.",
        "Frieden" to "Frieden ist das Ende des inneren Kampfes. Nichts muss anders sein, als es gerade ist.",
        "Liebe" to "Liebe nimmt alles an, was ist, auch dich. Lass sie den ganzen Raum füllen, ohne etwas zu tun.",
        "Wohligkeit" to "Wohligkeit ist eine Wärme im Körper, die sich von selbst ausbreitet. Genieße sie, ohne sie festzuhalten."
    )

    private fun tiefer(pre: String) {
        if (pre.isNotEmpty()) { verweilen(pre); return }
        inHub = false; reset()
        content.addView(text("Schritt 6 von 6", 13f, DIM, top = 0).apply { gravity = Gravity.CENTER })
        content.addView(text("Was zeigt sich darunter?", 24f, GOLD, true, 6).apply { gravity = Gravity.CENTER })
        content.addView(text("Unter den Gefühlen liegen die tiefen Erfahrungen. Sie sind das, wohin diese Übung führt. Du kannst sie nicht machen, nur zulassen.", 16f, TEXT, top = 10).apply { gravity = Gravity.CENTER })
        content.addView(text("Was ist jetzt da?", 16f, GOLD, true, 12).apply { gravity = Gravity.CENTER })
        tiefe.forEach { (w, _) -> content.addView(button(w, R.drawable.bg_tile_gruen) { verweilen(w) }.apply { setTextColor(TEXT); textSize = 16f; minHeight = dp(46) }) }
        content.addView(button("Noch nichts davon", R.drawable.bg_tile_ocker) { gefuehl() }.apply { textSize = 16f; minHeight = dp(46) })
        content.addView(pause())
    }

    private fun verweilen(w: String) {
        inHub = false; reset()
        val txt = tiefe.firstOrNull { it.first == w }?.second ?: ""
        content.addView(text("Schritt 6 von 6", 13f, DIM, top = 0).apply { gravity = Gravity.CENTER })
        content.addView(text(w, 30f, GOLD, true, 14).apply { gravity = Gravity.CENTER })
        content.addView(text(txt, 18f, TEXT, top = 14).apply { gravity = Gravity.CENTER; setLineSpacing(0f, 1.25f) })
        content.addView(text("Verweile, so lange du magst. Es gibt nichts zu tun. Lass einfach alles sein.", 15f, GOLD, top = 14).apply { gravity = Gravity.CENTER })
        content.addView(clock(120))
        content.addView(button("Weiter zum Abschluss") { ende() })
        content.addView(button("Ein anderes Gefühl erkunden", R.drawable.bg_tile_ocker) { gefuehl() })
        content.addView(pause())
    }

    private fun ende() {
        inHub = false; reset()
        clips = listOf(R.raw.n10)
        content.addView(card(
            text("Du kannst jetzt die Augen öffnen.", 21f, GOLD, true, 0),
            text("Spüre deine Füße und deine Hände. Sieh dich im Raum um. Atme ruhig. Trinke etwas Wasser.\n\nDas Öffnen der Augen ist das Zeichen, zurück im Alltag anzukommen. Nimm mit, was du erlebt hast, ohne es einordnen zu müssen.", 16.5f, TEXT, top = 10)
        ))
        content.addView(button("Fertig") { finish() })
        content.addView(button("Noch einmal", R.drawable.bg_tile_ocker) { intro() })
    }

    private fun grounding() {
        inHub = false; reset()
        content.addView(text("Zurück ins Hier", 24f, GOLD, true, 0).apply { gravity = Gravity.CENTER })
        content.addView(card(text("• Öffne die Augen und sieh dich im Raum um.\n• Nenne fünf Dinge, die du siehst.\n• Spüre deine Füße am Boden.\n• Atme dreimal länger aus als ein.\n• Trinke einen Schluck Wasser.", 17f, TEXT, top = 0)))
        content.addView(text("Es ist in Ordnung, hier aufzuhören.", 13.5f, DIM, top = 8))
        content.addView(button("Beenden") { finish() })
        content.addView(button("Zur Übersicht", R.drawable.bg_tile_ocker) { hub() })
    }

    private fun partner() {
        inHub = true; reset()
        content.addView(text("Zu zweit", 24f, GOLD, true, 0))
        content.addView(text("Eine Person begleitet, die andere erlebt. Nehmt euch 15 Minuten, setzt euch bequem gegenüber. Wer erlebt, schließt die Augen.", 15.5f, TEXT))
        content.addView(card(
            text("Haltung der Begleitung", 16f, GOLD, true, 0),
            text("1. Leere und Stille im Verstand: ohne eigene Geschichte, Meinung, Vorurteile oder Ratschläge da sein.\n2. Gewahrsein: gegenwärtig, aufmerksam, mit allen Sinnen anwesend.\n3. Annehmende Liebe: alles annehmen, was ist.", 15f, TEXT, top = 8)
        ))
        content.addView(text("Sätze zum Vorlesen", 17f, GOLD, true, 16))
        listOf(
            "Atme zweimal mit einem Seufzer aus, der Mund ist offen.",
            "Wessen bist du dir bewusst?",
            "Spiegle möglichst wörtlich: „Du bist dir deines Atems bewusst.“",
            "Wenn es tiefer geht: „Du kannst auch tiefer fühlen.“ „Du kannst offen sein, ob sich ein Gefühl zeigt.“",
            "Wenn ein Gefühl da ist: „Du kannst dich diesem Gefühl überlassen.“ „Du kannst es vollständig annehmen.“ „Du kannst gespannt sein, wie stark es in dir ist.“",
            "„Und das kann dir helfen, tiefer zu fallen.“",
            "Am Ende: „Du kannst jetzt die Augen öffnen.“"
        ).forEachIndexed { i, s -> content.addView(card(text("${i + 1}. $s", 15.5f, TEXT, top = 0))) }
        content.addView(back())
    }
}

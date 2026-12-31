package de.autoknigge.stufen

import android.content.Context
import android.os.Bundle
import android.os.CountDownTimer
import android.view.Gravity

/** Modul: Das Bewusstsein hinter dem Erleben. Fünf aufeinander aufbauende Übungen. */
class BeobachterActivity : BaseActivity() {
    private var timer: CountDownTimer? = null
    private val prefs get() = getSharedPreferences("stufen", Context.MODE_PRIVATE)
    private fun done(n: Int) = (prefs.getInt("bm_done", 0) and (1 shl n)) != 0
    private fun mark(n: Int) = prefs.edit().putInt("bm_done", prefs.getInt("bm_done", 0) or (1 shl n)).apply()

    private val titles = listOf("Wahrnehmen", "Unterscheiden", "Beobachten", "Raum geben", "Zurückkehren")
    private val asks = listOf("Was erlebe ich gerade?", "Ist es ein Gefühl, ein Gedanke oder eine Körperempfindung?", "Kann ich es wahrnehmen, ohne es sofort zu bewerten?", "Kann ich es zulassen, ohne automatisch zu reagieren?", "Wie fühlt es sich an, einfach gegenwärtig zu sein?")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        page("Das Bewusstsein hinter dem Erleben")
        overview()
    }

    override fun onDestroy() { timer?.cancel(); super.onDestroy() }

    private fun overview() {
        timer?.cancel(); content.removeAllViews()
        content.addView(image(R.drawable.img_gefuehl, 140, 0))
        content.addView(text("Fünf Übungen, die aufeinander aufbauen. Du kannst sie in Ruhe nacheinander machen und beliebig oft wiederholen.", 15.5f, TEXT))
        titles.forEachIndexed { i, t ->
            content.addView(card(
                text((if (done(i)) "✓ " else "") + "Übung ${i + 1}: $t", 18f, GOLD, true, 0),
                text(asks[i], 14.5f, TEXT, top = 4),
                button(if (done(i)) "Noch einmal" else "Starten", R.drawable.bg_tile_gruen) { exercise(i) }.apply { setTextColor(TEXT) }
            ))
        }
        content.addView(text("Identifikation oder Beobachtung?", 18f, GOLD, true, 16))
        listOf(
            "Ich bin meine Angst." to "Ich nehme Angst wahr.",
            "Ich bin wütend." to "Wut entsteht in mir.",
            "Ich bin ein Versager." to "Ich habe gerade einen abwertenden Gedanken über mich.",
            "Ich muss mich verteidigen." to "Ich bemerke meinen Verteidigungsimpuls.",
            "Ich brauche Anerkennung." to "Ich erkenne mein Bedürfnis nach Anerkennung."
        ).forEach { (a, b) -> content.addView(card(text("Identifikation", 12f, DIM, top = 0), text(a, 15.5f, TEXT, top = 0), text("Beobachtung", 12f, DIM, top = 8), text(b, 15.5f, GOLD, true, 0))) }
        content.addView(text("Das bedeutet nicht, dass Gefühle unwirklich sind oder verschwinden sollen. Es bedeutet, dass du ihnen nicht vollständig ausgeliefert sein musst.", 14.5f, TEXT, top = 14))
        content.addView(card(
            text("Ein Hinweis", 14f, GOLD, true, 0),
            text("Das ist eine Übungsperspektive aus der Achtsamkeit und der Philosophie, keine wissenschaftliche Behauptung. Wenn sich eine Übung unwirklich, abgetrennt oder beängstigend anfühlt, höre auf, öffne die Augen und spüre deine Füße. Bei Beschwerden hole bitte ärztliche Hilfe.", 13.5f, TEXT, top = 6)
        ))
        content.addView(button("Vertiefen: Tiefe Gefühlsarbeit", R.drawable.bg_tile_gruen) { startActivity(android.content.Intent(this, TiefeActivity::class.java)) }.apply { setTextColor(TEXT) })
        content.addView(button("Die Reise noch einmal lesen", R.drawable.bg_tile_ocker) { startActivity(android.content.Intent(this, ReiseActivity::class.java)) })
        hintBox()
    }

    private fun head(n: Int) {
        timer?.cancel(); content.removeAllViews(); content.post { content.addView(voiceToggle(), 0); speakScreen() }
        content.addView(text((0..4).joinToString("  ") { if (it <= n) "●" else "○" }, 14f, GOLD, top = 0).apply { gravity = Gravity.CENTER })
        content.addView(text("Übung ${n + 1} von 5", 13f, DIM, top = 6).apply { gravity = Gravity.CENTER })
        content.addView(text(titles[n], 24f, GOLD, true, 4).apply { gravity = Gravity.CENTER })
        content.addView(text(asks[n], 15.5f, TEXT, top = 6).apply { gravity = Gravity.CENTER })
    }

    private fun next(n: Int) {
        mark(n)
        if (n < 4) exercise(n + 1) else finale()
    }

    private fun clock(seconds: Int): android.widget.TextView {
        val c = text("$seconds", 36f, GOLD, true, 18).apply { gravity = Gravity.CENTER }
        timer = object : CountDownTimer(seconds * 1000L, 1000) {
            override fun onTick(ms: Long) { c.text = "${ms / 1000}" }
            override fun onFinish() { c.text = "✓" }
        }.start()
        return c
    }

    private fun exercise(n: Int) {
        head(n)
        when (n) {
            0 -> {
                content.addView(text("Nimm dir einen Moment. Schreibe auf, was gerade da ist. Es muss nicht klug sein, und niemand liest es.", 16f, TEXT, top = 16))
                content.addView(input("Gerade denke ich …", 2)); content.addView(input("Gerade fühle ich …", 2)); content.addView(input("Im Körper spüre ich gerade …", 2))
                content.addView(text("Deine Eingaben werden nicht gespeichert.", 12.5f, DIM, top = 8))
            }
            1 -> { unterscheiden(); return }
            2 -> {
                content.addView(text("Setze dich bequem hin. Sage innerlich, was auftaucht, und lass es dann weiterziehen:\n\n„Da ist ein Gedanke.“\n„Da ist ein Gefühl.“\n„Da ist eine Empfindung.“\n\nBewerte nicht, ob es gut oder schlecht ist. Du bist der Raum, in dem es auftaucht.", 17f, TEXT, top = 16).apply { setLineSpacing(0f, 1.2f) })
                content.addView(clock(45))
            }
            3 -> {
                content.addView(text("Wähle etwas, das dich gerade beschäftigt oder berührt. Atme aus und sage innerlich:\n\n„Du darfst da sein.“\n\nSpürst du einen Impuls zu reagieren, etwas zu ändern oder zu erklären? Bemerke ihn nur. Du musst ihm nicht folgen.", 17f, TEXT, top = 16).apply { setLineSpacing(0f, 1.2f) })
                content.addView(clock(45))
            }
            4 -> { guided(0); return }
        }
        content.addView(button(if (n < 4) "Weiter zu Übung ${n + 2}" else "Abschließen") { next(n) })
        content.addView(text("‹ Zur Übersicht", 14f, GOLD, top = 12).apply { gravity = Gravity.CENTER; setPadding(dp(8), dp(10), dp(8), dp(10)); setOnClickListener { overview() } })
    }

    private fun unterscheiden() {
        val items = listOf(
            "Ich werde das nie schaffen." to 0, "Mein Magen zieht sich zusammen." to 2, "Ich bin traurig." to 1,
            "Alle sehen mich an." to 0, "Meine Schultern sind hart." to 2, "Ich habe Angst." to 1
        )
        val names = listOf("Gedanke", "Gefühl", "Körper")
        var i = 0
        fun ask() {
            head(1)
            if (i >= items.size) {
                content.addView(text("Geschafft. Manche Sätze mischen alles: „Ich habe Angst, dass ich versage“ enthält ein Gefühl und einen Gedanken. Schon das Unterscheiden schafft Abstand.", 16f, TEXT, top = 16))
                content.addView(button("Weiter zu Übung 3") { next(1) }); return
            }
            content.addView(text("${i + 1} / ${items.size}", 13f, DIM, top = 14).apply { gravity = Gravity.CENTER })
            content.addView(text("„" + items[i].first + "“", 21f, TEXT, true, 10).apply { gravity = Gravity.CENTER })
            names.forEachIndexed { k, nm ->
                content.addView(button(nm, R.drawable.bg_tile_gruen) {
                    val ok = k == items[i].second
                    android.widget.Toast.makeText(this, if (ok) "Ja: ${names[items[i].second]}" else "Eher: ${names[items[i].second]}", android.widget.Toast.LENGTH_SHORT).show()
                    i++; ask()
                }.apply { setTextColor(TEXT) })
            }
            content.addView(text("‹ Zur Übersicht", 14f, GOLD, top = 12).apply { gravity = Gravity.CENTER; setPadding(dp(8), dp(10), dp(8), dp(10)); setOnClickListener { overview() } })
        }
        ask()
    }

    private val steps = listOf(
        "Nimm wahr, was du gerade denkst." to "Du musst deine Gedanken nicht verändern. Beobachte lediglich, was auftaucht.",
        "Nimm wahr, was du gerade fühlst." to "Lass das Gefühl da sein. Du musst es weder festhalten noch wegschieben.",
        "Nimm deinen Körper wahr." to "Spüre deine Füße, deine Hände und deinen Atem.",
        "Bemerke das Wahrnehmen selbst." to "Für einen Augenblick musst du nichts erreichen, nichts erklären und nichts verbessern."
    )

    private fun guided(i: Int) {
        head(4)
        content.addView(text("${i + 1} / ${steps.size}", 15f, GOLD, true, 16).apply { gravity = Gravity.CENTER })
        content.addView(text("Was bleibt, wenn du aufhörst, dich mit deinen Gedanken zu beschäftigen?", 13.5f, DIM, top = 8).apply { gravity = Gravity.CENTER })
        content.addView(text(steps[i].first, 24f, TEXT, true, 22).apply { gravity = Gravity.CENTER })
        content.addView(text(steps[i].second, 17f, TEXT, top = 12).apply { gravity = Gravity.CENTER })
        content.addView(clock(30))
        content.addView(button(if (i + 1 < steps.size) "Weiter" else "Abschließen") { if (i + 1 < steps.size) guided(i + 1) else next(4) })
        content.addView(text("Beende die Übung jederzeit mit der Zurück-Taste.", 12.5f, DIM, top = 10).apply { gravity = Gravity.CENTER })
    }

    private fun finale() {
        timer?.cancel(); content.removeAllViews()
        content.addView(card(
            text("Danke dir.", 22f, GOLD, true, 0),
            text("Du bist nicht nur das, was du denkst, fühlst und erlebst. Du kannst dein eigenes Erleben bewusst wahrnehmen und dadurch freier mit dir selbst und der Welt umgehen.", 17f, TEXT, top = 10)
        ))
        content.addView(button("Zur Übersicht") { overview() })
        content.addView(button("Fertig", R.drawable.bg_tile_ocker) { finish() })
    }
}

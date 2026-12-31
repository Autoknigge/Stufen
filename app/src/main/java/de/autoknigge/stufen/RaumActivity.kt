package de.autoknigge.stufen

import android.os.Bundle
import android.os.CountDownTimer

/** Raum-Check: Entkoppeln, Ankern, Raum geben, dann ein Nach-Check. */
class RaumActivity : BaseActivity() {
    private var feeling = ""
    private var timer: CountDownTimer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        page("Raum-Check")
        step1()
    }

    override fun onDestroy() { timer?.cancel(); super.onDestroy() }

    private fun dots(n: Int) = text((1..4).joinToString("  ") { if (it <= n) "●" else "○" }, 16f, GOLD, top = 0).apply { gravity = android.view.Gravity.CENTER }

    private fun step1() {
        content.removeAllViews()
        content.addView(dots(1))
        content.addView(image(R.drawable.img_gefuehl, 140))
        content.addView(text("Schritt 1 von 3: Entkoppeln", 13f, DIM, top = 0))
        content.addView(text("Benenne es als Ereignis", 20f, GOLD, true, 6))
        content.addView(text("Nicht „Ich bin wütend“, sondern „Da ist gerade Ärger.“ Du bist mehr als das, was gerade durch dich zieht. Was ist da?", 15.5f, TEXT))
        val said = text("", 18f, GOLD, true, 14)
        listOf("Ärger", "Angst", "Anspannung", "Traurigkeit", "Scham", "Erschöpfung", "Unruhe", "Leere").forEach { f ->
            content.addView(button(f, R.drawable.bg_tile_gruen) { feeling = f; said.text = "Da ist gerade $f." }.apply { textSize = 16f; minHeight = dp(46); setTextColor(TEXT) })
        }
        content.addView(said)
        content.addView(button("Weiter") { step2() })
    }

    private fun step2() {
        content.removeAllViews()
        content.addView(dots(2))
        content.addView(text("Schritt 2 von 3: Ankern", 13f, DIM, top = 0))
        content.addView(text("Vom Kopf in den Körper", 20f, GOLD, true, 6))
        content.addView(text("• Spüre deine Füße auf dem Boden.\n• Spüre deine Hände von innen.\n• Achte auf Brust, Kiefer und Bauch: Wo ist es eng?\n• Atme länger aus als ein.", 16f, TEXT))
        val clock = text("60", 40f, GOLD, true, 18).apply { gravity = android.view.Gravity.CENTER }
        content.addView(clock)
        content.addView(text("Der Timer ist nur eine Hilfe. Du kannst jederzeit weitergehen.", 13f, DIM).apply { gravity = android.view.Gravity.CENTER })
        timer = object : CountDownTimer(60000, 1000) {
            override fun onTick(ms: Long) { clock.text = "${ms / 1000}" }
            override fun onFinish() { clock.text = "✓" }
        }.start()
        content.addView(button("Weiter") { timer?.cancel(); step3() })
    }

    private fun step3() {
        content.removeAllViews()
        content.addView(dots(3))
        content.addView(text("Schritt 3 von 3: Raum geben", 13f, DIM, top = 0))
        content.addView(text("Lass das Gefühl da sein", 20f, GOLD, true, 6))
        content.addView(text(
            "Versuche nicht, es wegzumachen. Sage innerlich: „Du darfst da sein.“\n\nDrei Atemzüge lang musst du nichts ändern. Beobachte nur: Wie fühlt es sich jetzt an, wenn du ihm Platz lässt?" +
                (if (feeling.isNotEmpty()) "\n\nDein Gefühl gerade: $feeling." else ""), 16f, TEXT))
        content.addView(text("Und bemerke: Wer nimmt dieses Gefühl gerade wahr? Das Wahrnehmen selbst bleibt ruhig, auch wenn das Gefühl stark ist.", 15f, GOLD, top = 14))
        content.addView(button("Weiter zum Nach-Check") { step4() })
    }

    private fun step4() {
        content.removeAllViews()
        content.addView(dots(4))
        content.addView(text("Nach-Check", 20f, GOLD, true, 4))
        content.addView(text("Hat sich der Raum um das Gefühl verändert?", 17f, TEXT, top = 10))
        val v = intent.getIntExtra("v", -1)
        fun done(label: String, msg: String) {
            if (v > 0) Diary.add(this, v, "Raum-Check: $label" + (if (feeling.isNotEmpty()) " ($feeling)" else ""))
            content.removeAllViews()
            content.addView(card(text("Danke dir.", 18f, GOLD, true, 0), text(msg, 16f, TEXT, top = 8)))
            content.addView(button("Fertig") { finish() })
        }
        content.addView(button("Weiter") { done("weiter", "Schön. Merke dir, wie sich dieser Raum anfühlt. Du kannst ihn jederzeit wieder öffnen.") })
        content.addView(button("Gleich", R.drawable.bg_tile_ocker) { done("gleich", "Auch das ist ein gutes Ergebnis. Es geht nicht darum, das Gefühl loszuwerden, sondern ihm Platz zu geben.") })
        content.addView(button("Enger", R.drawable.bg_tile_braun) { done("enger", "Das kommt vor. Sei freundlich mit dir. Mache eine Pause, trinke etwas und versuche es später noch einmal.") }.apply { setTextColor(TEXT) })
    }
}

package de.autoknigge.stufen

import android.content.Intent
import android.os.Bundle

class CheckActivity : BaseActivity() {
    private val answers = IntArray(Data.questions.size) { -1 }
    private var q = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        page("Wo stehe ich?")
        showStart()
    }

    private fun showStart() {
        content.removeAllViews()
        content.addView(image(R.drawable.img_standort, 150))
        content.addView(text("Wie möchtest du dich einordnen?", 18f, GOLD, true, 4))
        content.addView(text("Beides ist eine Selbsteinschätzung und gilt nur für heute.", 14f, DIM))
        content.addView(button("8 Fragen beantworten") { q = 0; answers.fill(-1); showQuestion() })
        content.addView(button("Schnell mit dem Schieberegler", R.drawable.bg_tile_ocker) { showSlider() })
        hintBox()
    }

    private fun showSlider() {
        content.removeAllViews()
        val n = Data.levels.size
        var idx = Data.levels.indexOfFirst { it.v == 200 }
        content.addView(text("Wo stehst du heute am ehesten?", 18f, GOLD, true, 4))
        val name = text("", 26f, TEXT, true, 20).apply { gravity = android.view.Gravity.CENTER }
        val feel = text("", 15f, DIM, top = 8).apply { gravity = android.view.Gravity.CENTER }
        val bar = android.widget.SeekBar(this).apply { max = n - 1; progress = idx; setPadding(dp(8), dp(20), dp(8), dp(20)) }
        fun upd() { val l = Data.levels[idx]; name.text = "${l.name} (${l.v})"; name.setTextColor(l.color); feel.text = l.feel }
        bar.setOnSeekBarChangeListener(object : android.widget.SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(sb: android.widget.SeekBar?, p: Int, u: Boolean) { idx = p; upd() }
            override fun onStartTrackingTouch(sb: android.widget.SeekBar?) {}
            override fun onStopTrackingTouch(sb: android.widget.SeekBar?) {}
        })
        content.addView(name); content.addView(bar)
        content.addView(text("← Überleben                         Gestalten →", 12f, DIM).apply { gravity = android.view.Gravity.CENTER })
        content.addView(feel)
        content.addView(button("Ergebnis ansehen") { showResult(Data.levels[idx].v) })
        upd()
    }

    private fun showQuestion() {
        content.removeAllViews()
        val qu = Data.questions[q]
        content.addView(text("Frage ${q + 1} von ${Data.questions.size}", 13f, DIM, top = 0))
        content.addView(text(qu.text, 20f, GOLD, true, 6))
        content.addView(text("Wähle, was heute am ehesten stimmt.", 14f, DIM))
        qu.options.withIndex().toList().shuffled(java.util.Random(q * 31L + 7)).forEach { (i, o) ->
            content.addView(button(o.first, if (answers[q] == i) R.drawable.bg_btn_gold else R.drawable.bg_tile_gruen) {
                answers[q] = i
                if (q + 1 < Data.questions.size) { q++; showQuestion() } else showResult(Data.questions.indices.map { Data.questions[it].options[answers[it]].second }.let { it.sum() / it.size })
            }.apply { textSize = 16f; if (answers[q] != i) setTextColor(TEXT) })
        }
        if (q > 0) content.addView(text("‹ Zurück", 15f, GOLD, top = 14).apply { setPadding(dp(8), dp(8), dp(8), dp(8)); setOnClickListener { q--; showQuestion() } })
    }

    private fun showResult(avg: Int) {
        content.removeAllViews()
        val l = Data.nearest(avg)
        val n = Data.next(l)
        content.addView(text("Deine Selbsteinschätzung heute", 14f, DIM, top = 0))
        content.addView(card(
            text("${l.name}  (${l.v})", 26f, GOLD, true, 0),
            text(l.group, 13f, DIM, top = 2),
            text(l.feel, 16f, TEXT, top = 10),
            accent = l.color
        ))
        content.addView(card(
            text("Wer nimmt das wahr?", 16f, GOLD, true, 0),
            text("Du erlebst gerade: ${l.name}. Kannst du dieses Erleben bemerken, ohne dich ganz damit gleichzusetzen? Du bist nicht die Stelle auf der Skala. Du bist die, die sie anschaut.", 15f, TEXT, top = 6),
            button("Zur Übung: Beobachten", R.drawable.bg_tile_gruen) { startActivity(Intent(this, BeobachterActivity::class.java)) }.apply { setTextColor(TEXT) },
            button("Zurück zum Sein", R.drawable.bg_tile_ocker) { startActivity(Intent(this, SeinActivity::class.java)) }
        ))
        content.addView(text("Dein Ergebnis beschreibt deine momentane Selbstwahrnehmung, nicht deine Persönlichkeit und nicht deinen dauerhaften Entwicklungsstand. Morgen kann es anders sein.", 13.5f, DIM))
        content.addView(card(
            text("Deine nächsten Schritte" + (n?.let { " Richtung ${it.name}" } ?: ""), 16f, GOLD, true, 0),
            *l.steps.mapIndexed { i, s -> text("${i + 1}. $s", 16f, TEXT, top = 10) }.toTypedArray()
        ))
        if (l.v <= 75) content.addView(card(
            text("Zuerst Entlastung statt Leistung", 16f, GOLD, true, 0),
            text("Auf dieser Stufe zählt zuerst, dass du dich erholst. Du musst nichts „hochschalten“ und nicht dankbar sein.\n• Trinke ein Glas Wasser.\n• Ruhe dich aus oder schlafe, wenn du kannst.\n• Sage etwas ab, das dich gerade überfordert.\n• Du darfst allein sein, oder sprich mit einem vertrauten Menschen.", 15f, TEXT, top = 8)
        ))
        content.addView(button("Ego-Film lösen: Raum-Check (3 Schritte)", R.drawable.bg_tile_gruen) {
            startActivity(Intent(this, RaumActivity::class.java).putExtra("v", l.v))
        }.apply { setTextColor(TEXT) })
        var trig = ""
        val typ = Types.get(this)
        if (typ != null) content.addView(card(
            text("Für Typ ${typ.n}: ${typ.name}", 16f, GOLD, true, 0),
            text("Deine Frage heute: " + typ.ask, 16f, TEXT, top = 8),
            text("Einladung: " + typ.growth, 14.5f, DIM, top = 6),
            if (l.v in typ.stress) text("Diese Stufe gehört zu deinem typischen Stress-Sog. Das ist ein Muster, kein Versagen.", 14f, TEXT, top = 8) else text("", 1f, TEXT, top = 0)
        ))
        content.addView(text("Was hat dich heute ausgelöst? (freiwillig)", 15f, GOLD, true, 16))
        val reframe = text("", 15f, TEXT, top = 8)
        val trigRow = android.widget.LinearLayout(this).apply { orientation = android.widget.LinearLayout.VERTICAL }
        Types.triggers.forEach { tg ->
            trigRow.addView(button(tg, R.drawable.bg_chip) {}.apply { textSize = 15f; minHeight = dp(44); setTextColor(GOLD) }.also { b ->
                b.setOnClickListener { trig = tg; reframe.text = (typ?.reframe?.get(tg) ?: "Atme dreimal aus und frage dich: Was brauche ich jetzt?"); b.text = "✓ $tg" }
            })
        }
        content.addView(trigRow); content.addView(reframe)
        if (l.v >= 350) {
            content.addView(card(
                text("Ego-Check: ist das echt?", 16f, GOLD, true, 0),
                *Types.egoCheck.map { text("• $it", 15f, TEXT, top = 8) }.toTypedArray(),
                text(if (typ != null && l.v in typ.fake) typ.fakeText else "Ein hoher Wert kann auch Schutz sein. Ehrliche Gegenfragen sind ein gutes Zeichen.", 14f, DIM, top = 10)
            ))
        }
        content.addView(button("Passende Übungen ansehen", R.drawable.bg_tile_ocker) {
            startActivity(Intent(this, LevelActivity::class.java).putExtra("v", l.v))
        })
        content.addView(button("Ins Tagebuch speichern") {
            Diary.add(this, l.v, "Einordnung", trig)
            AdManager.showInter(this) { finish() }
        })
        content.addView(button("Noch einmal", R.drawable.bg_tile_braun) { showStart() }.apply { setTextColor(TEXT) })
        if (avg <= 60) content.addView(text("Wenn es dir länger schlecht geht: Sprich bitte mit einem Arzt oder anderen Menschen. Die Telefonseelsorge ist kostenlos und rund um die Uhr erreichbar: 0800 111 0 111.", 14f, TEXT, top = 16))
        hintBox()
    }
}

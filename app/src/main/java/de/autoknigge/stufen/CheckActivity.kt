package de.autoknigge.stufen

import android.content.Intent
import android.os.Bundle

class CheckActivity : BaseActivity() {
    private val answers = IntArray(Data.questions.size) { -1 }
    private var q = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        page("Wo stehe ich?")
        showQuestion()
    }

    private fun showQuestion() {
        content.removeAllViews()
        val qu = Data.questions[q]
        content.addView(text("Frage ${q + 1} von ${Data.questions.size}", 13f, DIM, top = 0))
        content.addView(text(qu.text, 20f, GOLD, true, 6))
        content.addView(text("Wähle, was heute am ehesten stimmt.", 14f, DIM))
        qu.options.forEachIndexed { i, o ->
            content.addView(button(o.first, if (answers[q] == i) R.drawable.bg_btn_gold else R.drawable.bg_tile_gruen) {
                answers[q] = i
                if (q + 1 < Data.questions.size) { q++; showQuestion() } else showResult()
            }.apply { textSize = 16f; if (answers[q] != i) setTextColor(TEXT) })
        }
        if (q > 0) content.addView(text("‹ Zurück", 15f, GOLD, top = 14).apply { setPadding(dp(8), dp(8), dp(8), dp(8)); setOnClickListener { q--; showQuestion() } })
    }

    private fun showResult() {
        content.removeAllViews()
        val vals = answers.mapIndexed { i, a -> Data.questions[i].options[a].second }
        val avg = vals.sum() / vals.size
        val l = Data.nearest(avg)
        val n = Data.next(l)
        content.addView(text("Deine Selbsteinschätzung heute", 14f, DIM, top = 0))
        content.addView(card(
            text("${l.name}  (${l.v})", 26f, GOLD, true, 0),
            text(l.group, 13f, DIM, top = 2),
            text(l.feel, 16f, TEXT, top = 10),
            accent = l.color
        ))
        content.addView(text("Das ist keine Messung, sondern ein Momentbild. Morgen kann es anders sein.", 13.5f, DIM))
        content.addView(card(
            text("Deine nächsten Schritte" + (n?.let { " Richtung ${it.name}" } ?: ""), 16f, GOLD, true, 0),
            *l.steps.mapIndexed { i, s -> text("${i + 1}. $s", 16f, TEXT, top = 10) }.toTypedArray()
        ))
        content.addView(button("Passende Übungen ansehen", R.drawable.bg_tile_ocker) {
            startActivity(Intent(this, LevelActivity::class.java).putExtra("v", l.v))
        })
        content.addView(button("Ins Tagebuch speichern") {
            Diary.add(this, l.v, "Einordnung")
            AdManager.showInter(this) { finish() }
        })
        content.addView(button("Noch einmal", R.drawable.bg_tile_braun) { q = 0; answers.fill(-1); showQuestion() }.apply { (getChildAt(0) as? android.widget.TextView)?.setTextColor(TEXT) })
        if (avg <= 60) content.addView(text("Wenn es dir länger schlecht geht: Sprich bitte mit einem Arzt oder anderen Menschen. Die Telefonseelsorge ist kostenlos und rund um die Uhr erreichbar: 0800 111 0 111.", 14f, TEXT, top = 16))
        hintBox()
    }
}

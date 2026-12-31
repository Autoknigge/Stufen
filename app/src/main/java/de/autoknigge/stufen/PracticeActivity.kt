package de.autoknigge.stufen

import android.os.Bundle

class PracticeActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val id = intent.getStringExtra("id")
        page("Übungen")
        val list = if (id != null) Data.practices.filter { it.id == id } else Data.practices
        if (id == null) content.addView(text("Kurze Übungen für verschiedene Stufen. Probiere aus, was dir guttut.", 15f, TEXT))
        list.forEach { p ->
            val range = "Stufen ${Data.nearest(p.from).name} bis ${Data.nearest(p.to).name}"
            content.addView(card(
                text("${p.title} · ${p.minutes} Min.", 18f, GOLD, true, 0),
                text(p.intro, 14f, DIM, top = 4),
                *p.steps.mapIndexed { i, s -> text("${i + 1}. $s", 16f, TEXT, top = 8) }.toTypedArray(),
                text(range, 12.5f, DIM, top = 10)
            ))
        }
        hintBox()
    }
}

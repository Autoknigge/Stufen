package de.autoknigge.stufen

import android.os.Bundle

class MotiveActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        page("Meine verborgenen Motive")
        content.addView(text("Manchmal verbergen sich hinter guten Absichten andere Motive. Das sind keine Diagnosen, nur Fragen zur Selbstprüfung. Du entscheidest, was stimmt.", 15.5f, TEXT))
        Life.motives.forEach { (v, f) ->
            content.addView(card(text("„$v“", 17f, TEXT, true, 0), text("Könnte es sein, dass …", 13f, DIM, top = 6), text(f, 16f, GOLD, true, 2)))
        }
        content.addView(card(text("Leitfrage", 14f, DIM, top = 0), text("Welches Bedürfnis steckt vielleicht hinter meinem Verhalten, und wie könnte ich es auf eine andere Weise erfüllen?", 17f, GOLD, true, 4)))
        hintBox()
    }
}

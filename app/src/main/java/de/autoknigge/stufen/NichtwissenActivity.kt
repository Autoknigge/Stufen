package de.autoknigge.stufen

import android.os.Bundle

class NichtwissenActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        page("Die Kunst des Nichtwissens")
        content.addView(text("Eine bewusste Persönlichkeit muss nicht auf alles eine Antwort haben. Prüfe, wo du dich festgelegt hast.", 15.5f, TEXT))
        Life.unknown.forEach { (t, q) -> content.addView(card(text(t, 17f, GOLD, true, 0), text(q, 15.5f, TEXT, top = 6), input("Meine Gedanken …", 2))) }
        content.addView(text("Heute üben: Sage einmal „Das weiß ich nicht“ oder „Da bin ich nicht sicher“.", 15f, GOLD, true, 16))
        hintBox()
    }
}

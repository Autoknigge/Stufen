package de.autoknigge.stufen

import android.os.Bundle

/** Beobachterposition: Gedanken wahrnehmen, statt mit ihnen zu verschmelzen. */
class GedankeActivity : BaseActivity() {
    private val common = listOf("Ich werde nicht ernst genommen.", "Ich schaffe das nicht.", "Ich bin nicht gut genug.", "Alle sind gegen mich.", "Ich habe wieder versagt.", "Das ist unfair.")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        page("Gedanken-Distanz")
        content.addView(text("Ein Gedanke ist ein Ereignis im Kopf, keine Tatsache. Schreibe einen automatischen Gedanken auf oder tippe einen häufigen an.", 15.5f, TEXT))
        val et = input("Mein Gedanke …", 2)
        content.addView(et)
        val out = android.widget.LinearLayout(this).apply { orientation = android.widget.LinearLayout.VERTICAL }
        common.forEach { c -> content.addView(text("• $c", 14.5f, GOLD, top = 2).apply { setPadding(dp(4), dp(8), dp(4), dp(8)); setOnClickListener { et.setText(c) } }) }
        content.addView(button("Betrachten") {
            val g = et.text.toString().trim().trimEnd('.', '!', '?')
            out.removeAllViews()
            if (g.isNotEmpty()) {
                out.addView(card(
                    text("Automatischer Gedanke", 13f, DIM, top = 0), text("„$g.“", 17f, TEXT, top = 2),
                    text("Bewusstere Betrachtung", 13f, DIM, top = 12), text("Ich bemerke, dass ich den Gedanken habe: „$g“.", 17f, GOLD, true, 2),
                    text("Der Unterschied: Du nimmst den Gedanken wahr, statt automatisch mit ihm zu verschmelzen.", 13.5f, DIM, top = 8)
                ))
                out.addView(card(
                    text("Drei Fragen dazu", 15f, GOLD, true, 0),
                    text("1. Ist das eine Tatsache oder eine Deutung?", 15.5f, TEXT, top = 8),
                    text("2. Was würde ich einer guten Freundin oder einem guten Freund dazu sagen?", 15.5f, TEXT, top = 6),
                    text("3. Welche andere, hilfreichere Sicht ist möglich?", 15.5f, TEXT, top = 6)
                ))
            }
        })
        content.addView(out)
        hintBox()
    }
}

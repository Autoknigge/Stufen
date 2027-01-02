package de.autoknigge.stufen

import android.content.Intent
import android.os.Bundle

class PraxisActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        page("Praxis")
        content.addView(text("Kleine Wege, wieder in dich zu kommen. Wähle, was heute passt.", 15f, TEXT))
        content.addView(card(text("🌿 Übungen", 18f, GOLD, true, 0), text("Atmung, Erdung, Sorgen sortieren, Dankbarkeit und mehr. 2 bis 15 Minuten.", 14.5f, TEXT, top = 4),
            button("Übungen öffnen", R.drawable.bg_tile_ocker) { startActivity(Intent(this, PracticeActivity::class.java)) }))
        content.addView(card(text("🌬 Raum-Check", 18f, GOLD, true, 0), text("Gefühl benennen, im Körper ankern, Raum geben. Geführt, 1 bis 2 Minuten.", 14.5f, TEXT, top = 4),
            button("Raum-Check starten", R.drawable.bg_tile_gruen) { startActivity(Intent(this, RaumActivity::class.java)) }))
        content.addView(card(text("〰 Schwingung anheben", 18f, GOLD, true, 0), text("Ein Weg in fünf Schritten mit Präsenz-Übungen.", 14.5f, TEXT, top = 4),
            button("Zum Weg", R.drawable.bg_tile_braun) { startActivity(Intent(this, SchwingungActivity::class.java)) }.apply { setTextColor(TEXT) }))
        content.addView(card(text("✨ Energie-Landkarte", 18f, GOLD, true, 0), text("Energiearbeit kennenlernen: Grundannahmen, Techniken, sieben Chakren und vier Übungen.", 14.5f, TEXT, top = 4),
            button("Zur Energie-Landkarte", R.drawable.bg_tile_ocker) { startActivity(Intent(this, EnergieActivity::class.java)) }))
        hintBox()
    }
}

package de.autoknigge.stufen

import android.content.Intent
import android.os.Bundle

class BewusstActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        page("Bewusst leben")
        content.addView(image(R.drawable.img_verbinden, 150))
        content.addView(text("Bewusstheit zeigt sich im Alltag: in Beziehungen, im Gespräch, im Konflikt und in dem, was du in die Welt bringst.", 15.5f, TEXT))
        fun entry(title: String, d: String, c: Class<*>) = content.addView(card(text(title, 18f, GOLD, true, 0), text(d, 14.5f, TEXT, top = 4),
            button("Öffnen", R.drawable.bg_tile_gruen) { startActivity(Intent(this, c)) }.apply { setTextColor(TEXT) }))
        entry("🧭 Sieben Lebensbereiche", "Alltagssituationen, in denen du dein eigenes Verhalten reflektierst.", LebensbereicheActivity::class.java)
        entry("🤝 Vom Ich zum Wir", "Mitgefühl und Verbundenheit üben, mit einer Wochenaufgabe.", WirActivity::class.java)
        entry("🎭 Meine verborgenen Motive", "Mögliche Hintergründe deines Verhaltens, als Fragen zur Selbstprüfung.", MotiveActivity::class.java)
        entry("❔ Die Kunst des Nichtwissens", "Eigene Sichtweisen hinterfragen und Unsicherheit aushalten.", NichtwissenActivity::class.java)
        entry("🌟 Mein Beitrag", "Was wird durch mein Dasein ein wenig besser?", BeitragActivity::class.java)
        hintBox()
    }
}

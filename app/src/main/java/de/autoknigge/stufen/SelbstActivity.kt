package de.autoknigge.stufen

import android.content.Intent
import android.os.Bundle

class SelbstActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        page("Selbsterkenntnis")
        content.addView(image(R.drawable.img_schatten, 150))
        content.addView(text("Hier schaust du genauer hin: Was hält mich fest, und wie echt sind meine guten Tage?", 15f, TEXT))
        listOf(
            Triple("📊 Schaubild: Emotionale Frequenz", "Das Schaubild mit allen Emotionen von Scham bis Erleuchtung. Zoomen mit zwei Fingern.", SchaubildActivity::class.java),
            Triple("🌌 Zurück zum Sein", "Du bist nicht deine Gedanken, Gefühle und dein Körper: die fünf Erkenntnisschritte, die Verwechslung, das Ego.", SeinActivity::class.java),
            Triple("👁 Das Bewusstsein hinter dem Erleben", "Beobachterposition: Gedanken, Gefühle und Körper wahrnehmen, ohne ihnen ausgeliefert zu sein.", BeobachterActivity::class.java),
            Triple("🌊 Tiefe Gefühlsarbeit", "Gefühle annehmen und sehen, was darunter liegt: Tiefen-Leiter, geführte Übung, Begleitung zu zweit.", TiefeActivity::class.java),
            Triple("🧬 Wie entwickelt sich Bewusstsein?", "Horizontale und vertikale Entwicklung und die Landkarte dieser App.", EntwicklungActivity::class.java),
            Triple("💧 Was liegt unter meinem Gefühl?", "Geführte Reise in sechs Fragen: vom Auslöser bis zum bewussten Handeln.", GefuehlActivity::class.java),
            Triple("☁ Gedanken-Distanz", "Gedanken beobachten, statt mit ihnen zu verschmelzen.", GedankeActivity::class.java),
            Triple("🪞 Der Spiegel", "Wenn mich jemand ärgert: Was könnte ich über mich lernen?", SpiegelActivity::class.java),
            Triple("🌱 Über diese App", "Leitgedanke und die drei Ebenen: Wissen, Erfahrung, Denkmodell.", UeberActivity::class.java)
        ).forEach { (t, d, c) -> content.addView(card(text(t, 17f, GOLD, true, 0), text(d, 14.5f, TEXT, top = 4), button("Öffnen", R.drawable.bg_tile_gruen) { startActivity(Intent(this, c)) }.apply { setTextColor(TEXT) })) }
        val typ = Types.get(this)
        content.addView(card(text("🔷 Enneagramm (optional)", 18f, GOLD, true, 0),
            text(if (typ != null) "Dein Typ: ${typ.n} – ${typ.name}" else "Noch kein Typ gewählt. Du kannst ihn auch offen lassen.", 14.5f, TEXT, top = 4),
            button("Mein Typ", R.drawable.bg_tile_ocker) { startActivity(Intent(this, TypeActivity::class.java)) }))
        content.addView(card(text("🔍 Ego-Check", 18f, GOLD, true, 0),
            text("Gegenfragen, damit ein hoher Wert nicht nur schön aussieht:", 14.5f, TEXT, top = 4),
            *Types.egoCheck.map { text("• $it", 14.5f, TEXT, top = 6) }.toTypedArray(),
            text("Zum Ego-Check kommst du auch automatisch ab Stufe 350 im Ergebnis.", 12.5f, DIM, top = 8)))
        content.addView(card(text("⚡ Auslöser", 18f, GOLD, true, 0),
            text("Beim Einordnen kannst du Kritik, Kontrolle, Ablehnung oder Überlastung antippen. Im Tagebuch siehst du dann deine Muster.", 14.5f, TEXT, top = 4),
            button("Jetzt einordnen", R.drawable.bg_tile_gruen) { startActivity(Intent(this, CheckActivity::class.java)) }))
        hintBox()
    }
}

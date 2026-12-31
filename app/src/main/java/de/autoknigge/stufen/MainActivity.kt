package de.autoknigge.stufen

import android.content.Intent
import android.os.Bundle
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import java.util.Calendar

class MainActivity : BaseActivity() {
    companion object {
        private const val URL_HOME = "https://autoknigge.de"
        private const val URL_APPS = "https://autoknigge.de/apps/"
        private const val URL_IMPRINT = "https://autoknigge.de/impressum"
        private const val URL_PRIVACY = "https://autoknigge.de/stufen/datenschutz.html"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        page("", startAd = true, autoStart = false)
        val v = try { packageManager.getPackageInfo(packageName, 0).versionName } catch (e: Exception) { "" }
        val logo = android.widget.FrameLayout(this)
        logo.addView(android.widget.ImageView(this).apply {
            setImageResource(R.drawable.header_logo); adjustViewBounds = true
            contentDescription = "Stufen des Bewusstseins"
        }, android.widget.FrameLayout.LayoutParams(-1, -2))
        val ver = TextView(this).apply {
            text = (v ?: "").split(".").take(2).joinToString("."); textSize = 12f; setTextColor(GOLD)
            layoutParams = android.widget.FrameLayout.LayoutParams(-2, -2, Gravity.BOTTOM or Gravity.START).apply { leftMargin = dp(12); bottomMargin = dp(44) }
        }
        logo.addView(ver)
        // Version im freien Streifen links neben "Sich selbst besser verstehen" (ca. 4 % von links, 74 % von oben)
        logo.post {
            val w = logo.width
            if (w > 0) (ver.layoutParams as android.widget.FrameLayout.LayoutParams).apply {
                leftMargin = (w * 0.035f).toInt(); bottomMargin = (w * 0.581f * 0.255f - dp(8)).toInt()
                ver.layoutParams = this
            }
        }
        content.addView(logo)
        content.addView(text("Wer bin ich, wenn ich für einen Augenblick aufhöre, mich mit meinen Gedanken, Gefühlen und meiner Geschichte zu identifizieren?", 17f, GOLD, true, 10).apply { gravity = Gravity.CENTER })
        content.addView(text("Du bist nicht nur das, was du denkst, fühlst und erlebst. Du kannst dein Erleben wahrnehmen.", 15.5f, TEXT, top = 4).apply { gravity = Gravity.CENTER })
        content.addView(button("🌌 Zurück zum Sein") { startActivity(Intent(this, SeinActivity::class.java)) })
        content.addView(button("✨ Die Reise beginnen") { startActivity(Intent(this, ReiseActivity::class.java)) })
        content.addView(button("👁 Das Bewusstsein hinter dem Erleben", R.drawable.bg_tile_gruen) { startActivity(Intent(this, BeobachterActivity::class.java)) }.apply { setTextColor(TEXT) })

        val t1 = tile("🧭", "Standort", "Orientierung auf der Skala", R.drawable.bg_tile_gruen) { startActivity(Intent(this, CheckActivity::class.java)) }
        val t2 = tile("🪜", "Die 17 Stufen", "Von Scham bis Frieden", R.drawable.bg_tile_ocker) { startActivity(Intent(this, ScaleActivity::class.java)) }
        val t3 = tile("🌿", "Praxis", "Übungen, Raum-Check", R.drawable.bg_tile_braun) { startActivity(Intent(this, PraxisActivity::class.java)) }
        val t4 = tile("🔷", "Selbsterkenntnis", "Ego-Check, Enneagramm", R.drawable.bg_tile_gruen) { startActivity(Intent(this, SelbstActivity::class.java)) }
        val t5 = tile("📓", "Tagebuch", "Verlauf, Wochen-Spiegel", R.drawable.bg_tile_ocker) { startActivity(Intent(this, DiaryActivity::class.java)) }
        val t6 = tile("⚙", "Einstellungen", "Glossar, Sicherung", R.drawable.bg_tile_braun) { startActivity(Intent(this, SettingsActivity::class.java)) }
        content.addView(row(t1, t2)); content.addView(row(t3, t4)); val t7 = tile("🤝", "Bewusst leben", "Alltag, Beziehungen, Beitrag", R.drawable.bg_tile_gruen) { startActivity(Intent(this, BewusstActivity::class.java)) }
        val t8 = tile("🌱", "Über diese App", "Leitgedanke", R.drawable.bg_tile_ocker) { startActivity(Intent(this, UeberActivity::class.java)) }
        content.addView(row(t5, t6)); content.addView(row(t7, t8))

        val day = Calendar.getInstance().get(Calendar.DAY_OF_YEAR)
        val m = Data.moments[day % Data.moments.size]
        val evening = text("🌙 " + m.evening, 15f, GOLD, top = 8).apply { visibility = android.view.View.GONE }
        content.addView(card(
            text("🌅 Bewusstheitsmoment heute", 15f, GOLD, true, 0),
            text(m.title, 19f, TEXT, true, 6),
            text(m.body, 15f, TEXT, top = 6),
            text("Deine Aufgabe: " + m.task, 15f, GOLD, true, 10),
            text("Abendfrage anzeigen", 14f, GOLD, top = 10).apply { Ui.underline(this); setPadding(0, dp(8), dp(8), dp(8)); setOnClickListener { evening.visibility = android.view.View.VISIBLE; visibility = android.view.View.GONE } },
            evening
        ))

        val last = Diary.all(this).lastOrNull()
        if (last != null) {
            val l = Data.byValue(last.v)
            content.addView(card(
                text("Zuletzt eingeordnet: ${l.name} (${l.v})", 15f, TEXT, true, 0),
                text("Dein nächster Schritt: " + (Data.next(l)?.let { "Richtung ${it.name}" } ?: "Stille und Dankbarkeit pflegen"), 14f, DIM, top = 4),
                button("Weiter mit ${l.name}") { startActivity(Intent(this, LevelActivity::class.java).putExtra("v", l.v)) },
                accent = l.color
            ))
        }

        hintBox()

        val links = LinearLayout(this).apply { gravity = Gravity.CENTER; orientation = LinearLayout.HORIZONTAL }
        fun link(label: String, url: String?, v: android.view.View? = null): TextView = TextView(this).apply {
            text = label; textSize = 12.5f; setTextColor(GOLD); setPadding(dp(6), dp(10), dp(6), dp(10)); Ui.underline(this)
            if (url != null) setOnClickListener { Ui.openUrl(this@MainActivity, url) }
        }
        links.addView(link("Datenschutz", URL_PRIVACY)); links.addView(link("Impressum", URL_IMPRINT))
        adLink = link("Werbe-Einstellungen", null)
        links.addView(adLink)
        content.addView(links)
        // Der Link wird erst im Start-Ablauf an die AdManager-Instanz gebunden.
        ads = AdManager(this, adBox, adLink, true)
        content.addView(text("Kostenlos, finanziert durch Werbung. Einstellungen jederzeit änderbar.", 12.5f, TEXT).apply { gravity = Gravity.CENTER })

        val slot = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; visibility = android.view.View.GONE
            layoutParams = LinearLayout.LayoutParams(-1, -2).apply { topMargin = dp(12) } }
        content.addView(slot)
        content.addView(link("Eine Idee von autoknigge.de", URL_HOME).apply { gravity = Gravity.CENTER; textSize = 14f })
        content.addView(link("Weitere Apps von autoknigge.de", URL_APPS).apply { gravity = Gravity.CENTER })

        Intro.run(this) {
            ads.start()
            val pr = getSharedPreferences("stufen", android.content.Context.MODE_PRIVATE)
            if (!pr.getBoolean("reise_seen", false)) { pr.edit().putBoolean("reise_seen", true).apply(); startActivity(Intent(this, ReiseActivity::class.java)) }
            ads.loadNative(slot, GOLD, TEXT, PANEL)
            AdManager.preloadInter(this)
        }
    }
}

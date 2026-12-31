package de.autoknigge.stufen

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.Toast

class SettingsActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        page("Einstellungen & Glossar")
        content.addView(text("Sicherung deines Tagebuchs", 18f, GOLD, true, 4))
        content.addView(text("Deine Einträge liegen nur auf diesem Handy. Mit der Sicherung kannst du sie als Text weitergeben, zum Beispiel an dich selbst per E-Mail, und später wieder einlesen.", 14.5f, DIM))
        content.addView(button("Sicherung senden / speichern") {
            val i = Intent(Intent.ACTION_SEND).setType("text/plain")
                .putExtra(Intent.EXTRA_SUBJECT, "Stufen des Bewusstseins: Sicherung")
                .putExtra(Intent.EXTRA_TEXT, Diary.export(this))
            startActivity(Intent.createChooser(i, "Sicherung"))
        })
        content.addView(button("Sicherung einlesen", R.drawable.bg_tile_ocker) {
            val et = EditText(this).apply { hint = "Sicherungstext hier einfügen"; minLines = 4 }
            AlertDialog.Builder(this).setTitle("Sicherung einlesen").setView(et)
                .setPositiveButton("Einlesen") { _, _ ->
                    val n = Diary.import(this, et.text.toString())
                    Toast.makeText(this, if (n < 0) "Der Text ist keine gültige Sicherung." else "$n Einträge hinzugefügt.", Toast.LENGTH_LONG).show()
                }.setNegativeButton("Abbrechen", null).show()
        })
        content.addView(button("Alle Einträge löschen", R.drawable.bg_tile_braun) {
            AlertDialog.Builder(this).setMessage("Wirklich alle Tagebuch-Einträge löschen?")
                .setPositiveButton("Löschen") { _, _ -> Diary.clear(this); Toast.makeText(this, "Gelöscht.", Toast.LENGTH_SHORT).show() }
                .setNegativeButton("Abbrechen", null).show()
        }.apply { setTextColor(TEXT) })

        content.addView(text("Glossar", 18f, GOLD, true, 24))
        Data.glossary.forEach { (k, v) -> content.addView(card(text(k, 16f, GOLD, true, 0), text(v, 14.5f, TEXT, top = 4))) }
        hintBox()
    }
}

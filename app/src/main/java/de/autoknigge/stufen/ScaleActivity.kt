package de.autoknigge.stufen

import android.content.Intent
import android.os.Bundle

class ScaleActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        page("Die Stufen")
        content.addView(text("Von unten nach oben: vom Überleben zum Gestalten. Tippe auf eine Stufe.", 15f, TEXT))
        Data.levels.reversed().forEach { l ->
            content.addView(levelChip(l) { startActivity(Intent(this, LevelActivity::class.java).putExtra("v", l.v)) })
        }
        hintBox()
    }
}

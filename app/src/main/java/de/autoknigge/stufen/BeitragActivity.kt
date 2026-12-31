package de.autoknigge.stufen

import android.content.Context
import android.os.Bundle
import org.json.JSONArray
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class BeitragActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        page("Mein Beitrag")
        render()
    }

    private fun load(): List<Pair<Long, String>> {
        val a = JSONArray(getSharedPreferences("stufen", Context.MODE_PRIVATE).getString("beitrag", "[]"))
        return (0 until a.length()).map { val o = a.getJSONObject(it); o.getLong("t") to o.getString("n") }
    }

    private fun render() {
        content.removeAllViews()
        content.addView(text("Was wird durch mein Dasein ein wenig besser?", 20f, GOLD, true, 0))
        content.addView(text("Eine kleine Handlung, ein freundliches Wort, ein Moment, in dem du da warst. Du musst die Welt nicht retten.", 15f, TEXT))
        val et = input("Heute habe ich …", 2)
        content.addView(et)
        content.addView(button("Festhalten") {
            val t = et.text.toString().trim()
            if (t.isNotEmpty()) {
                val a = JSONArray(); load().forEach { a.put(org.json.JSONObject().put("t", it.first).put("n", it.second)) }
                a.put(org.json.JSONObject().put("t", System.currentTimeMillis()).put("n", t))
                getSharedPreferences("stufen", Context.MODE_PRIVATE).edit().putString("beitrag", a.toString()).apply(); render()
            }
        })
        val list = load().reversed()
        if (list.isNotEmpty()) content.addView(text("Mein Beitrag bisher", 17f, GOLD, true, 18))
        val f = SimpleDateFormat("dd.MM.yyyy", Locale.GERMANY)
        list.take(20).forEach { (t, n) -> content.addView(card(text(f.format(Date(t)), 12.5f, DIM, top = 0), text(n, 16f, TEXT, top = 2))) }
        hintBox()
    }
}

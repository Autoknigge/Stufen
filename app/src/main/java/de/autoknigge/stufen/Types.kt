package de.autoknigge.stufen

import android.content.Context

/** Enneagramm-Typ als Reflexionsmodell: Struktur (Typ) und Zustand (Stufe) bleiben getrennt. */
class EType(
    val n: Int, val name: String, val trap: String, val growth: String, val ask: String,
    val stress: List<Int>, val fake: List<Int>, val window: List<Int>, val fakeText: String,
    val reframe: Map<String, String>
)

object Types {
    val triggers = listOf("Kritik", "Kontrolle", "Ablehnung", "Überlastung")

    val all = listOf(
        EType(1, "Der Perfektionist", "Groll und innere Strenge, oft getarnt als „Ordnung“ und „Vernunft“.",
            "Gelassenheit, Annahme, Lockerlassen.", "Wo verwechsle ich gerade Korrektheit mit Sicherheit?",
            listOf(150, 175), listOf(400), listOf(250, 350),
            "Vernunft kann bei dir manchmal Strenge sein: „Ich habe recht“ statt echtem Verstehen.",
            mapOf("Kritik" to "Kritik heißt nicht, dass du falsch bist. Was davon ist brauchbar?",
                "Kontrolle" to "Du musst nicht alles richtig machen, damit es gut ist. Was reicht heute?",
                "Ablehnung" to "Du darfst gemocht werden, auch mit Fehlern.",
                "Überlastung" to "Streiche eine Aufgabe, die nur „perfekt“ sein soll.")),
        EType(2, "Der Helfer", "Stolz und Bedürftigkeit: „Ich gebe, damit ich geliebt werde.“",
            "Anbindung an dich selbst, gesunde Grenzen, Demut.", "Was brauche ich gerade, unabhängig davon, ob ich gebraucht werde?",
            listOf(125, 175), listOf(500), listOf(200, 250),
            "Liebe kann bei dir manchmal Geben sein, um gebraucht zu werden.",
            mapOf("Kritik" to "Du musst nicht gefallen, um wertvoll zu sein. Was brauchst du jetzt?",
                "Kontrolle" to "Sage heute einmal Nein, ohne es zu erklären.",
                "Ablehnung" to "Frage dich: Was gebe ich gerade, und was hoffe ich dafür zu bekommen?",
                "Überlastung" to "Hilfe darf warten. Was brauchst du zuerst?")),
        EType(3, "Der Macher", "Eitelkeit und Leistung: Selbstwert über Wirkung und Erfolg.",
            "Ehrlichkeit, Sein statt Schein, Selbstwert.", "Welche Emotion unter dem Tempo darf gerade da sein?",
            listOf(175, 125), listOf(200, 400), listOf(250, 350),
            "Mut und Vernunft können bei dir manchmal Leistung sein, die Gefühle überdeckt.",
            mapOf("Kritik" to "Du bist mehr als dein Ergebnis. Was fühlst du unter dem Ärger?",
                "Kontrolle" to "Bremse einmal bewusst ab, bevor du wieder funktionierst.",
                "Ablehnung" to "Welcher Teil von dir wird gerade nicht gesehen?",
                "Überlastung" to "Fünf Minuten ohne Ziel. Was meldet sich dabei?")),
        EType(4, "Der Individualist", "Scham, Melancholie und Sehnsucht nach dem, was fehlt.",
            "Gleichmut, nüchterne Präsenz, Verankerung.", "Was ist hier gerade wirklich, ohne dramatische Rahmung?",
            listOf(20, 75), listOf(500), listOf(200, 250),
            "Tiefe Gefühle können bei dir manchmal Drama sein, das Nähe auf Abstand hält.",
            mapOf("Kritik" to "Es sagt etwas über eine Handlung, nicht über dein ganzes Sein.",
                "Kontrolle" to "Suche eine kleine, gewöhnliche Aufgabe und mache sie ganz.",
                "Ablehnung" to "Was davon ist Tatsache und was Geschichte?",
                "Überlastung" to "Mache eines nach dem anderen. Das Gewöhnliche trägt.")),
        EType(5, "Der Beobachter", "Rückzug und Angst vor Überforderung: Kopf statt Körper.",
            "Mut, Teilhabe, verkörperte Präsenz.", "Ein kleiner Schritt in den Raum oder Kontakt, ohne alles zu lösen.",
            listOf(100, 50), listOf(400), listOf(200, 310),
            "Vernunft kann bei dir manchmal Rückzug in den Kopf sein, statt Präsenz.",
            mapOf("Kritik" to "Atme erst, denke später. Der Körper darf mitreden.",
                "Kontrolle" to "Sage, was du brauchst, in einem Satz.",
                "Ablehnung" to "Bleibe in Kontakt, auch kurz. Ein Satz genügt.",
                "Überlastung" to "Gehe zehn Minuten raus. Dein Körper ordnet vieles neu.")),
        EType(6, "Der Loyale", "Angst, Zweifel und Alarmbereitschaft.",
            "Vertrauen, innere Ruhe, eigene Autorität.", "Was ist ein belegter Fakt, und was ist ein Katastrophen-Szenario?",
            listOf(100, 150), listOf(310), listOf(250, 350),
            "Bereitwilligkeit kann bei dir manchmal Anpassung sein, um sicher zu sein.",
            mapOf("Kritik" to "Trenne Fakt und Befürchtung: Was wurde genau gesagt?",
                "Kontrolle" to "Was ist deine eigene Meinung, ganz unabhängig von anderen?",
                "Ablehnung" to "Wie belegt ist das? Schreibe zwei Fakten auf.",
                "Überlastung" to "Sortiere: Was ist dringend, was nur beunruhigend?")),
        EType(7, "Der Genießer", "Gier, Flucht in Optionen und Ablenkung.",
            "Tiefe, Bleiben, Schmerz und Leere aushalten.", "Bei welchem Gefühl drücke ich gerade auf „Weiter“?",
            listOf(125, 100), listOf(540), listOf(250, 350),
            "Freude kann bei dir manchmal Flucht vor unangenehmen Gefühlen sein.",
            mapOf("Kritik" to "Bleibe fünf Minuten bei der Kritik, ohne umzudeuten.",
                "Kontrolle" to "Eine Sache zu Ende bringen, auch wenn es zäh ist.",
                "Ablehnung" to "Fühle es, bevor du dich ablenkst. Wie fühlt es sich im Körper an?",
                "Überlastung" to "Streiche etwas, statt zusätzlich etwas Schönes zu planen.")),
        EType(8, "Der Kämpfer", "Zorn und Dominanz: Schutz durch Härte.",
            "Offenheit, Verwundbarkeit, Mitgefühl.", "Wo schützt Härte gerade einen verletzlichen Punkt?",
            listOf(150, 175), listOf(200), listOf(350, 500),
            "Mut kann bei dir manchmal Härte sein, die Weichheit verhindert.",
            mapOf("Kritik" to "Was in dir fühlt sich getroffen? Das ist der wichtige Punkt.",
                "Kontrolle" to "Gib heute bewusst etwas ab und schau, was passiert.",
                "Ablehnung" to "Verletzt sein ist erlaubt. Sag es mit einem weichen Satz.",
                "Überlastung" to "Du musst nicht alles tragen. Bitte um eine konkrete Hilfe.")),
        EType(9, "Der Vermittler", "Trägheit und Selbstvergessenheit: Betäubung statt Position.",
            "Lebendigkeit, Mut zur eigenen Position.", "Was will ich, selbst wenn es Reibung erzeugt?",
            listOf(50, 125), listOf(250), listOf(200, 310),
            "Neutralität kann bei dir manchmal Betäubung sein, um Konflikten auszuweichen.",
            mapOf("Kritik" to "Was ist deine Sicht darauf? Sage sie in einem Satz.",
                "Kontrolle" to "Benenne etwas, das du wirklich willst, auch klein.",
                "Ablehnung" to "Bleibe bei dir. Was wünschst du dir von der Situation?",
                "Überlastung" to "Wähle eine Sache, die für dich wichtig ist, und lasse den Rest."))
    )

    fun get(c: Context): EType? {
        val n = c.getSharedPreferences("stufen", Context.MODE_PRIVATE).getInt("typ", 0)
        return all.firstOrNull { it.n == n }
    }

    fun set(c: Context, n: Int) = c.getSharedPreferences("stufen", Context.MODE_PRIVATE).edit().putInt("typ", n).apply()

    val egoCheck = listOf(
        "Kannst du auch dann innerlich ruhig bleiben, wenn dir jemand widerspricht?",
        "Kannst du einen Fehler eingestehen, ohne dich zu rechtfertigen?",
        "Kannst du anderen ihren eigenen Entwicklungsweg zugestehen?",
        "Ist deine innere Ruhe auch unter Belastung vorhanden?",
        "Ist das echte Ruhe, oder weiche ich einem Konflikt aus?"
    )
}

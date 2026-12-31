package de.autoknigge.stufen

import android.os.Bundle

class UeberActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        page("Über diese App")
        content.addView(image(R.drawable.img_stufen, 150))
        content.addView(card(
            text("Unser Leitgedanke", 18f, GOLD, true, 0),
            text("Es geht nicht darum, ein besserer Mensch zu sein als andere. Es geht darum, menschlicher zu werden.", 17f, TEXT, true, 10),
            text("Bewusstheit zeigt sich nicht darin, auf welcher Stufe du dich siehst, sondern darin, wie du dem Leben und anderen Menschen begegnest. Die Skala gibt Orientierung, niemals eine Rangordnung. Sie bewertet weder dich noch andere.", 15.5f, TEXT, top = 10)
        ))
        content.addView(card(
            text("Leitbild", 17f, GOLD, true, 0),
            text("Unser Körper ist unser vorübergehendes Zuhause, das Instrument, durch das wir das Leben erfahren und gestalten. Es geht nicht darum, jemand anderes zu werden, sondern immer weniger mit dem verwechselt zu werden, was wir nicht sind. Erkenne das Sein. Durchschaue die Identifikation. Erlebe das Leben bewusst.", 15.5f, TEXT, top = 10),
            text("Eine Einladung zur Selbsterkenntnis, keine Selbstoptimierung. Eine spirituell-philosophische Grundannahme, keine wissenschaftliche Aussage.", 13f, DIM, top = 8),
            text("Zwei Leitsätze", 16f, GOLD, true, 16),
            text("Du kannst dein Leben verändern, ohne dich selbst zu erkennen. Du kannst dich selbst erkennen, ohne dein Leben zu verändern. Wirkliche Entwicklung beginnt dort, wo beides zusammenkommt.", 15.5f, TEXT, top = 10),
            text("Du bist nicht nur das, was du denkst, fühlst und erlebst. Du kannst lernen, dein eigenes Erleben bewusst wahrzunehmen und dadurch freier mit dir selbst und der Welt umzugehen.", 15.5f, GOLD, true, 12)
        ))
        content.addView(card(
            text("Drei Ebenen, sauber getrennt", 17f, GOLD, true, 0),
            text("1. Psychologisches Wissen", 15.5f, TEXT, true, 10),
            text("Die Übungen sind inspiriert von Achtsamkeit, Emotionsregulation, Selbstmitgefühl und Methoden der kognitiven Verhaltenstherapie.", 14.5f, DIM, top = 2),
            text("2. Deine eigene Erfahrung", 15.5f, TEXT, true, 10),
            text("Dein Spüren, deine Beobachtung und deine Notizen. Du bist die Expertin oder der Experte für dein Leben.", 14.5f, DIM, top = 2),
            text("3. Das Denkmodell", 15.5f, TEXT, true, 10),
            text("Die Stufenskala geht auf den Arzt David Hawkins zurück. Sie ist ein spirituelles Denkmodell. Ihre Zahlen sind wissenschaftlich nicht als Messverfahren belegt.", 14.5f, DIM, top = 2)
        ))
        content.addView(card(
            text("Ohne Leistungsdruck", 17f, GOLD, true, 0),
            text("• Du musst nicht perfekt werden, um bewusster zu leben.\n• Du musst nicht immer glücklich sein, um Frieden zu erfahren.\n• Du musst nicht über anderen stehen, um dich zu entwickeln.\n• Liebe heißt nicht, alles zu akzeptieren. Frieden heißt nicht, Konflikten auszuweichen.\n• Schwierige Tage und Schwankungen gehören dazu.", 15f, TEXT, top = 8)
        ))
        content.addView(text("Erkenne dich. Verstehe dich. Entwickle dich. Verbinde dich.", 16f, GOLD, true, 16).apply { gravity = android.view.Gravity.CENTER })
        hintBox()
    }
}

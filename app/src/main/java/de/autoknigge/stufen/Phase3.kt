package de.autoknigge.stufen

class Area(val title: String, val emoji: String, val ask: String, val scene: String, val qs: List<String>)

object Life {
    val areas = listOf(
        Area("Ich selbst", "🧍", "Wie gehe ich mit mir um?", "Du machst einen Fehler, den niemand bemerkt.",
            listOf("Wie spreche ich innerlich mit mir?", "Würde ich mit einem guten Freund genauso reden?", "Kann ich aus dem Fehler lernen, ohne mich hart zu verurteilen?", "Was brauche ich gerade, damit es mir besser geht?")),
        Area("Partnerschaft", "💞", "Liebe ich oder brauche ich?", "Dein Partner oder deine Partnerin kommt gereizt nach Hause.",
            listOf("Beziehe ich die Stimmung sofort auf mich?", "Kann ich fragen, statt zu vermuten?", "Was brauche ich, und sage ich es klar?", "Kann ich Nähe geben, ohne etwas dafür zu erwarten?")),
        Area("Familie", "🏡", "Begegne ich Menschen offen oder mit Erwartungen?", "Ein Familienmitglied gibt dir ungefragt einen Rat.",
            listOf("Höre ich die Sorge hinter dem Rat?", "Welche alte Rolle übernehme ich sofort?", "Kann ich freundlich danken und trotzdem meinen Weg gehen?", "Welche Erwartung habe ich selbst an die anderen?")),
        Area("Kommunikation", "🗣", "Höre ich zu oder verteidige ich mich?", "Jemand kritisiert dich vor anderen Menschen.",
            listOf("Reagiere ich sofort mit Verteidigung?", "Fühle ich mich persönlich angegriffen?", "Kann ich zunächst zuhören?", "Kann ich zwischen berechtigter Kritik und persönlicher Abwertung unterscheiden?", "Kann ich ruhig bleiben, ohne mich unterzuordnen?")),
        Area("Konflikte", "⚖", "Will ich verstehen oder gewinnen?", "Ein Streit über eine Kleinigkeit wird immer heftiger.",
            listOf("Worum geht es wirklich?", "Will ich recht haben oder eine Lösung?", "Was braucht die andere Seite, und was brauche ich?", "Was wäre ein erster Schritt zur Beruhigung?")),
        Area("Arbeit", "💼", "Handle ich aus Sinn oder aus Anerkennungsbedürfnis?", "Dein Beitrag wird in einer Besprechung nicht erwähnt.",
            listOf("Was genau trifft mich daran?", "Brauche ich gerade Anerkennung, oder geht es um die Sache?", "Kann ich meinen Beitrag sachlich sichtbar machen?", "Was ist mir an meiner Arbeit wirklich wichtig?")),
        Area("Gesellschaft", "🌍", "Trage ich zu Verbindung oder Trennung bei?", "Im Netz siehst du einen Beitrag, der dich empört.",
            listOf("Was in mir wird gerade angesprochen?", "Möchte ich verstehen oder nur recht behalten?", "Würde ich das auch jemandem ins Gesicht sagen?", "Was kann ich tun, das Verbindung fördert?"))
    )

    val motives = listOf(
        "Ich helfe jedem" to "Möchte ich gebraucht werden?",
        "Ich bin immer freundlich" to "Vermeide ich damit Konflikte?",
        "Ich kontrolliere alles" to "Habe ich Angst vor Unsicherheit?",
        "Ich muss recht haben" to "Brauche ich Bestätigung?",
        "Ich ziehe mich zurück" to "Möchte ich nicht verletzt werden?",
        "Ich bin besonders spirituell" to "Möchte ich mich überlegen fühlen?"
    )

    val unknown = listOf(
        "Meinung und Wissen" to "Was davon weiß ich wirklich, und was glaube ich nur?",
        "Eigene Überzeugungen" to "Welche Überzeugung habe ich lange nicht mehr hinterfragt?",
        "Widersprüche" to "Wo kann ich zwei gegensätzliche Dinge gleichzeitig gelten lassen?",
        "Andere Sichtweisen" to "Welche Perspektive lehne ich sofort ab, ohne sie zu kennen?",
        "Nicht vorschnell urteilen" to "Wen habe ich zu schnell eingeordnet?",
        "Fehler als Erkenntnis" to "Was hat mir ein Irrtum Wertvolles gezeigt?"
    )

    val skills = listOf(
        "Zuhören, ohne sofort zu urteilen" to "Wiederhole in eigenen Worten, was du gehört hast, bevor du antwortest.",
        "Verstehen, ohne zuzustimmen" to "Sage: „Ich kann nachvollziehen, warum du so denkst.“ Du musst nicht einverstanden sein.",
        "Vergeben, ohne Schädliches zu akzeptieren" to "Vergeben ist ein innerer Schritt. Grenzen darfst du trotzdem behalten.",
        "Grenzen setzen, ohne abzuwerten" to "Sage „Das möchte ich nicht“, ohne den anderen anzugreifen.",
        "Helfen, ohne sich aufzugeben" to "Prüfe vor dem Ja: Habe ich selbst genug Kraft dafür?",
        "Unterschiedlichkeit aushalten" to "Lass heute eine fremde Meinung stehen, ohne sie zu korrigieren.",
        "Verantwortung für die eigene Wirkung" to "Frage: Wie kommt mein Verhalten bei anderen an?"
    )

    val weekly = listOf(
        "Begegne in dieser Woche einem Menschen, dessen Sichtweise du normalerweise ablehnst, mit aufrichtigem Interesse. Nicht, um ihn zu überzeugen, sondern um ihn besser zu verstehen.",
        "Höre in dieser Woche an drei Tagen jemandem zehn Minuten zu, ohne Rat und ohne eigenes Beispiel.",
        "Entschuldige dich in dieser Woche bei jemandem, wo es angemessen ist, ohne ein „aber“.",
        "Danke in dieser Woche täglich einem Menschen konkret für etwas, das er getan hat.",
        "Setze in dieser Woche eine Grenze freundlich und klar, ohne den anderen abzuwerten.",
        "Lass in dieser Woche in einem Gespräch einmal die andere Seite das letzte Wort haben."
    )
}

package de.autoknigge.stufen

/** Eine Stufe der Skala. Die Zahlen sind ein Modell zur Selbstreflexion, keine Messwerte. */
class Level(
    val v: Int,
    val name: String,
    val group: String,
    val color: Int,
    val feel: String,
    val thoughts: String,
    val steps: List<String>,
    val practices: List<String>
)

class Practice(val id: String, val title: String, val minutes: Int, val intro: String, val steps: List<String>, val from: Int, val to: Int)

class Question(val text: String, val options: List<Pair<String, Int>>)

object Data {
    const val HINT = "Die Skala geht auf den Arzt David Hawkins zurück. Sie ist ein Denkmodell zur Selbstreflexion, " +
        "kein wissenschaftlich belegtes Messverfahren. Die Zahlen sind keine echten Frequenzen. " +
        "Die App ersetzt keine Beratung, Therapie oder ärztliche Hilfe."

    val levels = listOf(
        Level(20, "Scham", "Überleben", 0xFFB3261E.toInt(),
            "Du möchtest dich verstecken oder am liebsten unsichtbar sein. Du fühlst dich klein und wertlos.",
            "„Mit mir stimmt etwas nicht.“ „Alle sehen, wie unfähig ich bin.“",
            listOf("Sprich einen Satz freundlich zu dir, so wie zu einem guten Freund: „Ich darf Fehler machen und bin trotzdem wertvoll.“",
                "Erzähle einem vertrauten Menschen von dem, was dich beschämt. Geteilte Scham wird kleiner.",
                "Schreibe drei Dinge auf, die du heute getan hast, egal wie klein."),
            listOf("selbstmitgefuehl", "atmen", "kleiner_schritt")),
        Level(30, "Schuld", "Überleben", 0xFFC0392B.toInt(),
            "Du machst dir Vorwürfe und denkst oft daran, was du hättest anders tun sollen.",
            "„Das ist alles meine Schuld.“ „Ich hätte es besser wissen müssen.“",
            listOf("Trenne Verantwortung von Schuld: Was war wirklich dein Anteil, was nicht? Schreibe beides auf.",
                "Überlege, ob es etwas Wiedergutzumachendes gibt: eine Entschuldigung, eine Geste. Dann tu es, und lass es danach gut sein.",
                "Sprich zu dir: „Ich habe damals mit dem gehandelt, was ich wusste.“"),
            listOf("sorgen_teilen", "selbstmitgefuehl", "brief")),
        Level(50, "Apathie", "Überleben", 0xFFD0432A.toInt(),
            "Dir fehlt Antrieb. Alles wirkt grau und anstrengend, du fühlst dich leer oder erschöpft.",
            "„Es bringt ja doch nichts.“ „Ich habe zu nichts Lust.“",
            listOf("Mach nur eine Mini-Aufgabe von höchstens zwei Minuten: Fenster öffnen, ein Glas Wasser trinken, kurz vor die Tür gehen.",
                "Bewege dich fünf Minuten, ohne Ziel. Licht und Bewegung helfen oft mehr als Nachdenken.",
                "Sprich mit jemandem. Hält die Leere länger als zwei Wochen an, such bitte ärztliche Hilfe."),
            listOf("kleiner_schritt", "spaziergang", "atmen")),
        Level(75, "Kummer", "Überleben", 0xFFD9582B.toInt(),
            "Du bist traurig über einen Verlust. Dir ist schwer ums Herz und du trauerst um etwas, das war.",
            "„Es wird nie wieder so wie früher.“ „Ich vermisse es so sehr.“",
            listOf("Gib der Trauer Platz: Plane bewusst zehn Minuten zum Weinen, Erinnern oder Schreiben.",
                "Schreibe einen Brief an das, was du verloren hast. Du musst ihn nicht abschicken.",
                "Tu dir etwas Gutes, das nichts mit dem Verlust zu tun hat: Tee, Bad, Musik."),
            listOf("brief", "dankbarkeit", "spaziergang")),
        Level(100, "Angst", "Überleben", 0xFFE0702E.toInt(),
            "Du bist angespannt und siehst überall Gefahren. Dein Kopf spielt Katastrophen durch.",
            "„Was ist, wenn es schiefgeht?“ „Ich schaffe das nicht.“",
            listOf("Teile die Sorge in zwei Spalten: Was kann ich beeinflussen? Was nicht? Plane nur einen Schritt für die erste Spalte.",
                "Atme viermal ein und sechsmal aus, fünf Minuten lang. Das beruhigt den Körper.",
                "Frage dich: „Wie wahrscheinlich ist das wirklich, und was würde ich dann tun?“"),
            listOf("sorgen_teilen", "atmen", "erden")),
        Level(125, "Verlangen", "Überleben", 0xFFE78A2E.toInt(),
            "Du willst mehr: mehr Besitz, Anerkennung, Kontrolle. Zufrieden bist du nur kurz.",
            "„Wenn ich das habe, bin ich glücklich.“ „Ich brauche das jetzt.“",
            listOf("Warte bei einem Wunsch 24 Stunden, bevor du ihn erfüllst. Oft verfliegt er.",
                "Frage dich: „Was suche ich wirklich hinter diesem Wunsch?“ Sicherheit, Zugehörigkeit, Ruhe?",
                "Schreibe jeden Abend drei Dinge auf, die du schon hast."),
            listOf("dankbarkeit", "sorgen_teilen", "erden")),
        Level(150, "Wut", "Überleben", 0xFFEBA52F.toInt(),
            "Du bist gereizt und fühlst dich ungerecht behandelt. Der Körper steht unter Spannung.",
            "„Das ist unfair!“ „Der andere muss sich ändern.“",
            listOf("Schlafe eine Nacht darüber, bevor du antwortest.",
                "Schreibe alles Wütende ungefiltert auf und schicke es nicht ab. Danach schreibe, was du dir eigentlich wünschst.",
                "Bewege dich kräftig: schneller Spaziergang, Treppen, Dehnen. Die Spannung muss raus."),
            listOf("brief", "spaziergang", "atmen")),
        Level(175, "Stolz", "Überleben", 0xFFEFC030.toInt(),
            "Du fühlst dich überlegen oder verteidigst dein Bild von dir. Kritik trifft schnell.",
            "„Ich habe recht.“ „Ich muss mir nichts sagen lassen.“",
            listOf("Frage bei der nächsten Meinungsverschiedenheit nach, ohne zu widersprechen: „Was meinst du genau?“",
                "Gib einen Fehler offen zu. Du wirst überrascht sein, wie wenig du verlierst.",
                "Finde bei einem Menschen, mit dem du dich schwertust, eine Stärke und sage sie ihm."),
            listOf("perspektive", "dankbarkeit", "selbstmitgefuehl")),
        Level(200, "Mut", "Wandel", 0xFFB9CF3A.toInt(),
            "Du packst an. Du übernimmst Verantwortung und glaubst, dass du etwas bewirken kannst.",
            "„Ich kann etwas tun.“ „Ich versuche es.“",
            listOf("Wähle ein Ziel, vor dem du dich drückst, und mache heute den kleinsten ersten Schritt.",
                "Halte dich an eine Absprache mit dir selbst, auch wenn es unbequem ist. Das stärkt Selbstvertrauen.",
                "Bitte um Hilfe, wo du sie brauchst. Auch das ist Mut."),
            listOf("kleiner_schritt", "sorgen_teilen", "dankbarkeit")),
        Level(250, "Neutralität", "Wandel", 0xFF8FC73E.toInt(),
            "Du bist gelassen. Dinge müssen nicht so oder so sein, du kannst loslassen.",
            "„Es ist, wie es ist.“ „Ich komme damit klar.“",
            listOf("Übe, bei Kleinigkeiten nicht zu bewerten: Stau, Wetter, Wartezeit. Beobachte nur.",
                "Frage dich bei einer Entscheidung: „Was sagt mein Gefühl, wenn ich ohne Druck wähle?“",
                "Plane bewusst etwas, das dir Freude macht, nicht nur Pflichten."),
            listOf("stille", "spaziergang", "dankbarkeit")),
        Level(310, "Bereitwilligkeit", "Wandel", 0xFF5DBE4F.toInt(),
            "Du bist offen, hilfsbereit und optimistisch. Du gehst die Dinge an, statt sie zu erdulden.",
            "„Ich bin dabei.“ „Lass es uns versuchen.“",
            listOf("Sage diese Woche zu etwas Neuem Ja, das du sonst abgelehnt hättest.",
                "Hilf jemandem ohne Gegenleistung, in kleinem Rahmen.",
                "Führe ein Erfolgstagebuch: Was ist heute gut gelungen?"),
            listOf("dankbarkeit", "guete", "perspektive")),
        Level(350, "Akzeptanz", "Wandel", 0xFF3FB27A.toInt(),
            "Du nimmst Menschen und Situationen, wie sie sind, ohne dich zu verbiegen. Vergeben fällt dir leichter.",
            "„Es darf so sein.“ „Jeder macht es, so gut er kann.“",
            listOf("Schreibe auf, was du an einer belastenden Situation akzeptieren kannst und wo du handeln willst.",
                "Vergib in Gedanken jemandem etwas Kleines. Du musst es ihm nicht sagen.",
                "Nimm dir Zeit für dich: Wer bin ich, wenn ich nichts leisten muss?"),
            listOf("guete", "stille", "perspektive")),
        Level(400, "Vernunft", "Wandel", 0xFF2EA6A8.toInt(),
            "Du verstehst Zusammenhänge, denkst klar und lernst gern. Gefühle und Verstand arbeiten zusammen.",
            "„Ich möchte das verstehen.“ „Was kann ich daraus lernen?“",
            listOf("Lies oder lerne etwas, das dich wirklich interessiert, jeden Tag zehn Minuten.",
                "Prüfe eine feste Meinung von dir: Was spricht dafür, was dagegen?",
                "Gib dein Wissen weiter. Erklären vertieft das Verstehen."),
            listOf("perspektive", "stille", "guete")),
        Level(500, "Liebe", "Gestalten", 0xFF2D8FD0.toInt(),
            "Du begegnest anderen mit Wärme und ohne Bedingungen. Du fühlst dich verbunden.",
            "„Ich wünsche dir Gutes.“ „Wir gehören zusammen.“",
            listOf("Übe die Güte-Meditation: Wünsche zuerst dir, dann einem Nahestehenden, dann einem schwierigen Menschen Gutes.",
                "Höre einem Menschen zehn Minuten wirklich zu, ohne Rat und ohne eigenes Beispiel.",
                "Tue etwas Liebevolles, das niemand bemerkt."),
            listOf("guete", "stille", "dankbarkeit")),
        Level(540, "Freude", "Gestalten", 0xFF3E74D6.toInt(),
            "Du erlebst ruhige Freude, die nicht von außen abhängt. Dankbarkeit und Mitgefühl sind selbstverständlich.",
            "„Es ist gut, dass es das gibt.“",
            listOf("Halte jeden Tag einen Moment fest, der dich berührt hat, und genieße ihn bewusst.",
                "Verschenke Zeit oder Aufmerksamkeit an jemanden, der sie braucht.",
                "Bleibe in schweren Momenten bei der Haltung: „Auch das gehört dazu.“"),
            listOf("dankbarkeit", "guete", "stille")),
        Level(600, "Frieden", "Gestalten", 0xFF5A5BD0.toInt(),
            "Tiefe innere Ruhe, auch wenn außen vieles in Bewegung ist. Das Bedürfnis, etwas zu beweisen, ist leise.",
            "„Alles ist gut so.“",
            listOf("Plane täglich eine Stille-Zeit ohne Handy, am besten morgens.",
                "Beobachte Gedanken wie Wolken, die vorbeiziehen, ohne ihnen zu folgen.",
                "Wähle, was du nicht mehr tun musst, und lass es los."),
            listOf("stille", "guete", "atmen")),
        Level(700, "Erleuchtung", "Gestalten", 0xFF8E4FC4.toInt(),
            "Nach der Lehre das höchste Ziel: ein Zustand jenseits von Ich und Gegensatz. Für die meisten Menschen eine Richtung, kein Ort, an dem man ankommt.",
            "Hier gibt es kaum noch Gedanken über sich selbst.",
            listOf("Sieh die Stufe als Richtung. Der nächste Schritt ist immer der kleinste.",
                "Pflege eine regelmäßige Übung, zum Beispiel Stille oder Meditation, über Jahre statt Tage.",
                "Nimm auf dem Weg Menschen und Lehrer ernst, aber prüfe alles selbst."),
            listOf("stille", "guete", "dankbarkeit"))
    )


    /** Zusatzangaben je Stufe: Begleitgefühl, Lebensbild, Reflexionsfrage. */
    class Extra(val emotion: String, val view: String, val ask: String)
    private val extras = mapOf(
        20 to Extra("Demütigung", "Das Leben fühlt sich erbärmlich an.", "Wem darf ich mich heute anvertrauen?"),
        30 to Extra("Vorwurf", "Das Leben fühlt sich wie eine Strafe an.", "Was war wirklich mein Anteil, und was nicht?"),
        50 to Extra("Verzweiflung", "Das Leben fühlt sich hoffnungslos an.", "Was ist die kleinste Sache, die heute möglich ist?"),
        75 to Extra("Bedauern", "Das Leben fühlt sich traurig an.", "Was darf ich betrauern, damit es leichter wird?"),
        100 to Extra("Besorgnis", "Das Leben fühlt sich bedrohlich an.", "Was würde ich tun, wenn ich keine Angst hätte?"),
        125 to Extra("Begehren", "Das Leben fühlt sich enttäuschend an.", "Was suche ich wirklich hinter diesem Wunsch?"),
        150 to Extra("Groll", "Das Leben fühlt sich wie ein Kampf an.", "Welches Bedürfnis steckt hinter meinem Ärger?"),
        175 to Extra("Geringschätzung", "Das Leben fühlt sich fordernd an.", "Wo verteidige ich gerade mein Bild von mir?"),
        200 to Extra("Bejahung", "Das Leben fühlt sich machbar an.", "Wofür übernehme ich heute Verantwortung?"),
        250 to Extra("Vertrauen", "Das Leben fühlt sich in Ordnung an.", "Was darf ich heute loslassen?"),
        310 to Extra("Optimismus", "Das Leben fühlt sich hoffnungsvoll an.", "Wozu sage ich heute bewusst Ja?"),
        350 to Extra("Vergebung", "Das Leben fühlt sich harmonisch an.", "Wem oder was kann ich heute etwas verzeihen?"),
        400 to Extra("Verständnis", "Das Leben fühlt sich sinnvoll an.", "Was habe ich in letzter Zeit wirklich verstanden?"),
        500 to Extra("Ehrfurcht", "Das Leben fühlt sich wohlwollend an.", "Wem schenke ich heute meine volle Aufmerksamkeit?"),
        540 to Extra("Gelassene Freude", "Das Leben fühlt sich vollständig an.", "Was berührt mich heute?"),
        600 to Extra("Tiefe Ruhe", "Das Leben fühlt sich vollkommen an.", "Was brauche ich nicht mehr?"),
        700 to Extra("Unbeschreiblich", "Das Leben ist, wie es ist.", "Was bleibt, wenn ich nichts sein muss?")
    )
    fun extra(l: Level): Extra = extras.getValue(l.v)

    val glossary = listOf(
        "Skala" to "Eine Reihe von Stufen von 20 bis 700. Sie geht auf den Arzt David Hawkins zurück. Die Zahlen sind ein Ordnungssystem, keine Messwerte.",
        "Schwelle bei 200" to "Bis 200 kostet ein Zustand viel Kraft und bringt wenig Wirkung (Überleben). Ab 200 trägt dich deine Energie (Wandel und Gestalten). Das ist keine Wertung, sondern eine Beschreibung.",
        "Überleben" to "Unter 200, von Scham bis Stolz. Hier schützt du dich. Das ist menschlich und kein Versagen.",
        "Wandel" to "Von 200 bis unter 500, von Mut bis Vernunft. Du übernimmst Verantwortung, nimmst an und entwickelst dich.",
        "Gestalten" to "Ab 500, von Liebe bis Frieden. Innere Weite, Verbundenheit und Freude. Auch das ist eine Richtung, kein Dauerzustand.",
        "Begleitgefühl" to "Das Gefühl, das typischerweise zu einer Stufe gehört, zum Beispiel Besorgnis bei Angst.",
        "Lebensbild" to "Wie sich das Leben auf dieser Stufe anfühlt.",
        "Selbsteinschätzung" to "Die Einordnung beruht nur auf deinen Antworten und ist ein Momentbild. Sie ist keine Diagnose.",
        "Hz / Frequenz" to "Manche Bilder ordnen den Stufen Hertz-Werte zu. Das ist eine bildliche Darstellung, keine physikalische Messung. Die App verwendet keine Hertz-Angaben."
    )


    class Moment(val title: String, val body: String, val task: String, val evening: String)
    val moments = listOf(
        Moment("Heute nicht sofort reagieren", "Beobachte den Moment zwischen Reiz und Reaktion. Wenn dich heute etwas ärgert, halte einen Augenblick inne und nimm wahr, was in dir geschieht.", "Nimm dir bei einer emotionalen Reaktion drei bewusste Atemzüge Zeit.", "Was hat sich verändert, weil ich nicht sofort reagiert habe?"),
        Moment("Zuhören, ohne zu urteilen", "Zuhören ist ein Geschenk. Heute darfst du verstehen, bevor du antwortest.", "Höre heute einem Menschen fünf Minuten zu, ohne zu unterbrechen oder zu bewerten.", "Was habe ich gehört, das ich sonst überhört hätte?"),
        Moment("Der Körper weiß es früher", "Gefühle zeigen sich oft zuerst im Körper: in Brust, Bauch, Kiefer oder Schultern.", "Schaue dreimal am Tag kurz in deinen Körper: Wo ist es eng, wo weit?", "Wo hat mein Körper heute früh etwas gezeigt?"),
        Moment("Ein Gedanke ist keine Tatsache", "Ein Gedanke kommt und geht. Du musst ihm nicht glauben und nicht folgen.", "Sage bei einem belastenden Gedanken: „Ich bemerke, dass ich denke …“.", "Welcher Gedanke hat mich heute am meisten beschäftigt?"),
        Moment("Fehler sind Hinweise", "Ein Fehler sagt nichts über deinen Wert. Er zeigt, was du lernen kannst.", "Gib heute einen kleinen Fehler offen zu, ohne dich zu rechtfertigen.", "Was habe ich aus einem Fehler gelernt?"),
        Moment("Grenzen sind Fürsorge", "Ein klares Nein schützt dich und macht ein echtes Ja erst möglich.", "Setze heute eine kleine Grenze freundlich und klar.", "Wie hat es sich angefühlt, bei mir zu bleiben?"),
        Moment("Neugier statt Urteil", "Hinter einem Verhalten steckt meist ein Bedürfnis. Frag dich: Was braucht dieser Mensch?", "Wenn dich heute jemand nervt, frage dich: Was könnte er gerade brauchen?", "Was habe ich über einen anderen Menschen neu gesehen?"),
        Moment("Ich muss nicht alles wissen", "Du darfst unsicher sein. Nicht-Wissen ist der Anfang von Lernen.", "Sage heute einmal: „Das weiß ich nicht.“ oder „Da bin ich unsicher.“", "Wo hat mir das Nicht-Wissen geholfen?"),
        Moment("Etwas Gutes geschehen lassen", "Nicht jeder Moment muss verbessert werden. Manchmal genügt es, ihn zu bemerken.", "Nimm dir heute einen schönen Moment bewusst Zeit, ohne ihn zu teilen oder festzuhalten.", "Welcher Moment war heute still schön?"),
        Moment("Ein freundlicher Satz an dich", "Wie du mit dir sprichst, prägt, wie du dich fühlst.", "Ersetze heute einmal einen strengen inneren Satz durch einen freundlichen.", "Welcher freundliche Satz hat mir gut getan?"),
        Moment("Mein kleiner Beitrag", "Du musst die Welt nicht retten. Ein freundliches Wort kann reichen.", "Tu heute etwas Kleines, das für einen anderen Menschen den Tag leichter macht.", "Was ist durch mein Dasein heute ein wenig besser geworden?"),
        Moment("Wer bemerkt das?", "Immer wenn du bemerkst, dass du dich ärgerst, bist du in diesem Moment schon ein kleines Stück weiter als der Ärger.", "Sage heute dreimal innerlich: „Da ist Ärger“, „Da ist Sorge“ oder „Da ist Eile“, statt „Ich bin …“.", "Was habe ich heute an mir bemerkt, ohne es sofort zu ändern?"),
        Moment("Mehr als der Moment", "Ein schwieriger Moment ist nicht dein ganzes Leben. Du bist der Raum, in dem er auftaucht.", "Frage dich einmal am Tag: Wer nimmt gerade wahr, was ich erlebe?", "Was hat sich verändert, als ich das gefragt habe?"),
        Moment("Zu Gast im Körper", "Dein Körper ist dein vorübergehendes Zuhause und dein Instrument. Du darfst ihn pflegen und wertschätzen, ohne dich auf ihn zu reduzieren.", "Danke heute deinem Körper für eine Sache, die er für dich getan hat.", "Was habe ich heute von mir erlebt, das mehr ist als mein Körper?"),
        Moment("Nur ein Gedanke", "Ein Gedanke ist nicht automatisch wahr. Er erscheint, bleibt kurz und geht wieder, wenn du ihn nicht festhältst.", "Beginne heute einen belastenden Gedanken innerlich mit: „Ich habe den Gedanken, dass …“.", "Welchen Gedanken habe ich heute zu ernst genommen?"),
        Moment("Wer wäre ich ohne?", "Wer wärst du in diesem Moment, wenn du diesen Gedanken nicht für deine Identität hieltest?", "Stelle die Frage einmal, wenn du dich verteidigen oder beweisen willst.", "Was hat sich verändert, als ich die Frage stellte?"),
        Moment("Spannung bemerken", "Verspannung ist oft Gedanken-Stau. Ein bewusster Atemzug löst manches.", "Lass beim Ausatmen die Schultern fallen. Wiederhole das fünfmal.", "Wann hat mir heute eine Pause gutgetan?")
    )

    fun nearest(v: Int): Level = levels.minByOrNull { Math.abs(it.v - v) }!!
    fun byValue(v: Int): Level = levels.firstOrNull { it.v == v } ?: nearest(v)
    fun next(l: Level): Level? = levels.getOrNull(levels.indexOf(l) + 1)

    val practices = listOf(
        Practice("praesenz", "Präsenz-Pause", 2, "Der kürzeste Weg ins Jetzt.",
            listOf("Halte kurz inne, was auch immer du gerade tust.", "Atme dreimal langsam aus, länger als ein.", "Spüre deine Füße und deine Hände.", "Sage dir innerlich: „Jetzt.“"), 20, 700),
        Practice("innenkoerper", "Den Körper von innen spüren", 5, "Bringt Aufmerksamkeit aus dem Denken in das Lebendige im Körper.",
            listOf("Setze dich ruhig hin und schließe die Augen.", "Spüre deine Hände von innen: Wärme, Kribbeln, Druck.", "Weite das Spüren auf Arme, Füße, Beine und den ganzen Körper aus.", "Bleibe ein paar Atemzüge im ganzen Körpergefühl.", "Öffne die Augen und nimm dieses Gefühl mit."), 20, 700),
        Practice("beobachter", "Gedanken beobachten", 5, "Du bist nicht dein Denken, du kannst es beobachten.",
            listOf("Setze dich und achte auf deine Gedanken, als wären sie Wolken.", "Wenn ein Gedanke kommt, sage innerlich „Denken“.", "Frage dich: Wer bemerkt gerade diesen Gedanken?", "Kehre zum Atem zurück, sobald du dich verfängst."), 100, 700),
        Practice("jetzt_ja", "Dem Moment innerlich Ja sagen", 3, "Weniger Widerstand heißt oft mehr Weite.",
            listOf("Bemerke, wogegen du dich gerade innerlich wehrst.", "Versuche nicht, es zu ändern, nur es zu sehen.", "Sage innerlich: „Gerade ist es so.“", "Spüre, ob sich etwas im Körper löst. Dann handle, wenn nötig, aus dieser Ruhe."), 50, 500),
        Practice("warten", "Wartezeit als Übung", 3, "Wartezeiten sind kleine Geschenke für Präsenz.",
            listOf("Wenn du das nächste Mal warten musst, lege das Handy weg.", "Spüre deinen Atem und deinen Körper.", "Schaue dich um, ohne zu bewerten."), 100, 700),
        Practice("atmen", "4-6-Atmung", 5, "Verlängertes Ausatmen beruhigt Körper und Gedanken.",
            listOf("Setze dich bequem hin.", "Atme vier Sekunden durch die Nase ein.", "Atme sechs Sekunden langsam durch den Mund aus.", "Wiederhole das fünf Minuten lang.", "Spüre am Ende kurz nach: Was hat sich verändert?"), 20, 250),
        Practice("erden", "5-4-3-2-1 Erdung", 3, "Holt dich aus dem Gedankenkarussell in den Augenblick.",
            listOf("Nenne fünf Dinge, die du siehst.", "Vier Dinge, die du fühlst (Kleidung, Stuhl, Boden).", "Drei Dinge, die du hörst.", "Zwei Dinge, die du riechst.", "Eine Sache, die du schmeckst."), 75, 175),
        Practice("sorgen_teilen", "Sorgen sortieren", 10, "Trenne, was du ändern kannst, von dem, was du loslassen musst.",
            listOf("Schreibe deine Sorge in einem Satz auf.", "Teile ein Blatt in zwei Spalten: „Kann ich beeinflussen“ und „Kann ich nicht beeinflussen“.", "Ordne alle Gedanken zu.", "Wähle aus der linken Spalte genau einen Schritt für heute.", "Streiche die rechte Spalte bewusst durch."), 30, 250),
        Practice("dankbarkeit", "Drei Dinge, für die ich dankbar bin", 5, "Richtet die Aufmerksamkeit auf das, was da ist.",
            listOf("Nimm dir jeden Abend fünf Minuten.", "Schreibe drei Dinge auf, die heute gut waren, auch Kleinigkeiten.", "Notiere dazu, warum sie gut waren.", "Lies am Wochenende alle Einträge noch einmal."), 75, 600),
        Practice("spaziergang", "Bewusster Spaziergang", 15, "Bewegung und Licht heben die Stimmung.",
            listOf("Gehe 15 Minuten ohne Ziel und ohne Kopfhörer.", "Achte auf drei Farben, drei Geräusche und deinen Atem.", "Bei Gedanken: bemerken und wieder zu den Schritten zurückkehren."), 30, 350),
        Practice("brief", "Der Brief, der nicht abgeschickt wird", 15, "Hilft bei Wut, Kummer und Schuld.",
            listOf("Schreibe alles auf, ungefiltert, an die Person oder Situation.", "Lege den Brief eine Nacht zur Seite.", "Lies ihn am nächsten Tag und markiere, was dir wirklich wichtig ist.", "Zerreiße ihn oder bewahre ihn auf, aber schicke ihn nicht ab."), 50, 175),
        Practice("selbstmitgefuehl", "Mitfühlender Satz", 3, "Sprich mit dir, wie du mit einem Freund sprechen würdest.",
            listOf("Lege eine Hand auf die Brust.", "Sage innerlich: „Das ist gerade schwer. Anderen geht es auch so. Ich darf freundlich mit mir sein.“", "Atme dreimal ruhig durch."), 20, 200),
        Practice("kleiner_schritt", "Zwei-Minuten-Schritt", 2, "Bei Antriebslosigkeit zählt der Anfang, nicht das Ergebnis.",
            listOf("Wähle eine Aufgabe, die du in zwei Minuten schaffst.", "Stelle einen Timer auf zwei Minuten.", "Tu nur das, dann darfst du aufhören.", "Du kannst weitermachen, musst aber nicht."), 20, 250),
        Practice("perspektive", "Perspektivwechsel", 10, "Weitet den Blick bei Stolz, Streit und festgefahrenen Meinungen.",
            listOf("Beschreibe die Situation in drei Sätzen.", "Schreibe sie so auf, wie die andere Person sie vermutlich erlebt.", "Frage dich: Was hat sie gebraucht? Was brauche ich?", "Notiere, was du künftig anders machen möchtest."), 125, 500),
        Practice("guete", "Güte-Meditation", 10, "Wünsche dir und anderen Gutes. Wirkt oft weich und verbindend.",
            listOf("Setze dich ruhig hin und atme ein paar Mal tief.", "Sage innerlich: „Möge ich gesund und glücklich sein.“", "Denke an einen nahestehenden Menschen: „Mögest du gesund und glücklich sein.“", "Denke an einen Menschen, mit dem du dich schwertust, und sage dasselbe, soweit es dir gelingt.", "Schließe mit allen Menschen."), 250, 700),
        Practice("stille", "Fünf Minuten Stille", 5, "Einfach da sein, ohne Ziel.",
            listOf("Handy weg, Timer auf fünf Minuten.", "Sitze aufrecht und schließe die Augen.", "Beobachte den Atem, ohne ihn zu lenken.", "Wenn Gedanken kommen: bemerken, benennen („Denken“) und zurück zum Atem."), 200, 700)
    )

    fun practice(id: String): Practice = practices.first { it.id == id }

    val tips = listOf(
        "Atme heute dreimal bewusst tief aus. Das ist die kürzeste Übung, die es gibt.",
        "Sprich heute einmal freundlich zu dir, so wie zu einem guten Freund.",
        "Schreibe heute Abend drei gute Dinge auf, auch wenn sie klein sind.",
        "Gehe heute zehn Minuten ohne Handy nach draußen.",
        "Frage bei der nächsten Meinungsverschiedenheit nach, bevor du antwortest.",
        "Warte heute bei einem Impuls, den du später bereuen könntest, 24 Stunden.",
        "Sage einem Menschen ehrlich, was du an ihm schätzt.",
        "Tu heute etwas, das du vor dir herschiebst, in nur zwei Minuten.",
        "Trenne bei einer Sorge: Was kann ich beeinflussen, was nicht?",
        "Gib einen kleinen Fehler offen zu. Meist verlierst du weniger, als du denkst.",
        "Höre heute jemandem fünf Minuten zu, ohne zu unterbrechen.",
        "Schlafe vor einer wütenden Antwort eine Nacht darüber.",
        "Wünsche heute einem Menschen im Stillen etwas Gutes.",
        "Nimm dir fünf Minuten Stille ohne Bildschirm."
    )

    val questions = listOf(
        Question("Wie ging es dir heute überwiegend?", listOf(
            "Ich möchte mich verkriechen" to 30, "Ich bin traurig oder leer" to 75, "Ich bin angespannt oder gereizt" to 150,
            "Es ging, ich habe es gepackt" to 200, "Ich war ruhig und offen" to 310, "Ich fühle mich verbunden und dankbar" to 500)),
        Question("Wie gehst du gerade mit Problemen um?", listOf(
            "Ich gebe auf, es bringt nichts" to 50, "Ich mache mir viele Sorgen" to 100, "Ich ärgere mich über andere oder die Umstände" to 150,
            "Ich packe an, auch wenn es schwerfällt" to 200, "Ich suche gelassen nach einer Lösung" to 250, "Ich sehe auch das Gute darin" to 400)),
        Question("Wie blickst du auf andere Menschen?", listOf(
            "Ich fühle mich weniger wert als sie" to 20, "Ich fürchte ihr Urteil" to 100, "Ich vergleiche mich und möchte mehr haben" to 125,
            "Ich fühle mich oft im Recht" to 175, "Ich nehme sie, wie sie sind" to 350, "Ich wünsche ihnen Gutes" to 500)),
        Question("Wie fühlt sich deine Energie an?", listOf(
            "Erschöpft und schwer" to 50, "Unruhig und getrieben" to 125, "Angespannt, auf dem Sprung" to 150,
            "Ausreichend, ich komme voran" to 200, "Ausgeglichen" to 250, "Leicht und lebendig" to 540)),
        Question("Was beschäftigt deine Gedanken am meisten?", listOf(
            "Was ich falsch gemacht habe" to 30, "Was alles schiefgehen könnte" to 100, "Was ich haben oder erreichen will" to 125,
            "Wie ich es besser machen kann" to 200, "Wie ich anderen helfen kann" to 310, "Wie ich etwas verstehen und lernen kann" to 400)),
        Question("Wie reagierst du auf Kritik?", listOf(
            "Ich schäme mich und ziehe mich zurück" to 20, "Ich mache mir Vorwürfe" to 30, "Ich werde wütend" to 150,
            "Ich verteidige mich" to 175, "Ich höre zu und prüfe, was stimmt" to 310, "Ich bin dankbar für den Hinweis" to 400)),
        Question("Wie blickst du auf die Zukunft?", listOf(
            "Hoffnungslos" to 50, "Ängstlich" to 100, "Ich will vieles unbedingt erreichen" to 125,
            "Ich traue mir etwas zu" to 200, "Offen und neugierig" to 310, "Vertrauensvoll und ruhig" to 540)),
        Question("Wie gehst du mit dir selbst um?", listOf(
            "Ich lehne mich ab" to 20, "Ich mache mir Vorwürfe" to 30, "Ich bin streng und ungeduldig mit mir" to 150,
            "Ich bemühe mich, fair zu sein" to 200, "Ich akzeptiere mich weitgehend" to 350, "Ich bin freundlich zu mir" to 500))
    )
}

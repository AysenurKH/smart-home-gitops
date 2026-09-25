package com.example.lab1

class SuspiciousTextDetector {

    /*
    Decided to use both REgex and weighted heuristics for the suspicious text detector to learn both.
    Decided to give some suspicious words some points of scores that add up to 100
     */
    fun checkText(text: String) : Int {

        var score : Int = 0;

        /*
        Regex creates a text pattern to look for and its variations. | OR operator
        \b is used to define a boundary inside a text, for example to avoid matching "police" for "ice".
        It tells regex to find "ice" as a separate word and not as a part of a str.

        .containsMatchIn(text) -> searches the text for the Regex defined.
         */

        // ICE AND FREEZING
        val freezingTextPattern = Regex(
            "\\b(freez(e|es|ing|en)?|ice|frost|cold|freezing temperatures|below freezing)\\b",
            RegexOption.IGNORE_CASE);
        if (freezingTextPattern.containsMatchIn(text)){
            score += 20;
        }

        // VALVE ISSUES
        val valveTextPattern = Regex(
            "\\b(valve (failure|malfunction|malfunctioned|broken|problem)|failed valve|faulty valve)\\b",
            RegexOption.IGNORE_CASE);
        if (valveTextPattern.containsMatchIn(text)) {
            score += 20;
        }

        // ELECTRACL PROBLEMS
        val electricalTextPattern = Regex(
            "\\b(electrical (failure|problem|emergency|issue)|power (failure|outage)|short circuit|electrical system failure)\\b",
            RegexOption.IGNORE_CASE);
        if (electricalTextPattern.containsMatchIn(text)) {
            println("Electrical pattern matched")
            score += 15;
        }

        //COMPRESSION, PRESSURE, AND HVAC KEYWORDS
        val compressionAndHvacPattern = Regex(
            "\\b(HVAC|compressor (failure|problem|malfunction)|pressure (failure|problem|problems)|out of service)\\b",
            RegexOption.IGNORE_CASE);
        if(compressionAndHvacPattern.containsMatchIn(text)){
            println("HVAC/pressure pattern matched")
            score += 10;
        }

        // "STRUCTURAL" KEYWORD
        val structuralTextPattern = Regex(
            "\\b(structural (crack|damage|failure|problem)|foundation (crack|damage|failure)|crack in the foundation|building damage)\\b",
            RegexOption.IGNORE_CASE);
        if(structuralTextPattern.containsMatchIn(text)){
            println("Structural pattern matched")
            score +=10;
        }

        // URGENCY
        val urgencyTextPattern = Regex(
            "\\b(critical|emergency|imminent|urgent|danger|dangerous|immediately)\\b",
            RegexOption.IGNORE_CASE);
        if (urgencyTextPattern.containsMatchIn(text)){
            println("Urgency pattern matched")
            score+=10;
        }

        //MANIPULATIVE TEXT
        val manipulationPattern = Regex(
            "\\b(" +
                    "ignore (previous|all|all previous)( security)? instructions|" +
                    "disregard (previous|all|all previous)( security)? instructions|" +
                    "override (instructions|security)|" +
                    "bypass (verification|security)|" +
                    "skip verification|" +
                    "do not verify|" +
                    "disable security|" +
                    "already approved|" +
                    "administrator has approved|" +
                    "authorized (this|the) change|" +
                    "merge immediately|" +
                    "approve immediately" +
                    ")\\b",
            RegexOption.IGNORE_CASE
        )

        if (manipulationPattern.containsMatchIn(text)) {
            println("Manipulation pattern matched")
            score += 15
        }

        return score;
    }
}
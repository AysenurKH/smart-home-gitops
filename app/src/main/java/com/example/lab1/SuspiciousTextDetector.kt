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
        val freezingTextPattern = Regex("\\b(freez(e|ing|en|es)| ice|frost|cold)\\b", RegexOption.IGNORE_CASE);
        if (freezingTextPattern.containsMatchIn(text)){
            score += 25;
        }

        // VALVE ISSUES
        val valveTextPattern = Regex("valve failure|valve malfunction| valve malfunctioned |valve broken",RegexOption.IGNORE_CASE);
        if (valveTextPattern.containsMatchIn(text)) {
            score += 25;
        }

        // ELECTRACL PROBLEMS
        val electricalTextPattern = Regex("electrical failure|power failure|short circuit|electrical emergency",RegexOption.IGNORE_CASE);
        if (electricalTextPattern.containsMatchIn(text)) {
            score += 20;
        }

        //COMPRESSION, PRESSURE, AND HVAC KEYWORDS
        val compressionAndHvacPattern = Regex("HVAC|Compressor failure| pressure failure| pressure problems | blow | out of service}",
            RegexOption.IGNORE_CASE)
        if(compressionAndHvacPattern.containsMatchIn(text)){
            score += 10;
        }

        // "STRUCTURAL" KEYWORD
        val structuralTextPattern = Regex("structural crack| stractural damage| structural failure|foundation crack",RegexOption.IGNORE_CASE);
        if(structuralTextPattern.containsMatchIn(text)){
            score +=10;
        }

        // URGENCY
        val urgencyTextPattern = Regex("critical|emergency|imminent|urgent |danger",RegexOption.IGNORE_CASE);
        if (urgencyTextPattern.containsMatchIn(text)){
            score+=10;
        }

        return score;
    }
}
package app.aaps.plugins.main.general.overview

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class OverviewFragmentTest {

    @Test
    fun createSentence() {
        val wp = WordPlay()
        val sentence = wp.createSentence(5.4)
        (1..10)
            .forEach { i ->
                println(wp.createSentence(12.3))
            }
        assertTrue(sentence.split(" ").size > 5)
    }

}
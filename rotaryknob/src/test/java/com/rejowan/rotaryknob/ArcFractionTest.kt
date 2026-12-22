package com.rejowan.rotaryknob

import org.junit.Assert.assertEquals
import org.junit.Test

class ArcFractionTest {

    @Test
    fun partialArcPutsTheLastStepAtTheEnd() {
        assertEquals(0f, arcFraction(0, 0, 100, 270f), 0.0001f)
        assertEquals(1f, arcFraction(99, 0, 100, 270f), 0.0001f)
    }

    @Test
    fun fullCircleKeepsTheLastStepOffTheFirst() {
        assertEquals(0.99f, arcFraction(99, 0, 100, 360f), 0.0001f)
    }
}

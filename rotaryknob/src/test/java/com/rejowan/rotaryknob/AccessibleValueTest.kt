package com.rejowan.rotaryknob

import org.junit.Assert.assertEquals
import org.junit.Test

class AccessibleValueTest {

    @Test
    fun aStepStopsAtEitherEndOfTheRange() {
        assertEquals(6, steppedValue(5, 1, 0, 10))
        assertEquals(10, steppedValue(10, 1, 0, 10))
        assertEquals(0, steppedValue(0, -1, 0, 10))
        assertEquals(10, steppedValue(5, Int.MAX_VALUE, 0, 10))
    }

    @Test
    fun theSuffixIsSpokenOnlyWhenItIsShown() {
        assertEquals("21 °C", spokenValue(21, " °C", true))
        assertEquals("21", spokenValue(21, "°C", false))
        assertEquals("21", spokenValue(21, "", true))
    }
}

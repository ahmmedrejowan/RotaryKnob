package com.rejowan.rotaryknob

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class ValueAtAngleTest {

    private fun at(angle: Float, sweep: Float) = valueAtAngle(angle, sweep, 0, 100)

    @Test
    fun theDefaultArcRunsFromOneEndToTheOtherAndHasAGap() {
        assertEquals(1, at(0f, 270f))
        assertEquals(51, at(135f, 270f))
        assertEquals(100, at(269.9f, 270f))
        assertNull(at(270f, 270f))
        assertNull(at(315f, 270f))
    }

    @Test
    fun aFullCircleHasNoGapAndItsEndsAreDifferentValues() {
        assertEquals(1, at(0f, 360f))
        assertEquals(51, at(180f, 360f))
        assertEquals(76, at(270f, 360f))
        assertEquals(100, at(359.9f, 360f))
    }
}

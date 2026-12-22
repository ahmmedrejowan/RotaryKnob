package com.rejowan.rotaryknob

import org.junit.Assert.assertEquals
import org.junit.Test

class SeamDragTest {

    private val drag = SeamDrag()

    private fun move(value: Int) = drag.move(value, 0, 100)

    @Test
    fun anOrdinaryDragFollowsTheFinger() {
        drag.start(20)

        assertEquals(35, move(35))
        assertEquals(10, move(10))
    }

    @Test
    fun draggingPastTheTopEndStaysAtTheMaximum() {
        drag.start(95)

        assertEquals(100, move(100))
        assertEquals(100, move(4))
        assertEquals(100, move(30))
        assertEquals(100, move(55))
    }

    @Test
    fun draggingBackPastTheStartStaysAtTheMinimum() {
        drag.start(5)

        assertEquals(0, move(97))
        assertEquals(0, move(70))
    }

    @Test
    fun theValueLeavesTheEndWhenTheFingerComesBack() {
        drag.start(95)
        move(4)

        assertEquals(96, move(96))
    }

    @Test
    fun aDragWithNoStartingTouchBeginsWhereItIs() {
        assertEquals(60, move(60))
    }

    @Test
    fun aNewTouchForgetsTheLastDrag() {
        drag.start(95)
        move(4)
        drag.end()

        assertEquals(10, move(10))
    }
}

package com.rejowan.rotaryknob

/**
 * Follows a drag round a full circle, where the two ends of the range touch. Crossing the
 * point where they meet holds the value at that end until the finger comes back, rather
 * than jumping to the other one.
 */
internal class SeamDrag {

    private var last: Int? = null
    private var position = 0

    /** A touch landed on [value]. */
    fun start(value: Int) {
        last = value
        position = value
    }

    /** The finger is now over [value]; returns what the knob should show. */
    fun move(value: Int, min: Int, max: Int): Int {
        val previous = last ?: return value.also { start(it) }
        val turn = max - min
        var step = value - previous
        if (step > turn / 2) step -= turn
        if (step < -turn / 2) step += turn
        last = value
        position += step
        return position.coerceIn(min, max)
    }

    fun end() {
        last = null
    }
}

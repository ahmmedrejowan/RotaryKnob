package com.rejowan.rotaryknob

/** The value [steps] away from [current], kept inside the range. */
internal fun steppedValue(current: Int, steps: Int, min: Int, max: Int): Int =
    (current.toLong() + steps).coerceIn(min.toLong(), maxOf(min, max).toLong()).toInt()

/** What a screen reader says for the knob, leaving out whatever is not shown. */
internal fun spokenValue(value: Int, suffix: String, showSuffix: Boolean): String =
    if (showSuffix && suffix.isNotBlank()) "$value ${suffix.trim()}" else value.toString()

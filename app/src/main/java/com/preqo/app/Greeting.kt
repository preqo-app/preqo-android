package com.preqo.app

const val MAX_NAME_LENGTH = 30

/** Greeting for the hour of the day (0-23) on the phone. */
fun greetingFor(hour: Int): String = when (hour) {
    in 5..11 -> "Good morning"
    in 12..16 -> "Good afternoon"
    in 17..20 -> "Good evening"
    else -> "Hello"
}

/** Removes extra spaces and limits the length. An empty result means "not valid". */
fun cleanName(raw: String): String =
    raw.trim().replace(Regex("\\s+"), " ").take(MAX_NAME_LENGTH).trim()

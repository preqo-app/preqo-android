package com.preqo.app

import org.junit.Assert.assertEquals
import org.junit.Test

class GreetingTest {
    @Test
    fun greetingFollowsTheHour() {
        assertEquals("Hello", greetingFor(4))
        assertEquals("Good morning", greetingFor(5))
        assertEquals("Good morning", greetingFor(11))
        assertEquals("Good afternoon", greetingFor(12))
        assertEquals("Good afternoon", greetingFor(16))
        assertEquals("Good evening", greetingFor(17))
        assertEquals("Good evening", greetingFor(20))
        assertEquals("Hello", greetingFor(21))
    }

    @Test
    fun namesAreCleaned() {
        assertEquals("Mahi Ansari", cleanName("  Mahi    Ansari "))
        assertEquals("", cleanName("   "))
        assertEquals(30, cleanName("a".repeat(50)).length)
    }
}

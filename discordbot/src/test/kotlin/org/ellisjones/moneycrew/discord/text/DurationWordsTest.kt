package org.ellisjones.moneycrew.discord.text

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import java.time.Duration

class DurationWordsTest {

    @Test
    fun `zero is zero seconds`() = assertEquals("0 seconds", Duration.ZERO.toWords())

    @Test
    fun `single unit is singular`() = assertEquals("1 second", Duration.ofSeconds(1).toWords())

    @Test
    fun `joins units with commas and a final and`() {
        val duration = Duration.ofDays(2).plusHours(1).plusSeconds(30)
        assertEquals("2 days, 1 hour and 30 seconds", duration.toWords())
    }

    @Test
    fun `ignores sub-second precision`() = assertEquals("0 seconds", Duration.ofMillis(999).toWords())
}

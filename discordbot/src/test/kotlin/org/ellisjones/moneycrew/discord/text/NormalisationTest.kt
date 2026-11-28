package org.ellisjones.moneycrew.discord.text

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource

class NormalisationTest {

    @ParameterizedTest
    @CsvSource(
        "Rocket League, rocketleague",
        "jmc_rocketleague, rocketleague",
        "CS:GO, csgo",
        "Überwatch 2, überwatch2",
        "JMC_Valorant, jmcvalorant",
        "'', ''",
    )
    fun `normalises role and emoji names to the same key`(input: String, expected: String) {
        assertEquals(expected, normalise(input))
    }

    @Test
    fun `treats null as empty`() {
        assertEquals("", normalise(null))
    }
}

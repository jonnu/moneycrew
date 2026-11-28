package org.ellisjones.moneycrew.discord

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class BotConfigTest {

    @Test
    fun `defaults to the money crew channels`() {
        val config = BotConfig.from(mapOf("TOKEN" to "t"))
        assertEquals(BotConfig("t", 878719940310499328L, 474694403156344833L), config)
    }

    @Test
    fun `channel ids can be overridden for a test server`() {
        val config = BotConfig.from(mapOf("TOKEN" to "t", "ROLE_CHANNEL_ID" to "1", "WELCOME_CHANNEL_ID" to "2"))
        assertEquals(1L, config.roleChannelId)
        assertEquals(2L, config.welcomeChannelId)
    }

    @Test
    fun `token falls back to a key=value argument`() {
        assertEquals("abc", BotConfig.from(emptyMap(), arrayOf("token=abc")).token)
    }

    @Test
    fun `missing token and bad channel ids fail fast`() {
        assertThrows<IllegalStateException> { BotConfig.from(emptyMap()) }
        assertThrows<IllegalStateException> { BotConfig.from(mapOf("TOKEN" to "t", "ROLE_CHANNEL_ID" to "roles")) }
    }
}

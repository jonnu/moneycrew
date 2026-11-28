package org.ellisjones.moneycrew.discord

data class BotConfig(
    val token: String,
    val roleChannelId: Long,
    val welcomeChannelId: Long,
) {
    companion object {
        private const val DEFAULT_ROLE_CHANNEL_ID = 878719940310499328L
        private const val DEFAULT_WELCOME_CHANNEL_ID = 474694403156344833L

        fun from(env: Map<String, String>, args: Array<String> = emptyArray()) = BotConfig(
            token = env["TOKEN"]
                ?: args.firstOrNull { '=' in it }?.substringAfter('=')
                ?: error("Discord token missing: set the TOKEN environment variable"),
            roleChannelId = env.channelId("ROLE_CHANNEL_ID") ?: DEFAULT_ROLE_CHANNEL_ID,
            welcomeChannelId = env.channelId("WELCOME_CHANNEL_ID") ?: DEFAULT_WELCOME_CHANNEL_ID,
        )

        private fun Map<String, String>.channelId(name: String): Long? =
            get(name)?.let { it.toLongOrNull() ?: error("$name must be a numeric channel ID, got '$it'") }
    }
}

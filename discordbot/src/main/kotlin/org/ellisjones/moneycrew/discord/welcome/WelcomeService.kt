package org.ellisjones.moneycrew.discord.welcome

import io.github.oshai.kotlinlogging.KotlinLogging
import jakarta.inject.Inject
import jakarta.inject.Singleton
import net.dv8tion.jda.api.JDA
import net.dv8tion.jda.api.entities.Guild
import org.ellisjones.moneycrew.discord.BotConfig
import org.ellisjones.moneycrew.discord.channel.ensureSoleMessage

private val log = KotlinLogging.logger {}

@Singleton
class WelcomeService @Inject constructor(
    private val config: BotConfig,
) {

    fun publish(jda: JDA) {
        val channel = jda.getTextChannelById(config.welcomeChannelId)
            ?: return log.warn { "Welcome channel ${config.welcomeChannelId} not found" }

        channel.ensureSoleMessage(welcomeMessage(inviteUrl(channel.guild)))
    }

    private fun inviteUrl(guild: Guild): String? = runCatching {
        val invites = guild.retrieveInvites().complete()
        invites.filter { it.maxAge == 0 }.ifEmpty { invites }.minByOrNull { it.timeCreated }?.url
    }.onFailure { log.warn(it) { "Unable to fetch an invite link (needs Manage Server)" } }.getOrNull()

    private companion object {
        fun welcomeMessage(inviteUrl: String?): String = buildString {
            append("Welcome to JONTE's MONEY CREW.\n\n")
            append("**Rules**\n\n")
            append(":money_with_wings: Feel free to invite others.\n")
            append(":money_with_wings: Don't be a fucking dickhead.")
            if (inviteUrl != null) {
                append("\n\nInvite link:\n$inviteUrl")
            }
        }
    }
}

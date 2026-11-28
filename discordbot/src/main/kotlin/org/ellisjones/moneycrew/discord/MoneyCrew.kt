package org.ellisjones.moneycrew.discord

import io.github.oshai.kotlinlogging.KotlinLogging
import jakarta.inject.Inject
import jakarta.inject.Singleton
import net.dv8tion.jda.api.JDABuilder
import net.dv8tion.jda.api.Permission
import net.dv8tion.jda.api.entities.Activity
import net.dv8tion.jda.api.requests.GatewayIntent
import net.dv8tion.jda.api.utils.cache.CacheFlag
import org.ellisjones.moneycrew.discord.command.CommandListener
import org.ellisjones.moneycrew.discord.role.RoleReactionService
import org.ellisjones.moneycrew.discord.welcome.WelcomeService

private val log = KotlinLogging.logger {}

@Singleton
class MoneyCrew @Inject constructor(
    private val config: BotConfig,
    private val commandListener: CommandListener,
    private val roleReactionService: RoleReactionService,
    private val welcomeService: WelcomeService,
) {

    fun start() {
        val jda = JDABuilder.createDefault(config.token, INTENTS)
            .enableCache(CacheFlag.EMOJI)
            .disableCache(CacheFlag.VOICE_STATE, CacheFlag.SCHEDULED_EVENTS)
            .setActivity(Activity.watching(REPOSITORY_URL))
            .addEventListeners(commandListener, roleReactionService)
            .build()
            .awaitReady()

        log.info { "You can invite the bot by using the following url: ${jda.getInviteUrl(INVITE_PERMISSIONS)}" }

        publish("role message") { roleReactionService.publish(jda) }
        publish("welcome message") { welcomeService.publish(jda) }
    }

    private fun publish(name: String, block: () -> Unit) {
        runCatching(block).onFailure { log.error(it) { "Failed to publish $name" } }
    }

    private companion object {
        const val REPOSITORY_URL = "https://github.com/jonnu/moneycrew"

        val INTENTS = listOf(
            GatewayIntent.GUILD_MESSAGES,
            GatewayIntent.DIRECT_MESSAGES,
            GatewayIntent.MESSAGE_CONTENT,
            GatewayIntent.GUILD_MESSAGE_REACTIONS,
            GatewayIntent.GUILD_EXPRESSIONS,
        )

        val INVITE_PERMISSIONS = listOf(
            Permission.MANAGE_ROLES,
            Permission.MANAGE_SERVER,
            Permission.MESSAGE_SEND,
            Permission.MESSAGE_MANAGE,
            Permission.MESSAGE_HISTORY,
            Permission.MESSAGE_ADD_REACTION,
        )
    }
}

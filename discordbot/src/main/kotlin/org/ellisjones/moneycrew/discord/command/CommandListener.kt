package org.ellisjones.moneycrew.discord.command

import io.github.oshai.kotlinlogging.KotlinLogging
import jakarta.inject.Inject
import jakarta.inject.Singleton
import net.dv8tion.jda.api.events.message.MessageReceivedEvent
import net.dv8tion.jda.api.hooks.ListenerAdapter

private val log = KotlinLogging.logger {}

@Singleton
class CommandListener @Inject constructor(
    private val commands: Set<@JvmSuppressWildcards Command>,
) : ListenerAdapter() {

    override fun onMessageReceived(event: MessageReceivedEvent) {
        if (event.author.idLong == event.jda.selfUser.idLong) {
            return
        }

        val message = event.message.contentRaw.lowercase()
        if (!message.startsWith(COMMAND_TRIGGER)) {
            return
        }

        log.info { "received command: $message" }
        commands.filter { it.canHandle(message) }.forEach { it.handle(event) }
    }

    private companion object {
        const val COMMAND_TRIGGER = "!"
    }
}

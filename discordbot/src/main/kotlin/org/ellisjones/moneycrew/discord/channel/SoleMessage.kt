package org.ellisjones.moneycrew.discord.channel

import io.github.oshai.kotlinlogging.KotlinLogging
import net.dv8tion.jda.api.entities.Message
import net.dv8tion.jda.api.entities.channel.concrete.TextChannel
import java.util.concurrent.CompletableFuture

private val log = KotlinLogging.logger {}

private const val HISTORY_LIMIT = 25

fun TextChannel.ensureSoleMessage(content: String): Message {
    val recent = history.retrievePast(HISTORY_LIMIT).complete()
    val existing = recent.firstOrNull { it.author.idLong == jda.selfUser.idLong && it.contentRaw.trim() == content.trim() }

    purge(recent.filter { it != existing })

    return if (existing != null) {
        log.info { "#$name already has the current message, leaving it in place" }
        existing
    } else {
        log.info { "#$name has no current message, posting it" }
        sendMessage(content).complete()
    }
}

private fun TextChannel.purge(messages: List<Message>) {
    CompletableFuture.allOf(*purgeMessages(messages).toTypedArray())
        .exceptionally { log.warn(it) { "Failed to delete old messages in #$name" }; null }
        .join()
}

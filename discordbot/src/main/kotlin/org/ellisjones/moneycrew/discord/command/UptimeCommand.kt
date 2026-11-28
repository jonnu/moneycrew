package org.ellisjones.moneycrew.discord.command

import jakarta.inject.Inject
import jakarta.inject.Singleton
import net.dv8tion.jda.api.events.message.MessageReceivedEvent
import org.ellisjones.moneycrew.discord.text.toWords
import java.time.Duration
import java.time.Instant
import java.time.temporal.ChronoUnit

@Singleton
class UptimeCommand @Inject constructor() : Command {

    override val trigger = "!uptime"

    private val started = Instant.now()

    override fun handle(event: MessageReceivedEvent) {
        val uptime = Duration.between(started, event.message.timeCreated.toInstant()).truncatedTo(ChronoUnit.SECONDS)
        event.channel.sendMessage(uptime.toWords()).queue()
    }
}

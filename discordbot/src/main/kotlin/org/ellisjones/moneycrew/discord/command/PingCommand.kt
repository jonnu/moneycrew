package org.ellisjones.moneycrew.discord.command

import jakarta.inject.Inject
import jakarta.inject.Singleton
import net.dv8tion.jda.api.events.message.MessageReceivedEvent
import java.util.concurrent.atomic.AtomicLong

@Singleton
class PingCommand @Inject constructor() : Command {

    override val trigger = "!ping"

    private val counter = AtomicLong()

    override fun handle(event: MessageReceivedEvent) {
        val count = counter.incrementAndGet()
        val plural = if (count == 1L) "" else "s"
        event.channel.sendMessage("pong! (I've received $count ping$plural...)").queue()
    }
}

package org.ellisjones.moneycrew.discord.command

import net.dv8tion.jda.api.events.message.MessageReceivedEvent

interface Command {
    val trigger: String

    fun canHandle(message: String): Boolean = message.startsWith(trigger)

    fun handle(event: MessageReceivedEvent)
}

package org.ellisjones.moneycrew.discord.command

import io.github.oshai.kotlinlogging.KotlinLogging
import jakarta.inject.Inject
import net.dv8tion.jda.api.events.message.MessageReceivedEvent
import java.net.InetAddress
import java.net.UnknownHostException

private val log = KotlinLogging.logger {}

class StatusCommand @Inject constructor() : Command {

    override val trigger = "!status"

    override fun handle(event: MessageReceivedEvent) {
        try {
            event.channel.sendMessage("Host: ${InetAddress.getLocalHost().canonicalHostName}").queue()
        } catch (exception: UnknownHostException) {
            log.error(exception) { "Unable to fetch status" }
        }
    }
}

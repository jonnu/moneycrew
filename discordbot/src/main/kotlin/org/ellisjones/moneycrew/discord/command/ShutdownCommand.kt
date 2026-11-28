package org.ellisjones.moneycrew.discord.command

import jakarta.inject.Inject
import net.dv8tion.jda.api.Permission
import net.dv8tion.jda.api.events.message.MessageReceivedEvent

class ShutdownCommand @Inject constructor() : Command {

    override val trigger = "!quit"

    override fun handle(event: MessageReceivedEvent) {
        val isServerAdmin = event.member?.hasPermission(Permission.ADMINISTRATOR) == true

        event.jda.retrieveApplicationInfo().queue { info ->
            if (isServerAdmin || info.owner.idLong == event.author.idLong) {
                event.channel.sendMessage("I'm outtie...").queue { event.jda.shutdown() }
            }
        }
    }
}

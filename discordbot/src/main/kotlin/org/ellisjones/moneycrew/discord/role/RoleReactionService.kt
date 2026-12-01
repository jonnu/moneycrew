package org.ellisjones.moneycrew.discord.role

import io.github.oshai.kotlinlogging.KotlinLogging
import jakarta.inject.Inject
import jakarta.inject.Singleton
import net.dv8tion.jda.api.JDA
import net.dv8tion.jda.api.entities.Role
import net.dv8tion.jda.api.entities.UserSnowflake
import net.dv8tion.jda.api.entities.emoji.Emoji
import net.dv8tion.jda.api.entities.emoji.RichCustomEmoji
import net.dv8tion.jda.api.events.message.react.GenericMessageReactionEvent
import net.dv8tion.jda.api.events.message.react.MessageReactionAddEvent
import net.dv8tion.jda.api.events.message.react.MessageReactionRemoveEvent
import net.dv8tion.jda.api.exceptions.PermissionException
import net.dv8tion.jda.api.hooks.ListenerAdapter
import org.ellisjones.moneycrew.discord.BotConfig
import org.ellisjones.moneycrew.discord.channel.ensureSoleMessage
import org.ellisjones.moneycrew.discord.text.normalise

private val log = KotlinLogging.logger {}

@Singleton
class RoleReactionService @Inject constructor(
    private val config: BotConfig,
) : ListenerAdapter() {

    @Volatile private var roleMessageId: Long? = null
    @Volatile private var rolesByEmojiId: Map<Long, Role> = emptyMap()

    fun publish(jda: JDA) {
        val bindings = bindEmojiToRoles(jda)
        rolesByEmojiId = bindings.associate { (emoji, role) -> emoji.idLong to role }

        val channel = jda.getTextChannelById(config.roleChannelId)
            ?: return log.warn { "Role channel ${config.roleChannelId} not found" }

        val message = channel.ensureSoleMessage(roleMessage(bindings.map { it.first }))

        roleMessageId = message.idLong
        bindings.forEach { (emoji, _) -> message.addReaction(emoji).queue() }
        log.info { "Bound emoji reaction listener(s) to ${bindings.size} emojis" }
    }

    override fun onMessageReactionAdd(event: MessageReactionAddEvent) = onReaction(event, grant = true)

    override fun onMessageReactionRemove(event: MessageReactionRemoveEvent) = onReaction(event, grant = false)

    private fun onReaction(event: GenericMessageReactionEvent, grant: Boolean) {
        if (event.messageIdLong != roleMessageId || !event.isFromGuild) return
        if (event.userIdLong == event.jda.selfUser.idLong) return
        if (event.emoji.type != Emoji.Type.CUSTOM) return

        val role = rolesByEmojiId[event.emoji.asCustom().idLong] ?: return
        val user = UserSnowflake.fromId(event.userIdLong)

        val onFailure = { error: Throwable -> log.warn { "Couldn't update ${role.name} for ${event.userId}: ${error.message}" } }
        try {
            if (grant) {
                log.info { "Granting ${role.name} to ${event.userId}" }
                event.guild.addRoleToMember(user, role).queue(null, onFailure)
            } else {
                log.info { "Removing ${role.name} from ${event.userId}" }
                event.guild.removeRoleFromMember(user, role).queue(null, onFailure)
            }
        } catch (exception: PermissionException) {
            onFailure(exception)
        }
    }

    private fun bindEmojiToRoles(jda: JDA): List<Pair<RichCustomEmoji, Role>> {
        val rolesByName = jda.roles.associateBy { normalise(it.name) }

        return jda.emojis
            .filterNot { it.isAnimated }
            .mapNotNull { emoji -> rolesByName[normalise(emoji.name)]?.let { emoji to it } }
            .distinctBy { (emoji, _) -> normalise(emoji.name) }
            .sortedBy { (_, role) -> role.name }
            .onEach { (emoji, role) -> log.info { "Bound ${emoji.name} --> ${role.name}" } }
    }

    private companion object {
        fun roleMessage(emojis: List<RichCustomEmoji>): String = buildString {
            append("__Role Administration__\n\n")
            append(emojis.joinToString("\n") { "${it.asMention} → ${normalise(it.name)}" })
            append("\n\nReact to this message to get access to game-specific channels.\n\n ")
        }
    }
}

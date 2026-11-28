package org.ellisjones.moneycrew.discord.di

import dagger.Binds
import dagger.Module
import dagger.multibindings.IntoSet
import org.ellisjones.moneycrew.discord.command.Command
import org.ellisjones.moneycrew.discord.command.PingCommand
import org.ellisjones.moneycrew.discord.command.ShutdownCommand
import org.ellisjones.moneycrew.discord.command.StatusCommand
import org.ellisjones.moneycrew.discord.command.UptimeCommand

@Module
interface CommandModule {
    @Binds @IntoSet fun ping(command: PingCommand): Command
    @Binds @IntoSet fun shutdown(command: ShutdownCommand): Command
    @Binds @IntoSet fun status(command: StatusCommand): Command
    @Binds @IntoSet fun uptime(command: UptimeCommand): Command
}

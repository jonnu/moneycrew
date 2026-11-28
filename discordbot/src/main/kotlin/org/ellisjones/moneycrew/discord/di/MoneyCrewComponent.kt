package org.ellisjones.moneycrew.discord.di

import dagger.BindsInstance
import dagger.Component
import jakarta.inject.Singleton
import org.ellisjones.moneycrew.discord.BotConfig
import org.ellisjones.moneycrew.discord.MoneyCrew

@Singleton
@Component(modules = [CommandModule::class])
interface MoneyCrewComponent {
    fun bot(): MoneyCrew

    @Component.Factory
    interface Factory {
        fun create(@BindsInstance config: BotConfig): MoneyCrewComponent
    }
}

package org.ellisjones.moneycrew.discord

import org.ellisjones.moneycrew.discord.di.DaggerMoneyCrewComponent

fun main(args: Array<String>) {
    val config = BotConfig.from(System.getenv(), args)
    DaggerMoneyCrewComponent.factory().create(config).bot().start()
}

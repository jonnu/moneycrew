package org.ellisjones.moneycrew.discord.text

import java.time.Duration

fun Duration.toWords(): String {
    val parts = listOf(
        toDaysPart() to "day",
        toHoursPart().toLong() to "hour",
        toMinutesPart().toLong() to "minute",
        toSecondsPart().toLong() to "second",
    )
        .filter { (amount, _) -> amount > 0 }
        .map { (amount, unit) -> "$amount $unit${if (amount == 1L) "" else "s"}" }

    return when (parts.size) {
        0 -> "0 seconds"
        1 -> parts.single()
        else -> parts.dropLast(1).joinToString(", ") + " and " + parts.last()
    }
}

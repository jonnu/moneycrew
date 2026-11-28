package org.ellisjones.moneycrew.discord.text

private val META_PREFIX = Regex("^jmc_")
private val NON_WORD_CHARACTERS = Regex("[^\\p{L}\\s\\p{Nd}]+")

fun normalise(input: String?): String =
    input.orEmpty()
        .replaceFirst(META_PREFIX, "")
        .replace(' ', '_')
        .replace(NON_WORD_CHARACTERS, "")
        .lowercase()

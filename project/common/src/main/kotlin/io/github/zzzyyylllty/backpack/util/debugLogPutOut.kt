package io.github.zzzyyylllty.backpack.util

import io.github.zzzyyylllty.backpack.ChoTenBackpack.consoleSender
import io.github.zzzyyylllty.backpack.ChoTenBackpack.devMode
import io.github.zzzyyylllty.backpack.logger.debugS
import org.bukkit.Bukkit

fun devLog(input: String) {
    if (devMode) debugS(input)
}

fun devMode(b: Boolean) {
    devMode = b
}
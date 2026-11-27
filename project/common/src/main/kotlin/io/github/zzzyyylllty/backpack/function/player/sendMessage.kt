package io.github.zzzyyylllty.backpack.function.player

import io.github.zzzyyylllty.backpack.util.toComponent
import org.bukkit.command.CommandSender

fun CommandSender.sendComponent(message: String) {
    if (message.isNotEmpty()) sendMessage(message.toComponent())
}
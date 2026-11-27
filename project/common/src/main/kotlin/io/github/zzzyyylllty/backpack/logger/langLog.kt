package io.github.zzzyyylllty.backpack.logger

import io.github.zzzyyylllty.backpack.ChoTenBackpack
import io.github.zzzyyylllty.backpack.util.minimessage.legacyToMiniMessage
import io.github.zzzyyylllty.backpack.util.mmUtil
import net.kyori.adventure.audience.Audience
import org.bukkit.command.CommandSender
import taboolib.common.platform.function.submitAsync
import taboolib.module.lang.asLangText

val prefix = "[<gradient:#ff8866:#ffff66:#6688ff>ChoTenBackpack</gradient>]"



fun infoL(node: String,vararg args: Any) {
    infoS(ChoTenBackpack.console.asLangText(node,*args))
}
fun severeL(node: String,vararg args: Any) {
    severeS(ChoTenBackpack.console.asLangText(node,*args))
}
fun warningL(node: String,vararg args: Any) {
    warningS(ChoTenBackpack.console.asLangText(node,*args))
}

fun fineS(message: String) {
    submitAsync {
        ChoTenBackpack.consoleSender.sendStringAsComponent("<gray>$prefix [<#66ffcc>FINE</#66ffcc>]</gray> <reset>$message")
    }
}

fun debugS(message: String) {
    submitAsync {
        ChoTenBackpack.consoleSender.sendStringAsComponent("<gray>$prefix [<#ddaa77>DEBUG</#ddaa77>]</gray> <#aaaaaa>$message")
    }
}

fun infoS(message: String) {
    submitAsync {
        ChoTenBackpack.consoleSender.sendStringAsComponent("<gray>$prefix [<#66ccff>INFO</#66ccff>]</gray> <reset>$message")
    }
}

fun warningS(message: String) {
    submitAsync {
        ChoTenBackpack.consoleSender.sendStringAsComponent("<gray>$prefix [<#ffee66>WARN</#ffee66>]</gray> <#eeeeaa>$message")
    }
}

fun severeS(message: String) {
    submitAsync {
        ChoTenBackpack.consoleSender.sendStringAsComponent("<gray>$prefix [<#ff6600>ERROR</#ff6600>]</gray> <#ffccbb>$message")
    }
}

fun CommandSender.sendStringAsComponent(message: String) {
    val sender = this
    (sender as Audience).sendMessage(mmUtil.deserialize(message.legacyToMiniMessage()))
}

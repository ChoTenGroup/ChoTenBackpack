package io.github.zzzyyylllty.backpack.function

import io.github.zzzyyylllty.backpack.ChoTenBackpack.console
import io.github.zzzyyylllty.backpack.ChoTenBackpack.consoleSender
import io.github.zzzyyylllty.backpack.logger.sendStringAsComponent
import io.github.zzzyyylllty.backpack.util.VersionHelper
import org.bukkit.command.CommandSender
import taboolib.common.LifeCycle
import taboolib.common.platform.Awake
import taboolib.common.platform.function.pluginVersion
import taboolib.common.platform.function.runningPlatform
import taboolib.module.lang.asLangText
import taboolib.module.nms.MinecraftVersion.versionId
import taboolib.platform.util.asLangText
import kotlin.collections.joinToString

@Awake(LifeCycle.ENABLE)
fun launchText() {

    val premiumDisplayName = if (VersionHelper().isLi2CO3Premium) {
        "<gradient:yellow:gold>" + console.asLangText("PremiumVersion")
    } else {
        "<gradient:green:aqua>" + console.asLangText("FreeVersion")
    }

    val specialThanks =
        listOf("MAORI", "NK_XingChen", "Jesuzi", "Blue_ruins(BlueIce)", "Zero", "TheAchu", "CedricHunsen")

    consoleSender.sendStringAsComponent(" ")
    consoleSender.sendStringAsComponent("""<gradient:#ff8866:#ffff66:#6688ff> _____             _  _           _                                       """)
    consoleSender.sendStringAsComponent("""<gradient:#ff8866:#ffff66:#6688ff>|  ___|           (_)| |         | |                                      """)
    consoleSender.sendStringAsComponent("""<gradient:#ff8866:#ffff66:#6688ff>| |__   ___   ___  _ | |_   __ _ | |  ___   _ __   _ __   __ _  _ __ ___  """)
    consoleSender.sendStringAsComponent("""<gradient:#ff8866:#ffff66:#6688ff>|  __| / __| / __|| || __| / _` || | / _ \ | '_ \ | '__| / _` || '_ ` _ \ """)
    consoleSender.sendStringAsComponent("""<#ff5333>| |___ \__ \| (__ | || |_ | (_| || || (_) || |_) || |   | (_| || | | | | |""")
    consoleSender.sendStringAsComponent("""<#ff5333>\____/ |___/ \___||_| \__| \__,_||_| \___/ | .__/ |_|    \__,_||_| |_| |_|""")
    consoleSender.sendStringAsComponent("""<#ff5333>                                           |_|                            """)
    consoleSender.sendStringAsComponent(" ")
    consoleSender.sendStringWithPrefix("<dark_aqua>",consoleSender.asLangText("WelcomeSeries"))
    consoleSender.sendStringWithPrefix("<dark_aqua>",consoleSender.asLangText("DesignBy", "<#ff66cc>AkaCandyKAngel</#ff66cc>"))
    consoleSender.sendStringWithPrefix("<dark_aqua>",consoleSender.asLangText("SpecialThanks","<aqua>[<dark_aqua>${specialThanks.joinToString("<dark_gray>, </dark_gray>")}<aqua>]"))
    consoleSender.sendStringWithPrefix("<dark_aqua>",consoleSender.asLangText("PoweredBy", "<#66ccff>TabooLib <gold>6.2"))
    consoleSender.sendStringAsComponent(" ")
    consoleSender.sendStringWithPrefix("<#88ccff>", console.asLangText("Welcome1"))
    consoleSender.sendStringWithPrefix("<#88ccff>", console.asLangText("Welcome2", premiumDisplayName, "${pluginVersion}<reset>", "${runningPlatform.name} - ${versionId}"))
    consoleSender.sendStringAsComponent(" ")
    consoleSender.sendStringWithPrefix("<#66bbff>", console.asLangText("Welcome3", "https://github.com/zzzyyylllty"))
    consoleSender.sendStringWithPrefix("<#66bbff>", console.asLangText("Welcome4", "https://github.com/zzzyyylllty/ChoTenBackpack"))
    consoleSender.sendStringWithPrefix("<#66bbff>", console.asLangText("Welcome5", "https://chotengroup.gitbook.io/backpack"))
    consoleSender.sendStringAsComponent(" ")
    if (VersionHelper().isLi2CO3Premium) consoleSender.sendStringWithPrefix("<gradient:red:yellow:green:aqua:light_purple>", console.asLangText("PremiumVersionWelcome", premiumDisplayName))
    consoleSender.sendStringAsComponent(" ")

}

private fun CommandSender.sendStringWithPrefix(prefix: String, message: String) {
    this.sendStringAsComponent(prefix + message)
}
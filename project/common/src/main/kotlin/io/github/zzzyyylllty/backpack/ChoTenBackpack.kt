package io.github.zzzyyylllty.backpack

import org.bukkit.command.CommandSender
import taboolib.common.LifeCycle
import taboolib.common.env.RuntimeDependencies
import taboolib.common.env.RuntimeDependency
import taboolib.common.platform.Awake
import taboolib.common.platform.Plugin
import taboolib.common.platform.event.SubscribeEvent
import taboolib.common.platform.function.console
import taboolib.common.platform.function.info
import taboolib.common.platform.function.submit
import taboolib.common.platform.function.releaseResourceFolder
import taboolib.module.configuration.Config
import taboolib.module.configuration.Configuration
import io.github.zzzyyylllty.backpack.util.LoreFormatManager
import taboolib.module.kether.KetherShell
import taboolib.module.lang.event.PlayerSelectLocaleEvent
import taboolib.module.lang.event.SystemSelectLocaleEvent
import java.io.File
import java.time.format.DateTimeFormatter


object ChoTenBackpack : Plugin() {


    @Config("config.yml")
    lateinit var config: Configuration

    val console by lazy { console() }
    val consoleSender by lazy { console.castSafely<CommandSender>()!! }
    var reloadTimes: Int = 0

    val ketherScriptCache: HashMap<String, KetherShell.Cache?> = hashMapOf()

    var devMode = true


    @SubscribeEvent
    fun lang(event: PlayerSelectLocaleEvent) {
        event.locale = config.getString("lang", "en_US")!!
    }

    @SubscribeEvent
    fun lang(event: SystemSelectLocaleEvent) {
        event.locale = config.getString("lang", "en_US")!!
    }

    fun reloadCustomConfig(async: Boolean = true) {
        submit(async) {
            reloadTimes++
            config.reload()
        }
    }

}

private fun registerCommands() {
    // Commands are now registered via @CommandHeader annotations
    // See: MainCommand.kt, DebugCommand.kt, AdminCommand.kt
    info("ChoTenBackpack commands registered via annotation system")
}
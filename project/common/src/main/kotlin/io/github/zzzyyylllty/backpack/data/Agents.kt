package io.github.zzzyyylllty.backpack.data

import com.google.gson.Gson
import io.github.zzzyyylllty.backpack.ChoTenBackpack
import io.github.zzzyyylllty.backpack.ChoTenBackpack.consoleSender
import io.github.zzzyyylllty.backpack.function.javascript.EventUtil
import io.github.zzzyyylllty.backpack.function.javascript.ItemStackUtil
import io.github.zzzyyylllty.backpack.function.javascript.PlayerUtil
import io.github.zzzyyylllty.backpack.function.javascript.ThreadUtil
import io.github.zzzyyylllty.backpack.function.kether.evalKether
import io.github.zzzyyylllty.backpack.util.ExternalItemHelper
import io.github.zzzyyylllty.backpack.util.mmJsonUtil
import io.github.zzzyyylllty.backpack.util.mmLegacyAmpersandUtil
import io.github.zzzyyylllty.backpack.util.mmLegacySectionUtil
import io.github.zzzyyylllty.backpack.util.mmUtil
import org.bukkit.Bukkit
import org.bukkit.entity.Player
import taboolib.common.LifeCycle
import taboolib.common.platform.Awake
import taboolib.common.platform.function.submit
import taboolib.common.platform.function.submitAsync
import taboolib.platform.util.bukkitPlugin

var defaultData = LinkedHashMap<String, Any?>()

@Awake(LifeCycle.ENABLE)
fun registerExternalData() {
    defaultData.putAll(
        linkedMapOf(
            "mmUtil" to mmUtil,
            "mmJsonUtil" to mmJsonUtil,
            "mmLegacySectionUtil" to mmLegacySectionUtil,
            "mmLegacyAmpersandUtil" to mmLegacyAmpersandUtil,
//            "jsonUtils" to jsonUtils,
            "ItemStackUtil" to ItemStackUtil,
            "EventUtil" to EventUtil,
            "ThreadUtil" to ThreadUtil,
            "PlayerUtil" to PlayerUtil,
            "Math" to Math::class.java,
            "System" to System::class.java,
            "Bukkit" to Bukkit::class.java,
            "Gson" to Gson::class.java,
            "consoleSender" to consoleSender,
            "ExternalItemHelper" to ExternalItemHelper,
            "bukkitPlugin" to bukkitPlugin,
            "scheduler" to Bukkit.getScheduler(),
            "EsciObj" to ChoTenBackpack,
        ))
}

data class Agents(
    val agents: LinkedHashMap<String, List<String>>
) {
    fun runAgent(agent: String, extraVariables: Map<String, Any?>, player: Player?) {
        agents[agent]?.let { script ->
            script.evalKether(player, extraVariables + defaultData)
        }
    }
}

package io.github.zzzyyylllty.backpack.util

import cn.gtemc.itembridge.api.ItemBridge
import cn.gtemc.itembridge.api.context.BuildContext
import cn.gtemc.itembridge.core.BukkitItemBridge
import io.github.zzzyyylllty.backpack.logger.infoS
import io.github.zzzyyylllty.backpack.logger.severeS
import org.bukkit.Material
import org.bukkit.entity.Player
import org.bukkit.inventory.ItemStack


object ExternalItemHelper {

    private val vanillaSources = setOf("minecraft", "mc", "vanilla")

    var itemBridge: ItemBridge<ItemStack?, Player?>? =
        try {
            BukkitItemBridge.builder()
                .onHookSuccess({ p -> infoS("Hooked External item source: $p") })
                .onHookFailure({ p, e -> severeS("Failed to hook External item " + p + ", because " + e.message) })
                .detectSupportedPlugins()
                .build()
        } catch (e: Exception) {
            severeS("Failed to initialize ItemBridge: ${e.message}")
            null
        }
}


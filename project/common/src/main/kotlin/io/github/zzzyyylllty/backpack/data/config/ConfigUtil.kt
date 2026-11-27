package io.github.zzzyyylllty.backpack.data.config

import io.github.zzzyyylllty.backpack.data.Agents
import io.github.zzzyyylllty.backpack.logger.warningL
import org.bukkit.entity.Player
import taboolib.module.lang.asLangText
import kotlin.collections.contains
import kotlin.collections.forEach
import kotlin.collections.getOrElse
import kotlin.collections.set
import kotlin.collections.toMutableMap
import kotlin.let
import kotlin.text.isEmpty
import kotlin.text.matches
import kotlin.text.split
import kotlin.text.toInt
import kotlin.text.toLong
import kotlin.text.toRegex
import kotlin.to

object ConfigUtil {
    fun getString(input: Any?): String? {
        return input?.toString()
    }
    fun getInt(input: Any?): Int? {
        return input?.toString()?.toInt()
    }

    fun getLong(input: Any?): Long? {
        return input?.toString()?.toLong()
    }
    fun getDeep(input: Any?, location: String): Any? {
        if (input == null || location.isEmpty()) return null

        val keys = location.split(".")
        var current: Any? = input

        for (key in keys) {
            if (current !is Map<*, *>) return input
            current = current[key]
        }
        return current
    }
    fun getAgents(input: Any?): Agents? {
        if (input == null) return null

        val agentsRaw = (if (input !is Map<*, *>) return null else input["agents"] ?: input["agent"]) as LinkedHashMap<String, Any>? ?: return null

        val agents = LinkedHashMap<String, List<String>>()

        for (agentPart in agentsRaw) {
            val agentName = agentPart.key
            val agentData = agentPart.value
            val script = agentData.asListEnhanced()
            if (script != null) {
                agents[agentName] = script // js: 前缀 → JS，无前缀/kether: → Kether
            }
        }

        return if (agents.isEmpty()) null else Agents(agents)
    }
    fun existDeep(input: Any?, location: String): Boolean {
        if (input == null || location.isEmpty()) return false

        val keys = location.split(".")
        var current: Any? = input

        for (key in keys) {
            if (current !is Map<*, *>) return (current != null)
            current = current[key]
        }
        return (current != null)
    }



}
fun checkRegexMatch(input: String, regex: String): Boolean {
    return input.matches(regex.toRegex())
}



fun Any?.asListEnhanced() : List<String>? {
    if (this == null) return null
    val thisList = if (this is List<*>) this else listOf(this)
    val list = mutableListOf<String>()
    for (string in thisList) {
        if (string == null) continue
        list.addAll(string.toString().split("\n","<br>", ignoreCase = true))
    }
    if (!list.isEmpty() && list.last() == "") list.removeLast()
    return list
}

fun Any?.asListedStringEnhanced() : String? {
    return this.asListEnhanced()?.joinToString("\n")
}

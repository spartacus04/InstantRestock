package me.spartacus04.instantrestock.datatype

import me.spartacus04.instantrestock.InstantRestock
import me.spartacus04.instantrestock.InstantRestock.Companion.CONFIG
import me.spartacus04.instantrestock.InstantRestock.Companion.INSTANCE
import me.spartacus04.instantrestock.datatype.TradesDataType
import org.bukkit.entity.AbstractVillager

val legacyTradesDataType = listOf(
    TradesDataType(INSTANCE)
)

val tradesDataType = TradesDataType(INSTANCE)

/**
* In API versions 1.20.6 and earlier, Villager.Profession is a class.
* In versions 1.21 and later, it is an interface.
* This method uses reflection to get the profession.key.key field of the villager.
*
* @return The profession name of the villager.
*/
fun AbstractVillager.getProfessionKey(): String {
    val profession = this::class.java.getMethod("getProfession").invoke(this)
    val key = profession::class.java.getMethod("getKey").invoke(profession)
    val keyKey = key::class.java.getMethod("getKey").invoke(key)
    return keyKey.toString()
}

fun AbstractVillager.migrateKey() {
    if(this.hasBackupTrades()) return
    
    for(legacyDataType in legacyTradesDataType) {
        val tradesData = this.persistentDataContainer.get(legacyDataType.namespacedKey, legacyDataType)
        
        if(tradesData != null) {
            this.persistentDataContainer.set(tradesDataType.namespacedKey, tradesDataType, tradesData)
            this.persistentDataContainer.remove(legacyDataType.namespacedKey)
        }
    }
}

fun AbstractVillager.hasBackupTrades(): Boolean {
    return this.persistentDataContainer.has(tradesDataType.namespacedKey, tradesDataType)
}

fun AbstractVillager.saveBackupTrades() {
    val uses = this.recipes.map { it.maxUses }.toIntArray()
    
    this.persistentDataContainer.set(tradesDataType.namespacedKey, tradesDataType, uses)
}

fun AbstractVillager.deleteBackupTrades() {
    this.persistentDataContainer.remove(tradesDataType.namespacedKey)
}

fun AbstractVillager.restoreBackupTrades() {
    val tradesData = this.persistentDataContainer.get(tradesDataType.namespacedKey, tradesDataType)
    
    if (tradesData != null) {
        try {
            this.recipes.forEachIndexed { index, recipe ->
                recipe.maxUses = tradesData[index]
            }
        } catch (_: IndexOutOfBoundsException) {}
    }
}

fun AbstractVillager.setMaxTrades(maxTrades: Int) {
    this.recipes.forEach {
        it.maxUses = if(maxTrades <= 0) {
            Int.MAX_VALUE
        } else {
            maxTrades
        }

        if(CONFIG.MAX_TRADES == Int.MAX_VALUE) it.uses = 0
        if(INSTANCE.serverVersion >= "1.18" && CONFIG.DISABLE_PRICE_PENALTY) it.demand = 0
    }
}
package me.spartacus04.instantrestock.villager

import me.spartacus04.instantrestock.InstantRestock.Companion.CONFIG
import me.spartacus04.instantrestock.InstantRestock.Companion.INSTANCE
import me.spartacus04.instantrestock.villager.legacy.TradesDataTypeV1
import org.bukkit.entity.AbstractVillager

val legacyTradesDataType = listOf(
    TradesDataTypeV1(INSTANCE)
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

/**
 * Checks if the villager has a specific key in its persistent data container.
 * If the villager has legacy trades data, it will migrate the data to the new format.
 *
 * @return True if the villager has the key, false otherwise.
 */
fun AbstractVillager.hasKey() : Boolean {
    if(this.hasBackupTrades()) return true

    for(legacyDataType in legacyTradesDataType) {
        val tradesData = this.persistentDataContainer.get(legacyDataType.namespacedKey, legacyDataType)
        
        if(tradesData != null) {
            this.persistentDataContainer.set(tradesDataType.namespacedKey, tradesDataType, tradesData)
            this.persistentDataContainer.remove(legacyDataType.namespacedKey)
            return true
        }
    }
    
    return false
}

/**
 * Checks if the villager has backup trades stored in its persistent data container.
 * 
 * @return True if the villager has backup trades, false otherwise.
 */
fun AbstractVillager.hasBackupTrades(): Boolean {
    return this.persistentDataContainer.has(tradesDataType.namespacedKey, tradesDataType)
}

/**
 * Saves the villager's current trades to its persistent data container as backup trades.
 */
fun AbstractVillager.saveBackupTrades() {
    val uses = this.recipes.map { it.maxUses }.toIntArray()
    
    this.persistentDataContainer.set(tradesDataType.namespacedKey, tradesDataType, uses)
}

/**
 * Deletes the villager's backup trades from its persistent data container.
 */
fun AbstractVillager.deleteBackupTrades() {
    this.persistentDataContainer.remove(tradesDataType.namespacedKey)
}

/**
 * Restores the villager's trades from its backup trades stored in the persistent data container.
 * If no backup trades are found, this method does nothing.
 */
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

/**
 * Sets the maximum number of trades for the villager.
 * @param maxTrades The maximum number of trades.
 * 
 * If maxTrades is less than or equal to 0, the maximum number of trades will be set to Int.MAX_VALUE.
 * If CONFIG.MAX_TRADES is set to Int.MAX_VALUE, the uses of each trade will be set to 0.
 * If the server version is 1.18 or higher and CONFIG.DISABLE_PRICE_PENALTY is true, the demand of each trade will be set to 0.
 */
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
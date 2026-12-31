package me.spartacus04.instantrestock.listeners

import me.spartacus04.colosseum.ColosseumPlugin
import me.spartacus04.colosseum.listeners.ColosseumListener
import me.spartacus04.instantrestock.InstantRestock.Companion.CONFIG
import me.spartacus04.instantrestock.villager.deleteBackupTrades
import me.spartacus04.instantrestock.villager.getProfessionKey
import me.spartacus04.instantrestock.villager.hasBackupTrades
import me.spartacus04.instantrestock.villager.hasKey
import me.spartacus04.instantrestock.villager.restoreBackupTrades
import me.spartacus04.instantrestock.villager.saveBackupTrades
import me.spartacus04.instantrestock.villager.setMaxTrades
import org.bukkit.entity.AbstractVillager
import org.bukkit.entity.EntityType
import org.bukkit.event.EventHandler
import org.bukkit.event.entity.VillagerAcquireTradeEvent
import org.bukkit.event.player.PlayerInteractAtEntityEvent

@Suppress("unused")
internal class VillagerEvent(plugin: ColosseumPlugin) : ColosseumListener(plugin) {
    @EventHandler
    fun onPlayerInteractAtEntityEvent(e: PlayerInteractAtEntityEvent) {
        val merchant = e.rightClicked as? AbstractVillager ?: return
        
        if (!merchant.hasKey()) {
            merchant.saveBackupTrades()
            merchant.setMaxTrades(CONFIG.MAX_TRADES)
        } else {
            if(CONFIG.UNINSTALL_MODE) {
                merchant.restoreBackupTrades()
                merchant.deleteBackupTrades()

                return
            }

            if(merchant.type == EntityType.WANDERING_TRADER && !CONFIG.ALLOW_TRAVELLING_MERCHANTS) {
                merchant.restoreBackupTrades()
                merchant.deleteBackupTrades()
                
                return
            }

            if(merchant.type == EntityType.VILLAGER) {
                if(CONFIG.VILLAGER_BLACKLIST.contains(merchant.getProfessionKey().uppercase())) {
                    merchant.restoreBackupTrades()
                    merchant.deleteBackupTrades()

                    return
                }
            }
        }
    }

    @EventHandler
    fun onVillagerUpgrade(e: VillagerAcquireTradeEvent) {
        val merchant = e.entity

        if(CONFIG.UNINSTALL_MODE) return
        if(merchant.type == EntityType.WANDERING_TRADER && !CONFIG.ALLOW_TRAVELLING_MERCHANTS) return

        if (merchant.hasKey()) {
            merchant.restoreBackupTrades()
            merchant.saveBackupTrades()
            merchant.setMaxTrades(CONFIG.MAX_TRADES)
        }
    }
}
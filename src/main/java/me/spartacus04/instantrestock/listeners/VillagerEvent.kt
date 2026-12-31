package me.spartacus04.instantrestock.listeners

import me.spartacus04.colosseum.ColosseumPlugin
import me.spartacus04.colosseum.listeners.ColosseumListener
import me.spartacus04.instantrestock.InstantRestock.Companion.CONFIG
import me.spartacus04.instantrestock.InstantRestock.Companion.KEY
import me.spartacus04.instantrestock.datatype.deleteBackupTrades
import me.spartacus04.instantrestock.datatype.getProfessionKey
import me.spartacus04.instantrestock.datatype.hasBackupTrades
import me.spartacus04.instantrestock.datatype.migrateKey
import me.spartacus04.instantrestock.datatype.restoreBackupTrades
import me.spartacus04.instantrestock.datatype.saveBackupTrades
import me.spartacus04.instantrestock.datatype.setMaxTrades
import org.bukkit.entity.AbstractVillager
import org.bukkit.entity.EntityType
import org.bukkit.event.EventHandler
import org.bukkit.event.entity.VillagerAcquireTradeEvent
import org.bukkit.event.player.PlayerInteractAtEntityEvent

@Suppress("unused")
internal class VillagerEvent(plugin: ColosseumPlugin) : ColosseumListener(plugin) {
    @EventHandler
    fun onPlayerInteractAtEntityEvent(e: PlayerInteractAtEntityEvent) {
        if(e.rightClicked !is AbstractVillager) return

        val merchant = e.rightClicked as AbstractVillager
        
        merchant.migrateKey()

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

        if(!merchant.hasBackupTrades()) {
            merchant.saveBackupTrades()
        }

        merchant.setMaxTrades(CONFIG.MAX_TRADES)
    }

    @EventHandler
    fun onVillagerUpgrade(e: VillagerAcquireTradeEvent) {
        val merchant = e.entity

        if(CONFIG.UNINSTALL_MODE) return
        if(merchant.type == EntityType.WANDERING_TRADER && !CONFIG.ALLOW_TRAVELLING_MERCHANTS) return

        if (merchant.hasBackupTrades()) {
            merchant.restoreBackupTrades()
            merchant.saveBackupTrades()

            merchant.setMaxTrades(CONFIG.MAX_TRADES)
        }
    }
}
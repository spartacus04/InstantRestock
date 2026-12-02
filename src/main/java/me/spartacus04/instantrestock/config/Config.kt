package me.spartacus04.instantrestock.config

import com.google.gson.annotations.SerializedName
import me.spartacus04.colosseum.config.ConfigField
import me.spartacus04.colosseum.config.FileBind
import me.spartacus04.instantrestock.InstantRestock

/**
 * Represents the configuration for the plugin.
 *
 * @property MAX_TRADES The maximum number of trades allowed.
 * @property VILLAGER_BLACKLIST The list of blacklisted villagers.
 * @property DISABLE_PRICE_PENALTY Indicates if the price penalty is disabled.
 * @property UNINSTALL_MODE Indicates if the uninstall mode is enabled.
 * @property ALLOW_TRAVELLING_MERCHANTS Indicates if travelling merchants are allowed.
 * @property CHECK_UPDATE Indicates if checking for updates is allowed.
 * @property ALLOW_METRICS Indicates if metrics are allowed.
 */
@Suppress("PropertyName")
data class Config(
    @ConfigField(
        "lang",
        "The language mode of the plugin",
        "default"
    )
    var LANG: FieldLanguageMode = FieldLanguageMode.DEFAULT,

    @ConfigField(
        "maxTrades",
        "The maximum amount of trades a villager can have per restock",
        "0"
    )
    var MAX_TRADES: Int = 0,

    @ConfigField(
        "villagerBlacklist",
        "The list of professions that should not be restocked",
        "[]"
    )
    var VILLAGER_BLACKLIST: ArrayList<String> = ArrayList(),

    @ConfigField(
        "disablePricePenalty",
        "Indicates if the price penalty should be disabled",
        "true"
    )
    var DISABLE_PRICE_PENALTY: Boolean = true,

    @ConfigField(
        "uninstallMode",
        "Indicates if the plugin should be in uninstall mode",
        "false"
    )
    var UNINSTALL_MODE: Boolean = false,

    @ConfigField(
        "allowTravellingMerchants",
        "Indicates if travelling merchants are allowed",
        "true"
    )
    var ALLOW_TRAVELLING_MERCHANTS: Boolean = true,

    @ConfigField(
        "checkUpdate",
        "Indicates if the plugin should check for updates",
        "true"
    )
    var CHECK_UPDATE: Boolean = true,

    @ConfigField(
        "allowMetrics",
        "Indicates if metrics are allowed",
        "true"
    )
    var ALLOW_METRICS: Boolean = true
) : FileBind("config.json", Config::class.java, InstantRestock.INSTANCE) {
    @Suppress("unused")
    @SerializedName($$"$schema")
    private val schema = "https://raw.githubusercontent.com/spartacus04/InstantRestock/master/configSchema.json"
}

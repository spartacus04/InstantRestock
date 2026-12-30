package me.spartacus04.instantrestock.datatype

import org.bukkit.NamespacedKey
import org.bukkit.persistence.PersistentDataType
import org.bukkit.plugin.java.JavaPlugin
import kotlin.lazy

/**
 * Abstract class that extends PersistentDataType and provides a NamespacedKey for the plugin.
 * 
 * @param Primitive The primitive type of the data.
 * @param Complex The complex type of the data.
 * @param plugin The JavaPlugin instance.
 * @param key The key used to create the NamespacedKey.
 */
abstract class KeyedPersistentDataType<Primitive, Complex>(protected val plugin: JavaPlugin, private val key: String) : PersistentDataType<Primitive, Complex> {
    
    /**
     * Lazily initialized NamespacedKey for the plugin and key.
     */
    val namespacedKey by lazy {
        NamespacedKey(plugin, key)
    }
}
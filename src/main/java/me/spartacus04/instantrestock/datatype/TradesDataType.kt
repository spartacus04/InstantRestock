package me.spartacus04.instantrestock.datatype

import me.spartacus04.instantrestock.datatype.KeyedPersistentDataType
import org.bukkit.persistence.PersistentDataAdapterContext
import org.bukkit.plugin.java.JavaPlugin

/**
 * Custom PersistentDataType implementation for converting between ByteArray and IntArray.
 */
class TradesDataType(plugin: JavaPlugin) : KeyedPersistentDataType<ByteArray, IntArray>(plugin, "backup_trades") {
    /**
     * Returns the primitive type of the data.
     *
     * @return The primitive type, which is ByteArray in this case.
     */
    override fun getPrimitiveType(): Class<ByteArray> {
        return ByteArray::class.java
    }

    /**
     * Returns the complex type of the data.
     *
     * @return The complex type, which is IntArray in this case.
     */
    override fun getComplexType(): Class<IntArray> {
        return IntArray::class.java
    }

    /**
     * Converts the complex type (IntArray) to the primitive type (ByteArray).
     *
     * @param complex The complex type to convert.
     * @param context The PersistentDataAdapterContext.
     * @return The converted primitive type (ByteArray).
     */
    override fun toPrimitive(complex: IntArray, context: PersistentDataAdapterContext): ByteArray {
        val bytes = ByteArray(complex.size * Int.SIZE_BYTES)

        complex.forEachIndexed { i, value ->
            val offset = i * Int.SIZE_BYTES
            bytes[offset] = (value shr 24).toByte()
            bytes[offset + 1] = (value shr 16).toByte()
            bytes[offset + 2] = (value shr 8).toByte()
            bytes[offset + 3] = value.toByte()
        }

        return bytes
    }

    /**
     * Converts the primitive type (ByteArray) to the complex type (IntArray).
     *
     * @param primitive The primitive type to convert.
     * @param context The PersistentDataAdapterContext.
     * @return The converted complex type (IntArray).
     */
    override fun fromPrimitive(primitive: ByteArray, context: PersistentDataAdapterContext): IntArray {
        require(primitive.size % Int.SIZE_BYTES == 0) {
            "Serialized trades must contain a whole number of integers"
        }

        val ints = IntArray(primitive.size / Int.SIZE_BYTES)

        ints.indices.forEach { i ->
            val offset = i * Int.SIZE_BYTES
            ints[i] =
                ((primitive[offset].toInt() and 0xff) shl 24) or
                ((primitive[offset + 1].toInt() and 0xff) shl 16) or
                ((primitive[offset + 2].toInt() and 0xff) shl 8) or
                (primitive[offset + 3].toInt() and 0xff)
        }

        return ints
    }
}
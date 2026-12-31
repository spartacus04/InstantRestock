-libraryjars <java.home>/jmods/java.base.jmod(!**.jar;!module-info.class)
-libraryjars <java.home>/jmods/java.compiler.jmod(!**.jar;!module-info.class)
-libraryjars <java.home>/jmods/java.datatransfer.jmod(!**.jar;!module-info.class)
-libraryjars <java.home>/jmods/java.desktop.jmod(!**.jar;!module-info.class)
-libraryjars <java.home>/jmods/java.instrument.jmod(!**.jar;!module-info.class)
-libraryjars <java.home>/jmods/java.logging.jmod(!**.jar;!module-info.class)
-libraryjars <java.home>/jmods/java.management.jmod(!**.jar;!module-info.class)
-libraryjars <java.home>/jmods/java.management.rmi.jmod(!**.jar;!module-info.class)
-libraryjars <java.home>/jmods/java.naming.jmod(!**.jar;!module-info.class)
-libraryjars <java.home>/jmods/java.net.http.jmod(!**.jar;!module-info.class)
-libraryjars <java.home>/jmods/java.prefs.jmod(!**.jar;!module-info.class)
-libraryjars <java.home>/jmods/java.rmi.jmod(!**.jar;!module-info.class)
-libraryjars <java.home>/jmods/java.scripting.jmod(!**.jar;!module-info.class)
-libraryjars <java.home>/jmods/java.se.jmod(!**.jar;!module-info.class)
-libraryjars <java.home>/jmods/java.security.jgss.jmod(!**.jar;!module-info.class)
-libraryjars <java.home>/jmods/java.security.sasl.jmod(!**.jar;!module-info.class)
-libraryjars <java.home>/jmods/java.smartcardio.jmod(!**.jar;!module-info.class)
-libraryjars <java.home>/jmods/java.sql.jmod(!**.jar;!module-info.class)
-libraryjars <java.home>/jmods/java.sql.rowset.jmod(!**.jar;!module-info.class)
-libraryjars <java.home>/jmods/java.transaction.xa.jmod(!**.jar;!module-info.class)
-libraryjars <java.home>/jmods/java.xml.crypto.jmod(!**.jar;!module-info.class)
-libraryjars <java.home>/jmods/java.xml.jmod(!**.jar;!module-info.class)

# The plugin entry point is loaded by Bukkit from plugin.yml.
-keep class me.spartacus04.instantrestock.InstantRestock {
    *;
}
-keep class me.spartacus04.instantrestock.InstantRestock$* {
    *;
}

# Commands are instantiated reflectively by Colosseum.
-keep class me.spartacus04.instantrestock.commands.** {
    *;
}

# Config is serialized by Gson and inspected through ConfigField/SerializedName annotations.
-keep class me.spartacus04.instantrestock.config.** {
    *;
}

# Event handlers are discovered through the @EventHandler annotation.
-keep class me.spartacus04.instantrestock.listeners.** {
    *;
}
-keepclassmembers class * {
    @org.bukkit.event.EventHandler <methods>;
}

# Villager extensions are used directly; keep their names to keep stack traces readable.
-keep class me.spartacus04.instantrestock.villager.** {
    *;
}
-keep class me.spartacus04.instantrestock.utils.** {
    *;
}

# Relocated libraries (Gson, Colosseum, Kotlin stdlib, bStats) use reflection internally.
-keep class me.spartacus04.instantrestock.dependencies.** {
    *;
}

# Optional Paper/Folia APIs referenced by Colosseum and bStats, absent from the Spigot API.
-dontwarn io.papermc.paper.**
-dontwarn me.spartacus04.instantrestock.dependencies.colosseum.scheduler.schedulersImpl.folia.**
-dontwarn me.spartacus04.instantrestock.dependencies.errorprone.**

# Gson uses annotations and generic signatures at runtime.
-keepattributes Signature,InnerClasses,EnclosingMethod
-keepattributes *Annotation*
-keepclassmembers class * {
    @me.spartacus04.instantrestock.dependencies.gson.annotations.SerializedName <fields>;
}

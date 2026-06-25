package it.omnisys.plugin.omnisysweatherdayfix.Utils;

import org.bukkit.ChatColor;

public class ColorUtils {
    public static String color(String message) {
        return ChatColor.translateAlternateColorCodes('&', message);
    }
}

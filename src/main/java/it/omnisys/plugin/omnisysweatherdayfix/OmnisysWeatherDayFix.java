package it.omnisys.plugin.omnisysweatherdayfix;

import it.omnisys.plugin.omnisysweatherdayfix.Listeners.WeatherCycleListener;
import it.omnisys.plugin.omnisysweatherdayfix.Tasks.KeepDayTask;
import org.bukkit.configuration.InvalidConfigurationException;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitTask;

import java.io.File;
import java.io.IOException;

import static it.omnisys.plugin.omnisysweatherdayfix.Utils.ColorUtils.color;

public final class OmnisysWeatherDayFix extends JavaPlugin {

    public static OmnisysWeatherDayFix plugin;

    @Override
    public void onEnable() {
        // Plugin startup logic

        plugin = this;
        getServer().getConsoleSender().sendMessage(color("\n" +
                "   &b________   &r\n" +
                "   &b\\_____  \\  &b&nOmnisys&8 WeatherDayFix&r\n" +
                "   &b /   |   \\   &bRunning version&8 1.0.2&r\n" +
                "   &b/    |    \\&r\n" +
                "   &b\\_______  /&r\n" +
                "   &b        \\/ &r\n" ));

        // CONFIGS
        createDefaultConfig();


        // LISTENERS
        getServer().getPluginManager().registerEvents(new WeatherCycleListener(), this);

        BukkitTask keepDayTask = new KeepDayTask(this).runTask(this);
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
        getServer().getConsoleSender().sendMessage(color("\n" +
                "   &b________   &r\n" +
                "   &b\\_____  \\  &b&nOmnisys&8 WeatherDayFix&r\n" +
                "   &b /   |   \\   &cDisabled [v1.0.1]&r\n" +
                "   &b/    |    \\&r\n" +
                "   &b\\_______  /&r\n" +
                "   &b        \\/ &r\n" ));
    }

    private File defaultConfigFile;
    private FileConfiguration defaultConfig;

    public FileConfiguration getDefaultConfig() {
        return this.defaultConfig;
    }

    private void createDefaultConfig() {
        defaultConfigFile = new File(getDataFolder(), "config.yml");
        if (!defaultConfigFile.exists()) {
            defaultConfigFile.getParentFile().mkdirs();
            saveResource("config.yml", false);
        }

        defaultConfig = new YamlConfiguration();
        try {
            defaultConfig.load(defaultConfigFile);
        } catch (IOException | InvalidConfigurationException e) {
            e.printStackTrace();
        }
    }
}

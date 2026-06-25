package it.omnisys.plugin.omnisysweatherdayfix.Tasks;

import it.omnisys.plugin.omnisysweatherdayfix.OmnisysWeatherDayFix;
import org.bukkit.Bukkit;
import org.bukkit.scheduler.BukkitRunnable;

import static it.omnisys.plugin.omnisysweatherdayfix.OmnisysWeatherDayFix.plugin;
import static it.omnisys.plugin.omnisysweatherdayfix.Utils.ColorUtils.color;

public class KeepDayTask extends BukkitRunnable {

    OmnisysWeatherDayFix pl;

    public KeepDayTask(OmnisysWeatherDayFix pl) {
        this.pl = plugin;
    }

    @Override
    public void run() {
        String world = plugin.getDefaultConfig().getString("world");
        if(Bukkit.getServer().getWorld(world) != null) {
            Bukkit.getServer().getWorld(plugin.getDefaultConfig().getString("world")).setTime(0L);
        } else {
            Bukkit.getServer().getConsoleSender().sendMessage(color("[OMNISYSWHEATHERDAYFIX] &cIl mondo settato attualmente nella config (" + world + ") non esiste." + " Modificalo nella config.yml e riprova"));
        }
    }
}

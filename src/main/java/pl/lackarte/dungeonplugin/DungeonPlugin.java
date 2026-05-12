package pl.lackarte.dungeonplugin;

import org.bukkit.plugin.java.JavaPlugin;

public class DungeonPlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("DungeonPlugin załadowany!");
    }
}

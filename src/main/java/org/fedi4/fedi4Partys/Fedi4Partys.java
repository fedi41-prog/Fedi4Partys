package org.fedi4.fedi4Partys;

import org.bukkit.plugin.java.JavaPlugin;
import org.fedi4.fedi4Partys.command.PartyCommand;

public final class Fedi4Partys extends JavaPlugin {

    @Override
    public void onEnable() {
        // Plugin startup logic

        getCommand("party").setExecutor(new PartyCommand());
        getCommand("party").setTabCompleter(new PartyCommand());


    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}

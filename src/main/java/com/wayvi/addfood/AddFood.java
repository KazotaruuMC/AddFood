package com.wayvi.addfood;

import com.wayvi.addfood.commands.addFoodCommand;
import fr.traqueur.commands.spigot.CommandManager;
import org.bukkit.plugin.java.JavaPlugin;

public final class AddFood extends JavaPlugin {

    private CommandManager<AddFood> commandManager;

    @Override
    public void onEnable() {


        commandManager = new CommandManager<>(this);
        commandManager.setDebug(false);
        commandManager.registerCommand(new addFoodCommand(this));


    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}

package com.wayvi.addfood.commands;

import com.wayvi.addfood.AddFood;
import com.wayvi.addfood.constants.Permissions;
import fr.traqueur.commands.api.arguments.Arguments;
import fr.traqueur.commands.spigot.Command;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.Arrays;
import java.util.stream.Collectors;

public class addFoodCommand extends Command<AddFood> {



    public addFoodCommand(AddFood plugin) {
        super(plugin, "addfood");
        setPermission(Permissions.ADD_FOOD.getPermission());
        addArgs("player", Player.class, (sender, args) ->
                Bukkit.getOnlinePlayers().stream()
                        .map(Player::getName)
                        .collect(Collectors.toList())
        );
        addArgs("amount", Integer.class, (sender, args) -> Arrays.asList("1","2","3", "10"));
        addArgs("saturation", Integer.class, (sender, args) -> Arrays.asList("1","2","3", "10"));
    }

    @Override
    public void execute(CommandSender commandSender, Arguments arguments) {

        Player player = arguments.get("player");
        int amount = arguments.get("amount");
        int saturation = arguments.get("saturation");

        player.setFoodLevel(player.getFoodLevel() + amount);
        player.setSaturation(player.getSaturation() + saturation);
    }
}

package commands;

import com.example.plugin.TrashRoleplayInit;
import com.hypixel.hytale.server.core.command.system.basecommands.AbstractCommandCollection;
import functions.About;

public class ConfigCommands extends AbstractCommandCollection {

    public ConfigCommands(TrashRoleplayInit trashRoleplayInit) {
        super("Config", "Configs for Trash Roleplay!");
        addSubCommand(new About(trashRoleplayInit));
    }

}
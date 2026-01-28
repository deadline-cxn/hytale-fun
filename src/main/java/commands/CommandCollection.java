package commands;

import com.example.plugin.TrashRoleplayInit;
import com.hypixel.hytale.server.core.command.system.basecommands.AbstractCommandCollection;

public class CommandCollection extends AbstractCommandCollection {

    public CommandCollection(TrashRoleplayInit trashRoleplayInit) {
        super("Trash", "Root Trash commands");
        addSubCommand(new RoleplayCommands());
        addSubCommand(new ConfigCommands(trashRoleplayInit));
    }

}
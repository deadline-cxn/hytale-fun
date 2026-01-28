package commands;

import com.hypixel.hytale.server.core.command.system.basecommands.AbstractCommandCollection;
import functions.ListPlayers;
import functions.MyProfile;

public class RoleplayCommands extends AbstractCommandCollection {

    public RoleplayCommands() {
        super("Rp", "Base command for Trash Roleplay!");
        addSubCommand(new MyProfile("Profile", "Opens my roleplay profile to edit!"));
        addSubCommand(new ListPlayers("Census", "Opens a list of other roleplay profiles to view!"));
    }

}
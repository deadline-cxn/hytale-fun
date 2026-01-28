package com.example.plugin;

import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import commands.CommandCollection;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;

public class TrashRoleplayInit extends JavaPlugin {

    private final String version;

    public TrashRoleplayInit(@NonNullDecl JavaPluginInit init) {
        super(init);
        this.version = String.valueOf(init.getPluginManifest().getVersion());
    }

    public String getVersion() {
        return version;
    }

   @Override
    protected void setup() {
        super.setup();
        this.getCommandRegistry().registerCommand(
                new CommandCollection(this)
        );
   }
}

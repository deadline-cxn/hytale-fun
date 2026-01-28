package functions;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.basecommands.AbstractPlayerCommand;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import com.hypixel.hytale.server.core.util.EventTitleUtil;

import javax.annotation.Nonnull;

public class ListPlayers extends AbstractPlayerCommand {

    public ListPlayers(@Nonnull String name,
                       @Nonnull String description) {
        super(name, description);
    }

    @Override
    protected void execute(
            @Nonnull CommandContext commandContext,
            @Nonnull Store<EntityStore> store,
            @Nonnull Ref<EntityStore> ref,
            @Nonnull PlayerRef playerRef, // The player who ran the command.
            @Nonnull World world
    ) {
        EventTitleUtil.showEventTitleToPlayer(
                playerRef,
                Message.raw("This will open list of player profiles to view!"),
                Message.raw("You've run the Roleplay Census!"),
                true);
    }

}

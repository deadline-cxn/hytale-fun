package functions;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.basecommands.AbstractPlayerCommand;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import com.hypixel.hytale.server.core.util.EventTitleUtil;
import pages.RpProfileInteraction;

import javax.annotation.Nonnull;

public class MyProfile extends AbstractPlayerCommand {

    public MyProfile(@Nonnull String name,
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
        Player player = store.getComponent(ref, Player.getComponentType());
        RpProfileInteraction page = new RpProfileInteraction(playerRef);

        player.getPageManager().openCustomPage(ref, store, page);

        EventTitleUtil.showEventTitleToPlayer(
                playerRef,
                Message.raw("This will open a profile menu for you to customize!"),
                Message.raw("You've run the Roleplay Profile editor!"),
                true);
    }

}


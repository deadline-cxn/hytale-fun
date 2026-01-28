package pages;

import com.hypixel.hytale.codec.Codec;
import com.hypixel.hytale.codec.KeyedCodec;
import com.hypixel.hytale.codec.builder.BuilderCodec;
import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.protocol.packets.interface_.CustomPageLifetime;
import com.hypixel.hytale.protocol.packets.interface_.CustomUIEventBindingType;
import com.hypixel.hytale.protocol.packets.interface_.Page;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.entity.entities.player.pages.InteractiveCustomUIPage;
import com.hypixel.hytale.server.core.ui.builder.EventData;
import com.hypixel.hytale.server.core.ui.builder.UICommandBuilder;
import com.hypixel.hytale.server.core.ui.builder.UIEventBuilder;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;

import javax.annotation.Nonnull;

public class RpProfileInteraction extends InteractiveCustomUIPage<RpProfileInteraction.CharacterName> {

    public static class CharacterName {
        public String playerName;

        public static final BuilderCodec<CharacterName> CODEC =
                BuilderCodec.builder(CharacterName.class, CharacterName::new)
                        .append(
                                new KeyedCodec<>("@PlayerName", Codec.STRING),
                                (CharacterName obj, String val) -> obj.playerName = val,
                                (CharacterName obj) -> obj.playerName
                        )
                        .add()
                        .build();
    }

    public RpProfileInteraction(@Nonnull PlayerRef playerRef) {
        // Pass the CODEC to the parent class
        super(playerRef, CustomPageLifetime.CanDismissOrCloseThroughInteraction, CharacterName.CODEC);
    }

    @Override
    public void build(
            @Nonnull Ref<EntityStore> ref,
            @Nonnull UICommandBuilder cmd,
            @Nonnull UIEventBuilder evt,
            @Nonnull Store<EntityStore> store
    ) {
        // Load the UI file
        cmd.append("Pages/RpProfile.ui");

        // Bind the button click event
        // When #GreetButton is clicked:
        // - Read the value from #NameInput.Value
        // - Put it in "@PlayerName" (which maps to GreetEventData.playerName)
        evt.addEventBinding(
                CustomUIEventBindingType.Activating,
                "#GreetButton",
                new EventData().append("@PlayerName", "#NameInput.Value")
        );
    }

    @Override
    public void handleDataEvent(
            @Nonnull Ref<EntityStore> ref,
            @Nonnull Store<EntityStore> store,
            @Nonnull CharacterName data
    ) {
        // Get the player component
        Player player = store.getComponent(ref, Player.getComponentType());
        // Use the data from the form
        String name = data.playerName != null && !data.playerName.isEmpty() // != is "~=" from Roblox Lua. && is "and"
                ? data.playerName
                : "Stranger";

        // Send a greeting message
        playerRef.sendMessage(Message.raw("Hello, " + name + "!"));

        // Gather the data here and then send it to the server. Somehow.
        class ProfileData {
            String title;
            String name;
            String occupation;
            String backstory;
        }

        // Close the UI
        player.getPageManager().setPage(ref, store, Page.None);
    }

}
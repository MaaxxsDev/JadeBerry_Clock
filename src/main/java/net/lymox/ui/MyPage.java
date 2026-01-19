package net.lymox.ui;

import com.hypixel.hytale.codec.Codec;
import com.hypixel.hytale.codec.KeyedCodec;
import com.hypixel.hytale.codec.builder.BuilderCodec;
import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.protocol.packets.interface_.CustomPageLifetime;
import com.hypixel.hytale.protocol.packets.interface_.CustomUIEventBindingType;
import com.hypixel.hytale.server.core.entity.entities.player.pages.InteractiveCustomUIPage;
import com.hypixel.hytale.server.core.ui.builder.EventData;
import com.hypixel.hytale.server.core.ui.builder.UICommandBuilder;
import com.hypixel.hytale.server.core.ui.builder.UIEventBuilder;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import com.hypixel.hytale.server.core.util.NotificationUtil;
import com.hypixel.hytale.protocol.packets.interface_.NotificationStyle;
import com.hypixel.hytale.server.core.Message;
import net.lymox.plugin.TestPlugin;

import javax.annotation.Nonnull;

public class MyPage extends InteractiveCustomUIPage<MyPage.EventData> {

    // Path relative to Common/UI/Custom/
    public static final String LAYOUT = "Testing/MyPage.ui";

    private final PlayerRef playerRef;

    public MyPage(@Nonnull PlayerRef playerRef) {
        super(playerRef, CustomPageLifetime.CanDismiss, EventData.CODEC);
        this.playerRef = playerRef;
    }

    @Override
    public void build(
            @Nonnull Ref<EntityStore> ref,
            @Nonnull UICommandBuilder cmd,
            @Nonnull UIEventBuilder evt,
            @Nonnull Store<EntityStore> store
    ) {
        // Load the layout
        cmd.append(LAYOUT);

        // Bind button click event
        evt.addEventBinding(
                CustomUIEventBindingType.Activating,
                "#MyButton",
                new com.hypixel.hytale.server.core.ui.builder.EventData().append("Action", "click"),
                false
        );
    }

    @Override
    public void handleDataEvent(
            @Nonnull Ref<EntityStore> ref,
            @Nonnull Store<EntityStore> store,
            @Nonnull EventData data
    ) {
        if ("click".equals(data.action)) {
            NotificationUtil.sendNotification(
                    playerRef.getPacketHandler(),
                    Message.raw("DISCORD"),
                    Message.raw("Klicke hier um zum Discord zu kommen").link("https://discord.gg/kCDwnhbY"),
                    NotificationStyle.Success
            );
        }
    }

    // Event data class with codec
    public static class EventData {
        public static final BuilderCodec<EventData> CODEC = BuilderCodec.builder(
                        EventData.class, EventData::new
                )
                .append(new KeyedCodec<>("Action", Codec.STRING), (e, v) -> e.action = v, e -> e.action)
                .add()
                .build();

        private String action;

        public EventData() {}
    }
}

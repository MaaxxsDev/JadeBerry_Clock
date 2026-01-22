package net.jadeberry.ui;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.entity.entities.player.hud.CustomUIHud;
import com.hypixel.hytale.server.core.modules.time.WorldTimeResource;
import com.hypixel.hytale.server.core.ui.builder.UICommandBuilder;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.Universe;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;

import javax.annotation.Nonnull;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class Time extends CustomUIHud {

    private final PlayerRef playerRef;
    private static final DateTimeFormatter TIME_FMT = DateTimeFormatter.ofPattern("HH:mm");

    public Time(@Nonnull PlayerRef playerRef) {
        super(playerRef);
        this.playerRef = playerRef;
    }

    @Override
    protected void build(@Nonnull UICommandBuilder uiCommandBuilder) {
        uiCommandBuilder.append("Hud/Time.ui");
    }


    public void updateTime(){
        UICommandBuilder uiCommandBuilder = new UICommandBuilder();
        if(playerRef.getWorldUuid()==null){
            uiCommandBuilder.set("#Time.TextSpans", Message.raw("???"));
            update(false, uiCommandBuilder);
            return;
        }
        World world = Universe.get().getWorld(playerRef.getWorldUuid());

        uiCommandBuilder.set("#Time.TextSpans", Message.raw(readIngameTime()));
        update(false, uiCommandBuilder);
    }

    public String readIngameTime() {
        if (playerRef == null) {
            return "00:00";
        }

        Ref ref = playerRef.getReference();
        if (ref == null || !ref.isValid()) {
            return "00:00";
        }

        Store store = ref.getStore();
        if (store == null) {
            return "00:00";
        }

        WorldTimeResource wtr =
                (WorldTimeResource) store.getResource(WorldTimeResource.getResourceType());

        if (wtr == null) {
            return "00:00";
        }

        LocalDateTime gameTime = wtr.getGameDateTime();
        if (gameTime == null) {
            return "00:00";
        }

        return TIME_FMT.format(gameTime.toLocalTime());
    }
}

package net.jadeberry.ui;

import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.entity.entities.player.hud.CustomUIHud;
import com.hypixel.hytale.server.core.ui.builder.UICommandBuilder;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.Universe;

import javax.annotation.Nonnull;

public class Time extends CustomUIHud {

    private PlayerRef playerRef;

    public Time(@Nonnull PlayerRef playerRef) {
        super(playerRef);
    }

    @Override
    protected void build(@Nonnull UICommandBuilder uiCommandBuilder) {
        uiCommandBuilder.append("Hud/Time.ui");
        uiCommandBuilder.set("#OnlineCount.TextSpans", Message.raw("" + Universe.get().getPlayers().size()));
    }

    public void setPlayTime(String label){
        UICommandBuilder uiCommandBuilder = new UICommandBuilder();
        uiCommandBuilder.set("#OnlineSince.TextSpans", Message.raw(label));
        update(false, uiCommandBuilder);
    }

    public void updatePlayers(){
        UICommandBuilder uiCommandBuilder = new UICommandBuilder();
        uiCommandBuilder.set("#OnlineCount.TextSpans", Message.raw("" + Universe.get().getPlayers().size()));
        update(false, uiCommandBuilder);
    }
}

package net.jadeberry.events;

import com.hypixel.hytale.server.core.HytaleServer;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.event.events.player.PlayerConnectEvent;
import com.hypixel.hytale.server.core.modules.interaction.interaction.config.none.ChangeActiveSlotInteraction;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import net.jadeberry.plugin.ClockPlugin;
import net.jadeberry.ui.Time;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;


public class JoinEvent{

    public JoinEvent() {
        ClockPlugin.getInstance().getEventRegistry().register(PlayerConnectEvent.class, playerConnectEvent -> {
            PlayerRef playerRef = playerConnectEvent.getPlayerRef();

            Player player = playerConnectEvent.getPlayer();
            if(player.getHudManager().getCustomHud()==null){
                Time time = new Time(playerRef);
                player.getHudManager().setCustomHud(playerRef, time);
                ClockPlugin.clockMap.put(playerRef, time);
            }


        });

        ClockPlugin.getInstance().getEventRegistry().register(ChangeActiveSlotInteraction.class, iBaseEvent -> {
            iBaseEvent.
        })

    }




}

package net.lymox.events;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.event.EventBus;
import com.hypixel.hytale.server.core.HytaleServer;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.entity.entities.player.hud.HudManager;
import com.hypixel.hytale.server.core.event.events.player.PlayerChatEvent;
import com.hypixel.hytale.server.core.event.events.player.PlayerConnectEvent;
import com.hypixel.hytale.server.core.event.events.player.PlayerReadyEvent;
import com.hypixel.hytale.server.core.event.events.player.PlayerSetupConnectEvent;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import net.lymox.plugin.TestPlugin;
import net.lymox.ui.MyUi;

import java.awt.*;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;


public class JoinEvent{

    public JoinEvent() {
        TestPlugin.getInstance().getEventRegistry().register(PlayerConnectEvent.class, playerConnectEvent -> {
            PlayerRef playerRef = playerConnectEvent.getPlayerRef();
            playerRef.sendMessage(Message.raw("Willkommen auf Lymox.NET").color(Color.GREEN));

            TestPlugin.myUiMap.forEach((playerRef1, myUi) -> {
                myUi.updatePlayers();
            });

            Player player = playerConnectEvent.getPlayer();
            if(player.getHudManager().getCustomHud()==null){
                MyUi myUi = new MyUi(playerRef);
                player.getHudManager().setCustomHud(playerRef, myUi);
                playerRef.sendMessage(Message.raw("HUD shown"));

                TestPlugin.myUiMap.put(playerRef, myUi);
            }

            AtomicInteger integer = new AtomicInteger();

            ScheduledFuture<?> repeatingTask = HytaleServer.SCHEDULED_EXECUTOR.scheduleWithFixedDelay(
                    () -> {
                        integer.incrementAndGet();
                        if(TestPlugin.myUiMap.containsKey(playerRef)){
                            MyUi myUi = TestPlugin.myUiMap.get(playerRef);
                            int seconds = integer.get();
                            int minutes = 0;

                            while(seconds >= 60){
                                minutes++;
                                seconds-=60;
                            }

                            if(minutes == 0){
                                myUi.setPlayTime(seconds + "s");
                            }else {
                                myUi.setPlayTime(minutes+ "m " + ((seconds>0)?" "+ seconds+"s":""));
                            }

                        }
                    },
                    1, 1, TimeUnit.SECONDS
            );

        });

    }




}

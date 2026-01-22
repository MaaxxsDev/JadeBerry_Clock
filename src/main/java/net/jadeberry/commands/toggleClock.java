package net.jadeberry.commands;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.basecommands.AbstractPlayerCommand;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.entity.entities.player.hud.CustomUIHud;
import com.hypixel.hytale.server.core.ui.builder.UICommandBuilder;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import net.jadeberry.plugin.ClockPlugin;
import net.jadeberry.ui.Time;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;

import javax.annotation.Nonnull;
import java.util.concurrent.CompletableFuture;

public class toggleClock extends AbstractPlayerCommand {

    public toggleClock(){
        super("toggleClock", "Schalte die Anzeige für die Ingameuhrzeit an oder aus");
    }

    @Override
    protected boolean canGeneratePermission() {
        return false;
    }

    @Override
    protected void execute(@Nonnull CommandContext commandContext, @Nonnull Store<EntityStore> store, @Nonnull Ref<EntityStore> ref, @Nonnull PlayerRef playerRef, @Nonnull World world) {
        Player player = commandContext.senderAs(Player.class);

        player.getInventory().getacti

        if(!ClockPlugin.clockMap.containsKey(playerRef)){
            Time time = new Time(playerRef);
            player.getHudManager().setCustomHud(playerRef, time);
            ClockPlugin.clockMap.put(playerRef, time);
        }else {
            CompletableFuture.runAsync(new Runnable() {
                @Override
                public void run() {
                    ClockPlugin.clockMap.remove(playerRef);
                    player.getHudManager().setCustomHud(playerRef, new CustomUIHud(playerRef) {
                        @Override
                        protected void build(@NonNullDecl UICommandBuilder uiCommandBuilder) {

                        }
                    });
                }
            });
        }

    }
}

package net.jadeberry.plugin;

import com.hypixel.hytale.logger.HytaleLogger;
import com.hypixel.hytale.server.core.HytaleServer;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import net.jadeberry.commands.toggleClock;
import net.jadeberry.events.JoinEvent;
import net.jadeberry.ui.Time;

import javax.annotation.Nonnull;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/**
 * This class serves as the entrypoint for your plugin. Use the setup method to register into game registries or add
 * event listeners.
 */
public class ClockPlugin extends JavaPlugin {

    private static ClockPlugin instance;
    public static final HytaleLogger LOGGER = HytaleLogger.forEnclosingClass();
    public static Map<PlayerRef, Time> clockMap = new HashMap<>();

    public ClockPlugin(@Nonnull JavaPluginInit init) {
        super(init);
        LOGGER.atInfo().log("Das JadeBerry-Clock Plugin wird geladen");
    }

    @Override
    protected void setup() {
        instance = this;

        this.getCommandRegistry().registerCommand(new toggleClock());
        new JoinEvent();

        ScheduledFuture<?> repeatingTask = HytaleServer.SCHEDULED_EXECUTOR.scheduleWithFixedDelay(
                () -> {
                    CompletableFuture.runAsync(new Runnable() {
                        @Override
                        public void run() {
                            ClockPlugin.clockMap.forEach((playerRef1, time) -> {
                                time.updateTime();
                            });
                        }
                    });
                },
                0, 1, TimeUnit.SECONDS
        );

        LOGGER.atInfo().log("Das JadeBerry-Clock Plugin wurde galden");
    }

    public static ClockPlugin getInstance() {
        return instance;
    }
}
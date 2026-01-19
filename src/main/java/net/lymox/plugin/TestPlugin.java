package net.lymox.plugin;

import com.hypixel.hytale.logger.HytaleLogger;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import net.lymox.commands.TeamChat;
import net.lymox.commands.UiCommand;
import net.lymox.events.JoinEvent;
import net.lymox.ui.MyUi;

import javax.annotation.Nonnull;
import java.util.HashMap;
import java.util.Map;

/**
 * This class serves as the entrypoint for your plugin. Use the setup method to register into game registries or add
 * event listeners.
 */
public class TestPlugin extends JavaPlugin {

    private static TestPlugin instance;
    public static final HytaleLogger LOGGER = HytaleLogger.forEnclosingClass();
    public static Map<PlayerRef, MyUi> myUiMap = new HashMap<>();

    public TestPlugin(@Nonnull JavaPluginInit init) {
        super(init);
        LOGGER.atInfo().log("Das LymoxPlugin wurde geladen");
    }

    @Override
    protected void setup() {
        instance = this;
        LOGGER.atInfo().log("Lade das LymoxPlugin");
        this.getCommandRegistry().registerCommand(new TeamChat(this.getName(), this.getManifest().getVersion().toString()));
        this.getCommandRegistry().registerCommand(new UiCommand());

        new JoinEvent();
    }

    public static TestPlugin getInstance() {
        return instance;
    }
}
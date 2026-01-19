package net.lymox.commands;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.logger.backend.HytaleConsole;
import com.hypixel.hytale.protocol.GameMode;
import com.hypixel.hytale.server.core.HytaleServer;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.basecommands.CommandBase;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.permissions.HytalePermissions;
import com.hypixel.hytale.server.core.permissions.PermissionsModule;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.Universe;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import net.lymox.plugin.TestPlugin;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.awt.*;
import java.util.Set;

public class TeamChat extends CommandBase {
    private final String pluginName;
    private final String pluginVersion;

    private final String permission;

    public TeamChat(String pluginName, String pluginVersion) {
        super("tc", "TeamChat zur besseren Verständigung im Team");
        this.pluginName = pluginName;
        this.pluginVersion = pluginVersion;

        this.permission = "lymox.teamchat";

        this.requirePermission(permission);

        this.setAllowsExtraArguments(true);
    }

    @Override
    protected void executeSync(@Nonnull CommandContext commandContext) {
        StringBuilder message = new StringBuilder();
        String[] rawMessage = commandContext.getInputString().split(" ");
        for(int i = 1; i < rawMessage.length; i++){
            if(message.isEmpty()){
                message = new StringBuilder(rawMessage[i]);
            }else {
                message.append(" ").append(rawMessage[i]);
            }
        }
        if(commandContext.isPlayer()) {
            Player player = commandContext.senderAs(Player.class);
            sendTeamMessage(player, message.toString());
        }else {
            sendTeamMessage(message.toString());
        }
    }

    public void sendTeamMessage(Player player, String message){
        PermissionsModule permissionsModule = PermissionsModule.get();
        for (PlayerRef playerRef : Universe.get().getPlayers()) {
            if(permissionsModule.hasPermission(playerRef.getUuid(), permission)){
                playerRef.sendMessage(Message.join(Message.raw("[TEAMCHAT] ").color(Color.RED), Message.raw(player.getDisplayName() + " > " + message).color(Color.GRAY)));
                TestPlugin.LOGGER.getSubLogger("teamchat").atInfo().log(player.getDisplayName() + " > " + message);
            }
        }
    }

    public void sendTeamMessage(String message){
        PermissionsModule permissionsModule = PermissionsModule.get();
        for (PlayerRef playerRef : Universe.get().getPlayers()) {
            if(permissionsModule.hasPermission(playerRef.getUuid(), permission)){
                playerRef.sendMessage(Message.join(Message.raw("[TEAMCHAT] ").color(Color.RED),Message.raw("CONSOLE").color(Color.BLUE), Message.raw(" > " + message).color(Color.GRAY)));
                TestPlugin.LOGGER.getSubLogger("teamchat").atInfo().log( "CONSOLE > " + message);
            }
        }
    }

}

package net.jadeberry.events;


import com.hypixel.hytale.component.ArchetypeChunk;
import com.hypixel.hytale.component.CommandBuffer;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.component.query.Query;
import com.hypixel.hytale.component.system.EntityEventSystem;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.event.events.entity.LivingEntityInventoryChangeEvent;
import com.hypixel.hytale.server.core.inventory.Inventory;
import com.hypixel.hytale.server.core.inventory.ItemStack;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;

public class HotbarListener extends EntityEventSystem<EntityStore, LivingEntityInventoryChangeEvent> {

    public HotbarListener() {
        super(LivingEntityInventoryChangeEvent.class);
    }

    @Override
    public void handle(int index, ArchetypeChunk<EntityStore> archetypeChunk,
                       Store<EntityStore> store, CommandBuffer<EntityStore> commandBuffer,
                       LivingEntityInventoryChangeEvent event) {

        // Prüfe ob es ein Spieler ist
        if (!(event.getEntity() instanceof Player player)) {
            return;
        }

        Inventory inventory = player.getInventory();
        ItemStack itemInHand = inventory.getItemInHand();

        if (itemInHand != null && !itemInHand.isEmpty()) {
            String itemId = itemInHand.getItemId();

            if (itemId.equals("DiamondSword")) {
                // Zeige UI/HUD
                player.sendMessage(Message.raw("§aItem in der Hand: " + itemId));
            } else {
                // Kein spezielles Item
                // Verstecke UI/HUD
            }
        } else {
            // Kein Item in der Hand
            // Verstecke UI/HUD
        }
    }

    @Override
    public Query<EntityStore> getQuery() {
        // Query.any() bedeutet: verarbeite alle Entities
        return Query.any();
    }
}

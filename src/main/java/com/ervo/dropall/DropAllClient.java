
package com.ervo.dropall;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.SlotActionType;
import org.lwjgl.glfw.GLFW;

public class DropAllClient implements ClientModInitializer {

    private static KeyBinding dropKey;

    @Override
    public void onInitializeClient() {
        dropKey = new KeyBinding(
            "key.dropall.drop",
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_G,
            "category.dropall"
        );

        net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper
            .registerKeyBinding(dropKey);

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (dropKey.wasPressed()) {
                if (client.player == null || client.interactionManager == null)
                    return;

                if (!(client.currentScreen instanceof InventoryScreen))
                    return;

                int syncId = client.player.currentScreenHandler.syncId;

                for (int i = 0; i < client.player.currentScreenHandler.slots.size(); i++) {
                    ItemStack stack = client.player.currentScreenHandler
                        .getSlot(i).getStack();

                    if (!stack.isEmpty()) {
                        client.interactionManager.clickSlot(
                            syncId, i, 1,
                            SlotActionType.THROW,
                            client.player
                        );
                    }
                }
            }
        });
    }
}

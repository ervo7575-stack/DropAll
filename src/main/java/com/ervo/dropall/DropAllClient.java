
package com.ervo.dropall;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.MinecraftClient;
import net.minecraft.screen.slot.SlotActionType;

public class DropAllClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        ScreenEvents.AFTER_INIT.register((client, screen, width, height) -> {
            if (screen instanceof InventoryScreen) {
                ButtonWidget button = ButtonWidget.builder(
                    net.minecraft.text.Text.literal("HER ŞEYİ AT"),
                    btn -> {
                        if (client.player == null || client.interactionManager == null)
                            return;

                        int syncId = client.player.currentScreenHandler.syncId;
                        int size = client.player.currentScreenHandler.slots.size();

                        for (int i = size - 1; i >= 0; i--) {
                            if (!client.player.currentScreenHandler
                                    .getSlot(i).getStack().isEmpty()) {
                                client.interactionManager.clickSlot(
                                    syncId,
                                    i,
                                    1,
                                    SlotActionType.THROW,
                                    client.player
                                );
                            }
                        }
                    }
                ).dimensions(width - 105, height / 2 + 45, 100, 20).build();

                screen.addDrawableChild(button);
            }
        });
    }
}

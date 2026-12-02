package com.ervo.dropall;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;

public class DropAllClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        ScreenEvents.AFTER_INIT.register((client, screen, scaledWidth, scaledHeight) -> {
            if (screen instanceof InventoryScreen) {
                ButtonWidget button = new ButtonWidget(
                    scaledWidth / 2 - 45,
                    scaledHeight / 2 + 90,
                    90,
                    20,
                    Text.literal("HER ŞEYİ AT"),
                    btn -> {
                        if (client.player != null && client.interactionManager != null) {
                            for (int i = 9; i <= 44; i++) {
                                client.interactionManager.clickSlot(
                                    client.player.currentScreenHandler.syncId,
                                    i,
                                    1,
                                    SlotActionType.THROW,
                                    client.player
                                );
                            }
                        }
                    }
                );

                screen.addDrawableChild(button);
            }
        });
    }
}

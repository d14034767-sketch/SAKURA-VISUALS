package dev.sakura.visuals;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;

public class SakuraVisuals implements ClientModInitializer {

    private static KeyMapping openMenu;

    @Override
    public void onInitializeClient() {

        SakuraCrosshair.register();

        KeyMapping.Category category =
            KeyMapping.Category.register(
                Identifier.fromNamespaceAndPath(
                    "sakura_visuals", "main"
                )
            );

        openMenu = KeyBindingHelper.registerKeyBinding(
            new KeyMapping(
                "key.sakura_visuals.open_menu",
                InputConstants.Type.KEYSYM,
                InputConstants.KEY_B,
                category
            )
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            SakuraHands.tick();

            while (openMenu.consumeClick()) {
                if (client.player != null && client.screen == null) {
                    client.setScreen(new SakuraMenuScreen());
                }
            }
        });
    }
}

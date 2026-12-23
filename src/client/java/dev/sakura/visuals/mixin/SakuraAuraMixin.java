package dev.sakura.visuals.mixin;

import dev.sakura.visuals.SakuraAura;
import org.spongepowered.asm.mixin.Mixin;
import net.minecraft.client.renderer.ItemInHandRenderer;

@Mixin(ItemInHandRenderer.class)
public class SakuraAuraMixin {

    private static boolean isAuraEnabled() {
        return SakuraAura.enabled;
    }
}
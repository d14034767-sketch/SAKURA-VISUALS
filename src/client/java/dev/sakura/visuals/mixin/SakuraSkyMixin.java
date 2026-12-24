

package dev.sakura.visuals.mixin;

import dev.sakura.visuals.SakuraSky;
import dev.sakura.visuals.SakuraSkyRenderer;

import net.minecraft.client.renderer.SkyRenderer;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(SkyRenderer.class)
public class SakuraSkyMixin {

    @ModifyVariable(
        method = "renderSkyDisc(I)V",
        at = @At("HEAD"),
        argsOnly = true
    )
    private int sakura$changeSkyColor(int originalColor) {

        if (!SakuraSky.enabled
            || SakuraSky.NORMAL.equals(SakuraSky.getMode())) {
            return originalColor;
        }

        return SakuraSkyRenderer.getTopColor();
    }
}

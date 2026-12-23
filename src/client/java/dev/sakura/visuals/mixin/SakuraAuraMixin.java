package dev.sakura.visuals.mixin;

import dev.sakura.visuals.SakuraAura;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.LivingEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemInHandRenderer.class)
public class SakuraAuraMixin {

    @Unique
    private static boolean sakura$isAuraActive(ItemDisplayContext context) {
        if (!SakuraAura.enabled) {
            return false;
        }

        return context == ItemDisplayContext.FIRST_PERSON_RIGHT_HAND
            || context == ItemDisplayContext.FIRST_PERSON_LEFT_HAND;
    }

    @Inject(
        method = "renderItem",
        at = @At("HEAD")
    )
    private void sakura$beforeRender(
        LivingEntity entity,
        ItemStack stack,
        ItemDisplayContext context,
        PoseStack poseStack,
        SubmitNodeCollector collector,
        int light,
        CallbackInfo ci
    ) {
        if (!sakura$isAuraActive(context) || stack.isEmpty()) {
            return;
        }
    }
}
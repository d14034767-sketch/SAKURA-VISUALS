
package dev.sakura.visuals.mixin;

import dev.sakura.visuals.SakuraAura;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import com.mojang.blaze3d.vertex.PoseStack;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemInHandRenderer.class)
public class SakuraAuraMixin {

    @Unique
    private boolean sakura$active;

    @Inject(method = "renderItem", at = @At("HEAD"))
    private void sakura$start(
        LivingEntity entity,
        ItemStack stack,
        ItemDisplayContext context,
        PoseStack poseStack,
        SubmitNodeCollector collector,
        int light,
        CallbackInfo ci
    ) {
        boolean right = context == ItemDisplayContext.FIRST_PERSON_RIGHT_HAND;
        boolean left = context == ItemDisplayContext.FIRST_PERSON_LEFT_HAND;

        if (!SakuraAura.enabled || stack.isEmpty() || (!right && !left)) {
            sakura$active = false;
            return;
        }

        boolean mainIsRight = entity.getMainArm() == HumanoidArm.RIGHT;
        boolean isMainHand = right == mainIsRight;

        sakura$active = isMainHand
            ? SakuraAura.mainHand
            : SakuraAura.offHand;
    }

    @ModifyArg(
        method = "renderItem",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/renderer/item/ItemStackRenderState;submit(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;III)V"
        ),
        index = 4
    )
    private int sakura$outline(int original) {
        if (!sakura$active) {
            return original;
        }

        return SakuraAura.getColor();
    }

    @Inject(method = "renderItem", at = @At("RETURN"))
    private void sakura$finish(
        LivingEntity entity,
        ItemStack stack,
        ItemDisplayContext context,
        PoseStack poseStack,
        SubmitNodeCollector collector,
        int light,
        CallbackInfo ci
    ) {
        sakura$active = false;
    }
}

package dev.sakura.visuals.mixin;

import dev.sakura.visuals.SakuraHandConfig;
import dev.sakura.visuals.SakuraHands;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.world.InteractionHand;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.item.ItemStack;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;

@Mixin(ItemInHandRenderer.class)
public abstract class ItemInHandRendererMixin {

    @Inject(
        method = "renderArmWithItem",
        at = @At(
            value = "INVOKE",
            target = "Lcom/mojang/blaze3d/vertex/PoseStack;pushPose()V",
            shift = At.Shift.AFTER
        )
    )
    private void sakura$scaleHand(
        AbstractClientPlayer player,
        float partialTick,
        float pitch,
        InteractionHand hand,
        float swingProgress,
        ItemStack item,
        float equipProgress,
        PoseStack poseStack,
        SubmitNodeCollector collector,
        int packedLight,
        CallbackInfo ci
    ) {
        System.out.println("SAKURA HAND MIXIN WORKS!");

        float scale = hand == InteractionHand.MAIN_HAND
            ? SakuraHands.smoothMainScale
            : SakuraHands.smoothOffScale;

        poseStack.scale(0.1f, 0.1f, 0.1f);
    }
}

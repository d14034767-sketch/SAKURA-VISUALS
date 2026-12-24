
package dev.sakura.visuals.mixin;

import com.mojang.blaze3d.framegraph.FramePass;
import dev.sakura.visuals.SakuraSkyFlyerRenderer;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.LevelRenderer;
import com.mojang.blaze3d.framegraph.FrameGraphBuilder;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(LevelRenderer.class)
public class SakuraSkyFlyerMixin {

    @ModifyArg(
        method = "addSkyPass(Lcom/mojang/blaze3d/framegraph/FrameGraphBuilder;Lnet/minecraft/client/Camera;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V",
        at = @At(
            value = "INVOKE",
            target = "Lcom/mojang/blaze3d/framegraph/FramePass;executes(Ljava/lang/Runnable;)V"
        ),
        index = 0
    )
    private Runnable sakura$addFlyers(Runnable original) {
        return () -> {
            original.run();
            SakuraSkyFlyerRenderer.render();
        };
    }
}

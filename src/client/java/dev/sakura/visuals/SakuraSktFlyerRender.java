

package dev.sakura.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import com.mojang.blaze3d.vertex.Tesselator;
import org.joml.Quaternionf;

public class SakuraSkyFlyerRenderer {

    public static boolean isReady() {
        return SakuraSky.enabled
            && SakuraSky.NIGHT.equals(SakuraSky.getMode());
    }

    public static int getFlyerCount() {
        return SakuraSkyFlyers.FLYER_COUNT;
    }

    public static void render() {
        if (!isReady()) return;

        Minecraft mc = Minecraft.getInstance();
        Camera camera = mc.gameRenderer.getMainCamera();

        PoseStack pose = new PoseStack();
        pose.mulPose(camera.rotation());

        MultiBufferSource.BufferSource buffers =
            MultiBufferSource.immediate(
                Tesselator.getInstance().getBuilder()
            );

        VertexConsumer buffer = buffers.getBuffer(
            RenderTypes.entityTranslucent(SakuraSkyFlyers.TEXTURE)
        );

        long time = System.currentTimeMillis();

        for (int i = 0; i < getFlyerCount(); i++) {
            float x = SakuraSkyFlyers.getX(i);
            float y = 13.0f + SakuraSkyFlyers.getY(i);
            float size = SakuraSkyFlyers.getSize(i);

            pose.pushPose();
            pose.translate(x, y, -64.0);

            int color = SakuraSkyFlyers.getColor(i);
            int alpha = (int)(255 * SakuraSkyFlyers.getGlow(i));

            float r = ((color >> 16) & 255) / 255f;
            float g = ((color >> 8) & 255) / 255f;
            float b = (color & 255) / 255f;

            var matrix = pose.last();

            buffer.addVertex(matrix, -size, -size, 0)
                .setColor(r, g, b, alpha / 255f)
                .setUv(0, 1);

            buffer.addVertex(matrix, -size, size, 0)
                .setColor(r, g, b, alpha / 255f)
                .setUv(0, 0);

            buffer.addVertex(matrix, size, size, 0)
                .setColor(r, g, b, alpha / 255f)
                .setUv(1, 0);

            buffer.addVertex(matrix, size, -size, 0)
                .setColor(r, g, b, alpha / 255f)
                .setUv(1, 1);

            pose.popPose();
        }

        buffers.endBatch();
    }

    private SakuraSkyFlyerRenderer() {
    }
}


package dev.sakura.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.rendertype.RenderTypes;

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
            mc.renderBuffers().bufferSource();

        var renderType =
            RenderTypes.entityTranslucent(SakuraSkyFlyers.TEXTURE);

        VertexConsumer buffer = buffers.getBuffer(renderType);

        for (int i = 0; i < getFlyerCount(); i++) {
            float x = SakuraSkyFlyers.getX(i);
            float y = 13.0f + SakuraSkyFlyers.getY(i);
            float size = SakuraSkyFlyers.getSize(i);

            int color = SakuraSkyFlyers.getColor(i);
            int alpha = (int) (255 * SakuraSkyFlyers.getGlow(i));

            float r = ((color >> 16) & 255) / 255f;
            float g = ((color >> 8) & 255) / 255f;
            float b = (color & 255) / 255f;
            float a = alpha / 255f;

            pose.pushPose();
            pose.translate(x, y, -64.0);

            var matrix = pose.last();

            vertex(buffer, matrix, -size, -size, r, g, b, a, 0, 1);
            vertex(buffer, matrix, -size, size, r, g, b, a, 0, 0);
            vertex(buffer, matrix, size, size, r, g, b, a, 1, 0);
            vertex(buffer, matrix, size, -size, r, g, b, a, 1, 1);

            pose.popPose();
        }

        buffers.endBatch(renderType);
    }

    private static void vertex(
        VertexConsumer buffer,
        PoseStack.Pose matrix,
        float x,
        float y,
        float r,
        float g,
        float b,
        float a,
        float u,
        float v
    ) {
        buffer.addVertex(matrix, x, y, 0)
            .setColor(r, g, b, a)
            .setUv(u, v)
            .setOverlay(0)
            .setLight(LightTexture.FULL_BRIGHT)
            .setNormal(matrix, 0, 0, 1);
    }

    private SakuraSkyFlyerRenderer() {
    }
}

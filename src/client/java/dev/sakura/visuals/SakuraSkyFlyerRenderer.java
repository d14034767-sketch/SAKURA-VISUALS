
package dev.sakura.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.rendertype.RenderTypes;

public class SakuraSkyFlyerRenderer {

    private static final int TRAIL_SEGMENTS = 14;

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

            // Изогнутый хвост
            for (int s = TRAIL_SEGMENTS; s >= 1; s--) {
                float x = SakuraSkyFlyers.getTrailX(i, s);
                float y = 13.0f + SakuraSkyFlyers.getTrailY(i, s);

                float progress = 1.0f - s / (float) TRAIL_SEGMENTS;
                float alpha = progress * 0.65f;
                float size = 0.025f + progress * 0.035f;

                drawQuad(
                    buffer,
                    pose,
                    x,
                    y,
                    size,
                    1.0f,
                    1.0f,
                    1.0f,
                    alpha
                );
            }

            // Яркая летящая точка
            drawQuad(
                buffer,
                pose,
                SakuraSkyFlyers.getX(i),
                13.0f + SakuraSkyFlyers.getY(i),
                SakuraSkyFlyers.getSize(i),
                1.0f,
                1.0f,
                1.0f,
                1.0f
            );
        }

        buffers.endBatch(renderType);
    }

    private static void drawQuad(
        VertexConsumer buffer,
        PoseStack pose,
        float x,
        float y,
        float size,
        float r,
        float g,
        float b,
        float a
    ) {
        pose.pushPose();
        pose.translate(x, y, -64.0f);

        var matrix = pose.last();

        vertex(buffer, matrix, -size, -size, r, g, b, a, 0, 1);
        vertex(buffer, matrix, -size, size, r, g, b, a, 0, 0);
        vertex(buffer, matrix, size, size, r, g, b, a, 1, 0);
        vertex(buffer, matrix, size, -size, r, g, b, a, 1, 1);

        pose.popPose();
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

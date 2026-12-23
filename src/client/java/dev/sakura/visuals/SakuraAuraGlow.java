
package dev.sakura.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderTypes;

public class SakuraAuraGlow {

    private static final float[][] EDGES = {
        {-1,-1,-1, 1,-1,-1},
        {1,-1,-1, 1,1,-1},
        {1,1,-1, -1,1,-1},
        {-1,1,-1, -1,-1,-1},

        {-1,-1,1, 1,-1,1},
        {1,-1,1, 1,1,1},
        {1,1,1, -1,1,1},
        {-1,1,1, -1,-1,1},

        {-1,-1,-1, -1,-1,1},
        {1,-1,-1, 1,-1,1},
        {1,1,-1, 1,1,1},
        {-1,1,-1, -1,1,1}
    };

    public static void submit(
        PoseStack poseStack,
        SubmitNodeCollector collector
    ) {
        if (!SakuraAura.enabled || !SakuraAura.glow) return;

        int r = SakuraAura.red;
        int g = SakuraAura.green;
        int b = SakuraAura.blue;

        float size = SakuraAura.size;
        float strength = SakuraAura.glowStrength;
        float alpha = SakuraAura.alpha;

        collector.submitCustomGeometry(
            poseStack,
            RenderTypes.linesTranslucent(),
            (pose, vertex) -> {
                drawLayer(vertex, pose, size, r, g, b,
                    (int)(18 * strength * alpha), 7.0f);

                drawLayer(vertex, pose, size, r, g, b,
                    (int)(35 * strength * alpha), 4.0f);

                drawLayer(vertex, pose, size, r, g, b,
                    (int)(100 * strength * alpha), 1.8f);
            }
        );
    }

    private static void drawLayer(
        VertexConsumer vertex,
        PoseStack.Pose pose,
        float size,
        int r, int g, int b,
        int alpha,
        float width
    ) {
        float x = 0.32f * size;
        float y = 0.42f * size;
        float z = 0.20f * size;

        vertex.setLineWidth(width);

        for (float[] edge : EDGES) {
            vertex.addVertex(pose,
                edge[0] * x, edge[1] * y, edge[2] * z
            ).setColor(r, g, b, alpha);

            vertex.addVertex(pose,
                edge[3] * x, edge[4] * y, edge[5] * z
            ).setColor(r, g, b, alpha);
        }
    }
}

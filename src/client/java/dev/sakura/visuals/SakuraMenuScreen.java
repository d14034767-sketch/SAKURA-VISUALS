package dev.sakura.visuals;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class SakuraMenuScreen extends Screen {

    private String selected = "Главная";

    public SakuraMenuScreen() {
        super(Component.literal("SAKURA VISUALS"));
    }

    @Override
    protected void init() {
        int left = (width - 320) / 2;
        int top = (height - 230) / 2;

        String[] tabs = {
            "Главная",
            "Прицел",
            "Небо",
            "Рука",
            "Предметы",
            "Хотбар"
        };

        for (int i = 0; i < tabs.length; i++) {
            String tab = tabs[i];

            addRenderableWidget(
                Button.builder(
                    Component.literal(tab),
                    button -> selected = tab
                )
                .bounds(left + 15, top + 45 + i * 27, 105, 22)
                .build()
            );
        }

        addRenderableWidget(
            Button.builder(
                Component.literal("ЗАКРЫТЬ"),
                button -> minecraft.setScreen(null)
            )
            .bounds(left + 215, top + 190, 90, 22)
            .build()
        );
    }

    @Override
    public void render(
        GuiGraphics graphics,
        int mouseX,
        int mouseY,
        float partialTick
    ) {
        graphics.fill(
            0, 0, width, height,
            0x99000000
        );

        int left = (width - 320) / 2;
        int top = (height - 230) / 2;

        graphics.fill(
            left - 2, top - 2,
            left + 322, top + 232,
            0xFFFF69B4
        );

        graphics.fill(
            left, top,
            left + 320, top + 230,
            0xFF17131D
        );

        graphics.fill(
            left, top,
            left + 320, top + 35,
            0xFF30202F
        );

        graphics.drawCenteredString(
            font,
            "SAKURA VISUALS",
            width / 2,
            top + 12,
            0xFFFF80B9
        );

        graphics.drawString(
            font,
            selected,
            left + 145,
            top + 60,
            0xFFFF80B9
        );

        graphics.drawString(
            font,
            "Добро пожаловать!",
            left + 145,
            top + 90,
            0xFFFFFFFF
        );

        super.render(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}

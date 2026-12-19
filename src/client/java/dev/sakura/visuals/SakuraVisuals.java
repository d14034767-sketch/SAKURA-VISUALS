lder(
                                Component.literal(section),
                                button -> selectedSection = section
                        )
                        .bounds(
                                left + 15,
                                top + 48 + i * 27,
                                105,
                                22
                        )
                        .build()
                );
            }

            this.addRenderableWidget(
                    Button.builder(
                            Component.literal("ЗАКРЫТЬ"),
                            button -> Minecraft.getInstance().setScreen(null)
                    )
                    .bounds(
                            left + 220,
                            top + 195,
                            85,
                            22
                    )
                    .build()
            );
        }

        @Override
        public void renderBackground(
                GuiGraphics graphics,
                int mouseX,
                int mouseY,
                float partialTick
        ) {
            this.applyBlur(graphics);

            graphics.fill(
                    0, 0,
                    this.width, this.height,
                    0x66000000
            );
        }

        @Override
        public void render(
                GuiGraphics graphics,
                int mouseX,
                int mouseY,
                float partialTick
        ) {

            this.renderBackground(
                    graphics,
                    mouseX,
                    mouseY,
                    partialTick
            );

            int left = (this.width - 320) / 2;
            int top = (this.height - 230) / 2;

            // Pink border
            graphics.fill(
                    left - 2, top - 2,
                    left + 322, top + 232,
                    0xFFFF69B4
            );

            // Main panel
            graphics.fill(
                    left, top,
                    left + 320, top + 230,
                    0xFF17131D
            );

            // Header
            graphics.fill(
                    left, top,
                    left + 320, top + 35,
                    0xFF30202F
            );

            graphics.drawCenteredString(
                    this.font,
                    "SAKURA VISUALS",
                    this.width / 2,
                    top + 12,
                    0xFFFF80B9
            );

            // Selected section
            graphics.drawString(
                    this.font,
                    selectedSection,
                    left + 140,
                    top + 57,
                    0xFFFF80B9
            );

            graphics.fill(
                    left + 135,
                    top + 77,
                    left + 300,
                    top + 78,
                    0xFFFF69B4
            );

            graphics.drawString(
                    this.font,
                    "Раздел выбран:",
                    left + 140,
                    top + 95,
                    0xFFFFFFFF
            );

            graphics.drawString(
                    this.font,
                    selectedSection,
                    left + 140,
                    top + 110,
                    0xFFFFB5D6
            );

            graphics.drawString(
                    this.font,
                    "Настройки появятся здесь.",
                    left + 140,
                    top + 145,
                    0xFFAAAAAA
            );

            super.render(
                    graphics,
                    mouseX,
                    mouseY,
                    partialTick
            );
        }

        @Override
        public boolean shouldPause() {
            return false;
        }
    }
}

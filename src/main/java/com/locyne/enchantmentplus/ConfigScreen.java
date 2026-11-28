package com.locyne.enchantmentplus;

import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.MultiLineEditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class ConfigScreen extends Screen {
    private final Screen parent;
    private MultiLineEditBox editor;
    private Component status = Component.empty();

    public ConfigScreen(Screen parent) {
        super(Component.translatable("enchantmentplus.config.title"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int boxWidth = this.width - 40;
        int boxHeight = this.height - 120;
        this.editor = MultiLineEditBox.builder()
                .setX(20)
                .setY(30)
                .setPlaceholder(Component.translatable("enchantmentplus.config.placeholder"))
                .setShowBackground(true)
                .build(this.font, boxWidth, boxHeight, Component.empty());
        this.editor.setValue(EnchantmentPlusConfig.currentJson());
        this.addRenderableWidget(this.editor);

        int y = this.height - 70;
        this.addRenderableWidget(Button.builder(Component.translatable("enchantmentplus.config.save"), b -> {
            String error = EnchantmentPlusConfig.applyJson(this.editor.getValue());
            if (error == null) {
                this.status = Component.translatable("enchantmentplus.config.saved").withStyle(ChatFormatting.GREEN);
                this.minecraft.setScreenAndShow(this.parent);
            } else {
                this.status = Component.literal(error).withStyle(ChatFormatting.RED);
            }
        }).bounds(this.width / 2 - 160, y, 100, 20).build());

        this.addRenderableWidget(Button.builder(Component.translatable("enchantmentplus.config.reset"), b -> {
            this.editor.setValue(EnchantmentPlusConfig.defaultsJson());
            this.status = Component.translatable("enchantmentplus.config.reset_done").withStyle(ChatFormatting.YELLOW);
        }).bounds(this.width / 2 - 50, y, 100, 20).build());

        this.addRenderableWidget(Button.builder(Component.translatable("enchantmentplus.config.cancel"), b ->
                this.minecraft.setScreenAndShow(this.parent)).bounds(this.width / 2 + 60, y, 100, 20).build());
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        graphics.fill(0, 0, this.width, this.height, 0x99000000);
        super.extractRenderState(graphics, mouseX, mouseY, partialTick);
        graphics.centeredText(this.font, this.title, this.width / 2, 12, 0xFFFFFF);
        if (!this.status.getString().isEmpty()) {
            graphics.text(this.font, this.status, 20, this.height - 96, 0xFFFFFF);
        }
    }

    @Override
    public void onClose() {
        this.minecraft.setScreenAndShow(this.parent);
    }
}

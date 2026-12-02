package com.shaolian.client;

import com.shaolian.menu.UpgradeTableMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class UpgradeTableScreen extends AbstractContainerScreen<UpgradeTableMenu> {

    public UpgradeTableScreen(UpgradeTableMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
        this.imageWidth = 176;
        this.imageHeight = 166;
        this.inventoryLabelY = this.imageHeight - 94;
    }

    @Override
    protected void init() {
        super.init();
        this.addRenderableWidget(Button.builder(Component.translatable("button.shaolian.upgrade_left"), b ->
                        this.minecraft.gameMode.handleInventoryButtonClick(this.menu.containerId, 0))
                .bounds(this.leftPos + 86, this.topPos + 16, 40, 18).build());
        this.addRenderableWidget(Button.builder(Component.translatable("button.shaolian.upgrade_right"), b ->
                        this.minecraft.gameMode.handleInventoryButtonClick(this.menu.containerId, 1))
                .bounds(this.leftPos + 128, this.topPos + 16, 40, 18).build());
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        int x = this.leftPos;
        int y = this.topPos;
        graphics.fill(x, y, x + this.imageWidth, y + this.imageHeight, 0xFF1E1B26);
        graphics.fill(x + 1, y + 1, x + this.imageWidth - 1, y + this.imageHeight - 1, 0xFF2B2636);
        for (var slot : this.menu.slots) {
            graphics.fill(x + slot.x - 1, y + slot.y - 1, x + slot.x + 17, y + slot.y + 17, 0xFF14121A);
        }
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(graphics, mouseX, mouseY, partialTick);
        super.render(graphics, mouseX, mouseY, partialTick);
        graphics.drawString(this.font, Component.translatable("text.shaolian.upgrade_hint"), this.leftPos + 8, this.topPos + 62, 0xC8B8E0, false);
        this.renderTooltip(graphics, mouseX, mouseY);
    }
}

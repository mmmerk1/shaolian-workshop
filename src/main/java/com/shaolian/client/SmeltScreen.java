package com.shaolian.client;

import com.shaolian.menu.SmeltMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class SmeltScreen extends AbstractContainerScreen<SmeltMenu> {

    public SmeltScreen(SmeltMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
        this.imageWidth = 176;
        this.imageHeight = 166;
        this.inventoryLabelY = this.imageHeight - 94;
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

        int barX = x + 150;
        int barTop = y + 17;
        int barHeight = 52;
        graphics.fill(barX, barTop, barX + 10, barTop + barHeight, 0xFF14121A);
        int energy = this.menu.getEnergy() * barHeight / this.menu.getEnergyCapacity();
        graphics.fill(barX, barTop + barHeight - energy, barX + 5, barTop + barHeight, 0xFFB06BE0);

        int fluid = this.menu.getFluid() * barHeight / this.menu.getFluidCapacity();
        graphics.fill(barX + 5, barTop + barHeight - fluid, barX + 10, barTop + barHeight, 0xFF5AC8FA);

        int progressWidth = this.menu.getProgress() * 24 / 200;
        graphics.fill(x + 79, y + 35, x + 79 + progressWidth, y + 39, 0xFFB06BE0);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(graphics, mouseX, mouseY, partialTick);
        super.render(graphics, mouseX, mouseY, partialTick);
        graphics.drawString(this.font, "能量 " + this.menu.getEnergy() + "/" + this.menu.getEnergyCapacity(), this.leftPos + 8, this.topPos + 6, 0xE0C8FF, false);
        graphics.drawString(this.font, "液体 " + this.menu.getFluid() + "mB", this.leftPos + 8, this.topPos + 16, 0x9AD8FF, false);
        this.renderTooltip(graphics, mouseX, mouseY);
    }
}

package com.shaolian.menu;

import com.shaolian.registry.ModItems;
import com.shaolian.registry.ModMenus;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class UpgradeTableMenu extends AbstractContainerMenu {
    private final Container container;

    public UpgradeTableMenu(int id, Inventory inventory, Container container) {
        super(ModMenus.UPGRADE.get(), id);
        this.container = container;

        this.addSlot(new Slot(container, 0, 26, 35));
        this.addSlot(new Slot(container, 1, 62, 35));
        this.addSlot(new Slot(container, 2, 134, 35) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return false;
            }
        });

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                this.addSlot(new Slot(inventory, col + row * 9 + 9, 8 + col * 18, 84 + row * 18));
            }
        }
        for (int col = 0; col < 9; col++) {
            this.addSlot(new Slot(inventory, col, 8 + col * 18, 142));
        }
    }

    public static UpgradeTableMenu empty(int id, Inventory inventory) {
        return new UpgradeTableMenu(id, inventory, new SimpleContainer(3));
    }

    @Override
    public void clicked(int slotId, int button, net.minecraft.world.inventory.ClickType clickType, Player player) {
        super.clicked(slotId, button, clickType, player);
    }

    @Override
    public boolean clickMenuButton(Player player, int id) {
        if (id != 0 && id != 1) {
            return false;
        }
        ItemStack template = container.getItem(0);
        ItemStack tube = container.getItem(1);
        if (template.isEmpty() || !template.is(ModItems.UPGRADE_TEMPLATE.get())) {
            return false;
        }
        if (tube.isEmpty() || !tube.is(ModItems.ENERGY_TUBE.get())) {
            return false;
        }
        if (!container.getItem(2).isEmpty()) {
            return false;
        }
        template.shrink(1);
        tube.shrink(1);
        ItemStack result = new ItemStack(id == 0 ? ModItems.ENERGY_TUBE_LEFT.get() : ModItems.ENERGY_TUBE_RIGHT.get());
        container.setItem(2, result);
        container.setChanged();
        return true;
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        ItemStack result = ItemStack.EMPTY;
        Slot slot = this.slots.get(index);
        if (slot != null && slot.hasItem()) {
            ItemStack stack = slot.getItem();
            result = stack.copy();
            if (index < 3) {
                if (!this.moveItemStackTo(stack, 3, this.slots.size(), true)) {
                    return ItemStack.EMPTY;
                }
            } else if (!this.moveItemStackTo(stack, 0, 2, false)) {
                return ItemStack.EMPTY;
            }
            if (stack.isEmpty()) {
                slot.setByPlayer(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }
        }
        return result;
    }

    @Override
    public boolean stillValid(Player player) {
        return container.stillValid(player);
    }
}

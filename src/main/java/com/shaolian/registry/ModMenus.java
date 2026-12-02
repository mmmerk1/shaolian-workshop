package com.shaolian.registry;

import com.shaolian.ShaolianMod;
import com.shaolian.blockentity.SmeltBlockEntity;
import com.shaolian.menu.SmeltMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModMenus {
    public static final DeferredRegister<MenuType<?>> MENUS =
            DeferredRegister.create(Registries.MENU, ShaolianMod.MOD_ID);

    public static final DeferredHolder<MenuType<?>, MenuType<SmeltMenu>> SMELT = MENUS.register("smelt",
            () -> IMenuTypeExtension.create((id, inventory, buf) -> {
                BlockPos pos = buf.readBlockPos();
                if (inventory.player.level().getBlockEntity(pos) instanceof SmeltBlockEntity be) {
                    return new SmeltMenu(id, inventory, be, be.getData());
                }
                return SmeltMenu.empty(id, inventory);
            }));

    public static final DeferredHolder<MenuType<?>, MenuType<com.shaolian.menu.UpgradeTableMenu>> UPGRADE = MENUS.register("upgrade",
            () -> IMenuTypeExtension.create((id, inventory, buf) -> {
                BlockPos pos = buf.readBlockPos();
                if (inventory.player.level().getBlockEntity(pos) instanceof com.shaolian.blockentity.UpgradeTableBlockEntity be) {
                    return new com.shaolian.menu.UpgradeTableMenu(id, inventory, be);
                }
                return com.shaolian.menu.UpgradeTableMenu.empty(id, inventory);
            }));

    public static void register(IEventBus bus) {
        MENUS.register(bus);
    }
}

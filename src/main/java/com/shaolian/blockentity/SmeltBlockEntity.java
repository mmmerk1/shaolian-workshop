package com.shaolian.blockentity;

import com.shaolian.menu.SmeltMenu;
import com.shaolian.registry.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.Container;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.templates.FluidTank;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import net.minecraft.core.NonNullList;

public class SmeltBlockEntity extends BlockEntity implements Container, MenuProvider {
    public static final int SMELT_TIME = 200;
    public static final int FLUID_PER_ITEM = 250;
    public static final int TANK_CAPACITY = 8000;

    private final NonNullList<ItemStack> items = NonNullList.withSize(3, ItemStack.EMPTY);
    public final FluidTank tank = new FluidTank(TANK_CAPACITY);

    private int progress;
    private int fuelTicks;
    private int energyStored;
    private int leftUpgrades;
    private int rightUpgrades;

    private final ContainerData data = new ContainerData() {
        @Override
        public int get(int index) {
            return switch (index) {
                case 0 -> energyStored;
                case 1 -> energyCapacity();
                case 2 -> tank.getFluidAmount();
                case 3 -> progress;
                case 4 -> tank.getCapacity();
                default -> 0;
            };
        }

        @Override
        public void set(int index, int value) {
            if (index == 0) {
                energyStored = value;
            }
        }

        @Override
        public int getCount() {
            return 5;
        }
    };

    public SmeltBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.SMELT_BLOCK.get(), pos, state);
    }

    public static void tick(Level level, BlockPos pos, BlockState state, SmeltBlockEntity be) {
        if (level.isClientSide) {
            return;
        }
        boolean changed = false;

        if (be.fuelTicks <= 0) {
            ItemStack fuel = be.items.get(1);
            int burn = burnTime(fuel);
            if (burn > 0) {
                be.fuelTicks = burn;
                if (fuel.is(Items.LAVA_BUCKET)) {
                    be.items.set(1, new ItemStack(Items.BUCKET));
                } else {
                    fuel.shrink(1);
                }
                changed = true;
            }
        }

        boolean canSmelt = be.fuelTicks > 0
                && !be.items.get(0).isEmpty()
                && be.tank.getFluidAmount() + FLUID_PER_ITEM <= be.tank.getCapacity()
                && be.energyStored < be.energyCapacity();

        if (canSmelt) {
            be.fuelTicks--;
            be.progress++;
            if (be.progress >= SMELT_TIME) {
                be.progress = 0;
                be.items.get(0).shrink(1);
                be.tank.fill(new FluidStack(com.shaolian.registry.ModFluids.SMELT_FLUID.get(), FLUID_PER_ITEM), IFluidHandler.FluidAction.EXECUTE);
                be.energyStored = Math.min(be.energyCapacity(), be.energyStored + 200);
            }
            changed = true;
        } else if (be.progress > 0) {
            be.progress = 0;
            changed = true;
        }

        if (changed) {
            be.setChanged();
            level.sendBlockUpdated(pos, state, state, 3);
        }
    }

    private static int burnTime(ItemStack stack) {
        if (stack.is(Items.COAL) || stack.is(Items.CHARCOAL)) {
            return 1600;
        }
        if (stack.is(Items.BLAZE_POWDER)) {
            return 2400;
        }
        if (stack.is(Items.LAVA_BUCKET)) {
            return 20000;
        }
        return 0;
    }

    public ContainerData getData() {
        return data;
    }

    public int getEnergyStored() {
        return energyStored;
    }

    public int energyCapacity() {
        return 10000 + leftUpgrades * 5000 + rightUpgrades * 5000;
    }

    public int getEnergyCapacity() {
        return energyCapacity();
    }

    public boolean installUpgrade(boolean left, int max) {
        if (left) {
            if (leftUpgrades >= max) {
                return false;
            }
            leftUpgrades++;
        } else {
            if (rightUpgrades >= max) {
                return false;
            }
            rightUpgrades++;
        }
        setChanged();
        return true;
    }

    public ItemStack removeUpgrade() {
        if (rightUpgrades > 0) {
            rightUpgrades--;
            setChanged();
            return new ItemStack(com.shaolian.registry.ModItems.ENERGY_TUBE_RIGHT.get());
        }
        if (leftUpgrades > 0) {
            leftUpgrades--;
            setChanged();
            return new ItemStack(com.shaolian.registry.ModItems.ENERGY_TUBE_LEFT.get());
        }
        return ItemStack.EMPTY;
    }

    // ---- Container ----

    @Override
    public int getContainerSize() {
        return items.size();
    }

    @Override
    public boolean isEmpty() {
        for (ItemStack stack : items) {
            if (!stack.isEmpty()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public ItemStack getItem(int slot) {
        return items.get(slot);
    }

    @Override
    public ItemStack removeItem(int slot, int amount) {
        ItemStack stack = net.minecraft.world.ContainerHelper.removeItem(items, slot, amount);
        if (!stack.isEmpty()) {
            setChanged();
        }
        return stack;
    }

    @Override
    public ItemStack removeItemNoUpdate(int slot) {
        return net.minecraft.world.ContainerHelper.takeItem(items, slot);
    }

    @Override
    public void setItem(int slot, ItemStack stack) {
        items.set(slot, stack);
        setChanged();
    }

    @Override
    public boolean stillValid(Player player) {
        return true;
    }

    @Override
    public void clearContent() {
        java.util.Collections.fill(items, ItemStack.EMPTY);
    }

    @Override
    public boolean canPlaceItem(int slot, ItemStack stack) {
        return slot == 1 ? burnTime(stack) > 0 : slot == 0;
    }

    // ---- NBT ----

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        net.minecraft.world.ContainerHelper.saveAllItems(tag, items, registries);
        tag.put("Tank", tank.writeToNBT(registries, new CompoundTag()));
        tag.putInt("Progress", progress);
        tag.putInt("Fuel", fuelTicks);
        tag.putInt("Energy", energyStored);
        tag.putInt("LeftUpgrades", leftUpgrades);
        tag.putInt("RightUpgrades", rightUpgrades);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        net.minecraft.world.ContainerHelper.loadAllItems(tag, items, registries);
        tank.readFromNBT(registries, tag.getCompound("Tank"));
        progress = tag.getInt("Progress");
        fuelTicks = tag.getInt("Fuel");
        energyStored = tag.getInt("Energy");
        leftUpgrades = tag.getInt("LeftUpgrades");
        rightUpgrades = tag.getInt("RightUpgrades");
    }

    // ---- MenuProvider ----

    @Override
    public Component getDisplayName() {
        return Component.translatable("container.shaolian.smelt");
    }

    @Override
    public AbstractContainerMenu createMenu(int id, Inventory inventory, Player player) {
        return new SmeltMenu(id, inventory, this, getData());
    }
}

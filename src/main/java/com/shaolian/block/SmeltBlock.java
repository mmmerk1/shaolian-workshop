package com.shaolian.block;

import com.shaolian.blockentity.SmeltBlockEntity;
import com.shaolian.logic.MultiblockPattern;
import com.shaolian.menu.SmeltMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

public class SmeltBlock extends BaseEntityBlock {

    public SmeltBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected com.mojang.serialization.MapCodec<? extends BaseEntityBlock> codec() {
        return simpleCodec(SmeltBlock::new);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new SmeltBlockEntity(pos, state);
    }

    @Override
    protected RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    @Override
    public <T extends BlockEntity> net.minecraft.world.level.block.entity.BlockEntityTicker<T> getTicker(Level level, BlockState state, net.minecraft.world.level.block.entity.BlockEntityType<T> type) {
        return level.isClientSide ? null : createTickerHelper(type, com.shaolian.registry.ModBlockEntities.SMELT_BLOCK.get(), com.shaolian.blockentity.SmeltBlockEntity::tick);
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        boolean left = stack.is(com.shaolian.registry.ModItems.ENERGY_TUBE_LEFT.get());
        boolean right = stack.is(com.shaolian.registry.ModItems.ENERGY_TUBE_RIGHT.get());
        if (!left && !right) {
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }
        if (level.isClientSide) {
            return ItemInteractionResult.SUCCESS;
        }
        if (MultiblockPattern.findAnchor(level, pos) == null) {
            player.displayClientMessage(Component.translatable("message.shaolian.not_formed"), true);
            return ItemInteractionResult.CONSUME;
        }
        if (level.getBlockEntity(pos) instanceof com.shaolian.blockentity.SmeltBlockEntity be) {
            if (be.installUpgrade(left, 4)) {
                if (!player.isCreative()) {
                    stack.shrink(1);
                }
                player.displayClientMessage(Component.translatable("message.shaolian.upgrade_installed"), true);
            } else {
                player.displayClientMessage(Component.translatable("message.shaolian.upgrade_full"), true);
            }
        }
        return ItemInteractionResult.CONSUME;
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (level.isClientSide) {
            return InteractionResult.SUCCESS;
        }
        if (player.isShiftKeyDown() && player.getMainHandItem().isEmpty()
                && level.getBlockEntity(pos) instanceof com.shaolian.blockentity.SmeltBlockEntity upgraded) {
            net.minecraft.world.item.ItemStack removed = upgraded.removeUpgrade();
            if (!removed.isEmpty()) {
                if (!player.getInventory().add(removed)) {
                    player.drop(removed, false);
                }
                return InteractionResult.CONSUME;
            }
        }
        if (MultiblockPattern.findAnchor(level, pos) == null) {
            player.displayClientMessage(Component.translatable("message.shaolian.not_formed"), true);
            return InteractionResult.CONSUME;
        }
        if (player instanceof ServerPlayer serverPlayer && level.getBlockEntity(pos) instanceof SmeltBlockEntity be) {
            serverPlayer.openMenu(new net.minecraft.world.SimpleMenuProvider(
                    (id, inv, p) -> new SmeltMenu(id, inv, be, be.getData()),
                    Component.translatable("container.shaolian.smelt")), pos);
        }
        return InteractionResult.CONSUME;
    }
}

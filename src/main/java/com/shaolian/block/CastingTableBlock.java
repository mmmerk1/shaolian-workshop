package com.shaolian.block;

import com.shaolian.blockentity.CastingTableBlockEntity;
import com.shaolian.item.CastItem;
import com.shaolian.item.CastTemplateItem;
import com.shaolian.registry.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

import java.util.List;

public class CastingTableBlock extends BaseEntityBlock {

    public CastingTableBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected com.mojang.serialization.MapCodec<? extends BaseEntityBlock> codec() {
        return simpleCodec(CastingTableBlock::new);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new CastingTableBlockEntity(pos, state);
    }

    @Override
    protected RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        if (!(level.getBlockEntity(pos) instanceof CastingTableBlockEntity be)) {
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }
        if (level.isClientSide) {
            return ItemInteractionResult.SUCCESS;
        }

        if (stack.getItem() instanceof CastTemplateItem template) {
            if (!be.getTemplate().isEmpty()) {
                player.displayClientMessage(Component.translatable("message.shaolian.casting.busy"), true);
                return ItemInteractionResult.CONSUME;
            }
            be.setTemplate(stack.copyWithCount(1));
            if (!player.isCreative()) {
                stack.shrink(1);
            }
            return ItemInteractionResult.CONSUME;
        }

        String material = materialOf(stack);
        if (material != null) {
            if (be.getTemplate().isEmpty()) {
                player.displayClientMessage(Component.translatable("message.shaolian.casting.no_template"), true);
                return ItemInteractionResult.CONSUME;
            }
            if (!(be.getTemplate().getItem() instanceof CastTemplateItem template)) {
                return ItemInteractionResult.CONSUME;
            }
            ItemStack result = CastItem.create(template.getShape().getSerializedName(), List.of(material));
            be.setTemplate(ItemStack.EMPTY);
            stack.shrink(1);
            ItemStack remainder = new ItemStack(Items.BUCKET);
            if (!player.getInventory().add(remainder)) {
                player.drop(remainder, false);
            }
            if (!player.getInventory().add(result)) {
                player.drop(result, false);
            }
            level.playSound(null, pos, SoundEvents.BUCKET_EMPTY, SoundSource.BLOCKS, 1.0F, 1.0F);
            return ItemInteractionResult.CONSUME;
        }

        return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (level.getBlockEntity(pos) instanceof CastingTableBlockEntity be && !be.getTemplate().isEmpty()) {
            if (!level.isClientSide) {
                ItemStack template = be.getTemplate();
                be.setTemplate(ItemStack.EMPTY);
                if (!player.getInventory().add(template)) {
                    player.drop(template, false);
                }
            }
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }

    private static String materialOf(ItemStack stack) {
        if (stack.is(ModItems.SMELT_BUCKET.get())) {
            return "smelt";
        }
        if (stack.is(Items.WATER_BUCKET)) {
            return "water";
        }
        if (stack.is(Items.LAVA_BUCKET)) {
            return "lava";
        }
        return null;
    }
}

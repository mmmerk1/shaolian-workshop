package com.shaolian.logic;

import com.shaolian.registry.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;

public final class MultiblockPattern {
    public static final int WIDTH = 3;
    public static final int DEPTH = 3;
    public static final int HEIGHT = 2;

    private MultiblockPattern() {
    }

    public static boolean isValid(Level level, BlockPos anchor) {
        if (level.isClientSide) {
            return false;
        }
        boolean faucet = false;
        for (int x = 0; x < WIDTH; x++) {
            for (int z = 0; z < DEPTH; z++) {
                for (int y = 0; y < HEIGHT; y++) {
                    BlockPos pos = anchor.offset(x, y, z);
                    var state = level.getBlockState(pos);
                    boolean frontCenter = y == 0 && z == DEPTH - 1 && x == 1;
                    if (frontCenter) {
                        if (!state.is(Blocks.FURNACE)) {
                            return false;
                        }
                    } else if (state.is(ModBlocks.SMELT_FAUCET.get())) {
                        faucet = true;
                    } else if (!state.is(ModBlocks.SMELT_BLOCK.get())) {
                        return false;
                    }
                }
            }
        }
        return faucet;
    }

    public static BlockPos findAnchor(Level level, BlockPos clicked) {
        for (int dx = -WIDTH; dx <= WIDTH; dx++) {
            for (int dy = -HEIGHT; dy <= HEIGHT; dy++) {
                for (int dz = -DEPTH; dz <= DEPTH; dz++) {
                    BlockPos anchor = clicked.offset(dx, dy, dz);
                    if (isValid(level, anchor)) {
                        return anchor;
                    }
                }
            }
        }
        return null;
    }
}

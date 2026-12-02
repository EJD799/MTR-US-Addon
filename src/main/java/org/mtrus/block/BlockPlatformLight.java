package org.mtrus.block;

import org.mtr.mapping.holder.BlockPos;
import org.mtr.mapping.holder.BlockSettings;
import org.mtr.mapping.holder.BlockState;
import org.mtr.mapping.mapper.BlockEntityExtension;
import org.mtr.mapping.mapper.BlockWithEntity;
import org.mtr.mod.block.BlockPlatform;

public class BlockPlatformLight extends BlockPlatform implements BlockWithEntity {

    private final boolean isRed;
    private final boolean isDimByDefault;

    public BlockPlatformLight(BlockSettings blockSettings, boolean isIndented, boolean isRed, boolean isDimByDefault) {
        super(blockSettings, isIndented);
        this.isRed = isRed;
        this.isDimByDefault = isDimByDefault;
    }

    public boolean isRed() {
        return isRed;
    }

    public boolean isDimByDefault() {
        return isDimByDefault;
    }

    @Override
    public BlockEntityExtension createBlockEntity(BlockPos pos, BlockState state) {
        return new BlockPlatformLightEntity(pos, state);
    }
}
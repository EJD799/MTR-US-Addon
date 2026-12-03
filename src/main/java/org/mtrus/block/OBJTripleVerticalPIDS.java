package org.mtrus.block;

import org.mtr.mapping.holder.*;
import org.mtr.mapping.mapper.BlockEntityExtension;
import org.mtr.mod.block.IBlock;
import com.lx862.jcm.mod.block.base.Vertical3Block;
import org.mtr.mapping.mapper.BlockWithEntity;
import com.lx862.jcm.mod.network.gui.PIDSGUIPacket;
import com.lx862.jcm.mod.registry.Networking;

public class OBJTripleVerticalPIDS extends Vertical3Block implements BlockWithEntity {
    private final String pidsType;
    private final String defaultPreset;
    private final int rowCount;
    private final String model;
    private final double[][] boxes;
    private final boolean hasLightLayer;
    private final float[] pidsRenderValues;
    private final int pidsScreenWidth;
    private final int pidsScreenHeight;
    private final boolean isDoubleSided;

    public OBJTripleVerticalPIDS(BlockSettings settings, String pidsType, String defaultPreset, int rowCount, String model, double[][] boxes, boolean hasLightLayer, float[] pidsRenderValues, int pidsScreenWidth, int pidsScreenHeight, boolean isDoubleSided) {
        super(settings);

        this.pidsType = pidsType;
        this.defaultPreset = defaultPreset;
        this.rowCount = rowCount;
        this.model = model;
        this.boxes = boxes;
        this.hasLightLayer = hasLightLayer;
        this.pidsRenderValues = pidsRenderValues;
        this.pidsScreenWidth = pidsScreenWidth;
        this.pidsScreenHeight = pidsScreenHeight;
        this.isDoubleSided = isDoubleSided;
    }

    @Override
	public VoxelShape getOutlineShape2(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        VoxelShape shape = VoxelShapes.empty();
        Direction facing = IBlock.getStatePropertySafe(state, FACING);

        for (double[] box : boxes) {
            VoxelShape voxel = IBlock.getVoxelShapeByDirection(box[0], box[1], box[2], box[3], box[4], box[5], facing);
            shape = VoxelShapes.union(shape, voxel);
        }

        return shape;
    }

    @Override
    public BlockEntityExtension createBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new OBJTripleVerticalPIDSEntity(blockPos, blockState);
    }

    @Override
    public ActionResult onUse2(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
        return IBlock.checkHoldingBrush(world, player, () -> {
            OBJTripleVerticalPIDSEntity be = (OBJTripleVerticalPIDSEntity) world.getBlockEntity(pos).data;
            Networking.sendPacketToClient(player, new PIDSGUIPacket(pos, be.getCustomMessages(), be.getRowHidden(), be.platformNumberHidden(), be.getPresetId()));
        });
    }

    public String getModel() {
        return model;
    }

    public boolean getHasLightLayer() {
        return hasLightLayer;
    }

    public float[] getPIDSRenderValues() {
        return pidsRenderValues;
    }
    
    public int getPIDSScreenWidth() {
        return pidsScreenWidth;
    }

    public int getPIDSScreenHeight() {
        return pidsScreenHeight;
    }

    public String getPIDSType() {
        return pidsType;
    }

    public String getDefaultPreset() {
        return defaultPreset;
    }

    public int getRowCount() {
        return rowCount;
    }

    public boolean getIsDoubleSided() {
        return isDoubleSided;
    }
}
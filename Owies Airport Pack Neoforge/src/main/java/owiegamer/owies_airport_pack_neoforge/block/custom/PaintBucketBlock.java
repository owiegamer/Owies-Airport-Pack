package owiegamer.owies_airport_pack_neoforge.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class PaintBucketBlock extends Block {


    // Create your custom shape
    private static final VoxelShape SHAPE = Block.box(
            3, 0, 3,   // minX, minY, minZ
            13, 10, 13 // maxX, maxY, maxZ
    );

    @Override
    public VoxelShape getCollisionShape(BlockState state,
                                        BlockGetter level,
                                        BlockPos pos,
                                        CollisionContext context) {
        return SHAPE;
    }

    @Override
    public VoxelShape getShape(BlockState state,
                               BlockGetter level,
                               BlockPos pos,
                               CollisionContext context) {
        return SHAPE;
    }

    public PaintBucketBlock(Properties properties) {
        super(properties);
    }
}

package owiegamer.owies_airport_pack_neoforge.datagen;

import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;
import owiegamer.owies_airport_pack_neoforge.OwiesAirportPackNeoforge;
import owiegamer.owies_airport_pack_neoforge.block.ModBlocks;

public class ModBlockStateProvider extends BlockStateProvider {
    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, OwiesAirportPackNeoforge.MOD_ID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        fenceBlock(ModBlocks.AIRPORT_FENCE.get(), modLoc("block/airport_fence"));

        // Item model for the fence (inventory/hand view)
        itemModels().withExistingParent("airport_fence", mcLoc("block/fence_inventory"))
                .texture("texture", modLoc("block/airport_fence"));
    }

    private void blockWithItem(DeferredBlock<?> deferredBlock) {
        simpleBlockWithItem(deferredBlock.get(), cubeAll(deferredBlock.get()));
    }
}
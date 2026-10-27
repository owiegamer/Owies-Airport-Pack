package owiegamer.owies_airport_pack_neoforge.util;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import owiegamer.owies_airport_pack_neoforge.OwiesAirportPackNeoforge;

public class ModTags {

    public static class Blocks {
        public static final TagKey<Block> UNPAINTABLE = createTag("unpaintable");


        private static TagKey<Block> createTag(String name) {
            return BlockTags.create(ResourceLocation.fromNamespaceAndPath(OwiesAirportPackNeoforge.MOD_ID, name));
        }
    }

    public static class Items {

//        public static final TagKey<Item> AXO_LOGS_ITEMS = createTag("axo_logs_items");
//
//        private static TagKey<Item> createTag(String name) {
//            return ItemTags.create(ResourceLocation.fromNamespaceAndPath(OwiesBiomeExpansion.MOD_ID, name));
//        }
    }

}

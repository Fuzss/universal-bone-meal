package fuzs.universalbonemeal.common.init;

import fuzs.universalbonemeal.common.UniversalBoneMeal;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class ModTags {
    public static class Blocks {
        public static final TagKey<Block> FERTILIZER_RESISTANT_PLANTS_BLOCK_TAG = register("fertilizer_resistant_plants");

        private static TagKey<Block> register(String name) {
            return TagKey.create(Registries.BLOCK, UniversalBoneMeal.id(name));
        }
    }
}

package com.linuxgamerr.orevarients.worldgen;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;

/**
 * Generates a spheroidal pocket of host rock with an ore core, carved out of the
 * surrounding base stone. Unlike {@code minecraft:ore} (which only replaces a
 * pre-existing target block and therefore scatters), this always produces the
 * host-rock formation itself, so the ore variant is guaranteed to sit inside a real
 * cluster of its host stone type.
 */
public class EmbeddedOreFeature extends Feature<EmbeddedOreConfiguration> {

   public EmbeddedOreFeature(Codec<EmbeddedOreConfiguration> codec) {
      super(codec);
   }

   @Override
   public boolean place(FeaturePlaceContext<EmbeddedOreConfiguration> context) {
      WorldGenLevel level = context.level();
      RandomSource random = context.random();
      BlockPos origin = context.origin();
      EmbeddedOreConfiguration config = context.config();

      int radius = config.radius();
      if (radius < 1) {
         return false;
      }
      BlockState host = config.host();
      BlockState ore = config.ore();
      float oreChance = config.oreChance();

      int radiusSq = radius * radius;
      int coreSq = Math.max(1, radiusSq / 3);
      BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
      boolean placedAny = false;

      for (int dx = -radius; dx <= radius; dx++) {
         for (int dy = -radius; dy <= radius; dy++) {
            for (int dz = -radius; dz <= radius; dz++) {
               int distSq = dx * dx + dy * dy + dz * dz;
               if (distSq > radiusSq) {
                  continue;
               }
               pos.setWithOffset(origin, dx, dy, dz);
               if (!canReplace(level.getBlockState(pos))) {
                  continue;
               }
               boolean core = distSq <= coreSq && random.nextFloat() < oreChance;
               level.setBlock(pos, core ? ore : host, 2);
               placedAny = true;
            }
         }
      }
      return placedAny;
   }

   private static boolean canReplace(BlockState state) {
      return state.is(BlockTags.BASE_STONE_OVERWORLD) || state.is(BlockTags.BASE_STONE_NETHER);
   }
}

package com.linuxgamerr.orevarients.worldgen;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;

/**
 * Config for {@link EmbeddedOreFeature}: a pocket of {@code host} rock with an
 * {@code ore} core, carved into surrounding base stone.
 *
 * @param host      the host-rock block state that forms the pocket (e.g. minecraft:andesite)
 * @param ore       the ore-variant block state placed in the core
 * @param radius    pocket radius in blocks
 * @param oreChance probability a core block becomes ore (rest stays host rock)
 */
public record EmbeddedOreConfiguration(BlockState host, BlockState ore, int radius, float oreChance)
      implements FeatureConfiguration {

   public static final Codec<EmbeddedOreConfiguration> CODEC = RecordCodecBuilder.create(
      instance -> instance.group(
         BlockState.CODEC.fieldOf("host").forGetter(EmbeddedOreConfiguration::host),
         BlockState.CODEC.fieldOf("ore").forGetter(EmbeddedOreConfiguration::ore),
         Codec.intRange(1, 16).fieldOf("radius").forGetter(EmbeddedOreConfiguration::radius),
         Codec.floatRange(0.0F, 1.0F).fieldOf("ore_chance").forGetter(EmbeddedOreConfiguration::oreChance)
      ).apply(instance, EmbeddedOreConfiguration::new)
   );
}

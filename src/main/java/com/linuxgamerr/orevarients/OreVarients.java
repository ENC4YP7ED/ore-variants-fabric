package com.linuxgamerr.orevarients;

import com.linuxgamerr.orevarients.config.OreVarientsConfig;
import com.linuxgamerr.orevarients.worldgen.EmbeddedOreConfiguration;
import com.linuxgamerr.orevarients.worldgen.EmbeddedOreFeature;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectionContext;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTab.Row;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.levelgen.GenerationStep.Decoration;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class OreVarients implements ModInitializer {
   public static final String MOD_ID = "ore-varients";
   public static final Logger LOGGER = LoggerFactory.getLogger("ore-varients");
   private static final String[] STONE_BASES = new String[]{"andesite", "diorite", "granite", "tuff", "cinnabar", "sulfur"};
   private static final String[] STONE_ORES = new String[]{"coal", "copper", "diamond", "emerald", "gold", "iron", "lapis", "redstone"};
   private static final String[] NETHER_BASES = new String[]{"basalt", "blackstone"};
   private static final String[] NETHER_ORES = new String[]{"gold", "quartz"};
   private static final List<Item> TAB_ITEMS = new ArrayList<>();

   /** Custom feature that embeds an ore core inside a real host-rock pocket. */
   public static final EmbeddedOreFeature EMBEDDED_ORE = new EmbeddedOreFeature(EmbeddedOreConfiguration.CODEC);

   public static Identifier id(String path) {
      return Identifier.fromNamespaceAndPath("ore-varients", path);
   }

   public void onInitialize() {
      Registry.register(BuiltInRegistries.FEATURE, id("embedded_ore"), EMBEDDED_ORE);

      for (String base : STONE_BASES) {
         for (String ore : STONE_ORES) {
            registerOre(base + "_" + ore + "_ore", xpFor(ore));
         }
         // Overworld quartz variant: blocks always exist; worldgen is config-gated below.
         registerOre(base + "_quartz_ore", xpFor("quartz"));
      }

      for (String base : NETHER_BASES) {
         for (String ore : NETHER_ORES) {
            registerOre(base + "_" + ore + "_ore", xpFor(ore));
         }
      }

      CreativeModeTab tab = CreativeModeTab.builder(Row.TOP, 0)
         .title(Component.translatable("itemGroup.ore-varients.more_ores"))
         .icon(() -> new ItemStack((ItemLike)TAB_ITEMS.get(0)))
         .displayItems((params, output) -> TAB_ITEMS.forEach(output::accept))
         .build();
      Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, id("more_ores"), tab);
      addWorldgen();
      LOGGER.info("Ore Varients loaded: {} ore blocks.", TAB_ITEMS.size());
   }

   private static void addWorldgen() {
      boolean overworldQuartz = OreVarientsConfig.get().overworldQuartz;
      for (String base : STONE_BASES) {
         for (String ore : STONE_ORES) {
            injectOre(base + "_" + ore + "_ore", selectorFor(base));
         }
         if (overworldQuartz) {
            injectOre(base + "_quartz_ore", selectorFor(base));
         }
      }

      for (String base : NETHER_BASES) {
         for (String ore : NETHER_ORES) {
            injectOre(base + "_" + ore + "_ore", selectorFor(base));
         }
      }
   }

   private static Predicate<BiomeSelectionContext> selectorFor(String base) {
      return switch (base) {
         case "basalt", "blackstone" -> BiomeSelectors.foundInTheNether();
         case "sulfur" -> BiomeSelectors.includeByKey(
         new ResourceKey[]{ResourceKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("minecraft", "sulfur_caves"))}
      );
         default -> BiomeSelectors.foundInOverworld();
      };
   }

   private static void injectOre(String name, Predicate<BiomeSelectionContext> selector) {
      BiomeModifications.addFeature(selector, Decoration.UNDERGROUND_ORES, ResourceKey.create(Registries.PLACED_FEATURE, id(name)));
   }

   private static void registerOre(String name, IntProvider xp) {
      ResourceKey<Block> blockKey = ResourceKey.create(Registries.BLOCK, id(name));
      Block block = new DropExperienceBlock(xp, Properties.of().strength(3.0F, 3.0F).requiresCorrectToolForDrops().sound(SoundType.STONE).setId(blockKey));
      Registry.register(BuiltInRegistries.BLOCK, blockKey, block);
      ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, id(name));
      Item item = new BlockItem(block, new net.minecraft.world.item.Item.Properties().useBlockDescriptionPrefix().setId(itemKey));
      Registry.register(BuiltInRegistries.ITEM, itemKey, item);
      TAB_ITEMS.add(item);
   }

   private static IntProvider xpFor(String ore) {
      return (IntProvider)(switch (ore) {
         case "coal" -> UniformInt.of(0, 2);
         case "diamond", "emerald" -> UniformInt.of(3, 7);
         case "lapis", "quartz" -> UniformInt.of(2, 5);
         case "redstone" -> UniformInt.of(1, 5);
         default -> ConstantInt.of(0);
      });
   }
}

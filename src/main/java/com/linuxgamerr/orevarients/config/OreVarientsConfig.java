package com.linuxgamerr.orevarients.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.linuxgamerr.orevarients.OreVarients;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import net.fabricmc.loader.api.FabricLoader;

/**
 * Tiny self-contained JSON config (no extra dependencies), stored at
 * {@code config/ore-varients.json}.
 */
public final class OreVarientsConfig {
   /** Whether the overworld host rocks (andesite/diorite/granite/tuff/cinnabar/sulfur)
    *  also generate a Quartz ore variant. The blocks always exist; this only toggles
    *  their world generation. */
   public boolean overworldQuartz = true;

   private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
   private static OreVarientsConfig instance;

   public static OreVarientsConfig get() {
      if (instance == null) {
         instance = load();
      }
      return instance;
   }

   private static OreVarientsConfig load() {
      Path path = FabricLoader.getInstance().getConfigDir().resolve("ore-varients.json");
      try {
         if (Files.exists(path)) {
            try (Reader reader = Files.newBufferedReader(path)) {
               OreVarientsConfig parsed = GSON.fromJson(reader, OreVarientsConfig.class);
               if (parsed != null) {
                  parsed.save(path); // rewrite to add any newly-introduced keys
                  return parsed;
               }
            }
         }
      } catch (Exception e) {
         OreVarients.LOGGER.warn("Could not read ore-varients config, using defaults", e);
      }
      OreVarientsConfig fresh = new OreVarientsConfig();
      fresh.save(path);
      return fresh;
   }

   private void save(Path path) {
      try {
         Files.createDirectories(path.getParent());
         try (Writer writer = Files.newBufferedWriter(path)) {
            GSON.toJson(this, writer);
         }
      } catch (Exception e) {
         OreVarients.LOGGER.warn("Could not write ore-varients config", e);
      }
   }
}

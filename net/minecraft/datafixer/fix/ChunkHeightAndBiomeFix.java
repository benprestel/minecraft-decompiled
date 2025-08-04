/*     */ package net.minecraft.datafixer.fix;
/*     */ 
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import com.google.common.collect.Sets;
/*     */ import com.mojang.datafixers.DSL;
/*     */ import com.mojang.datafixers.DataFix;
/*     */ import com.mojang.datafixers.DataFixUtils;
/*     */ import com.mojang.datafixers.OpticFinder;
/*     */ import com.mojang.datafixers.TypeRewriteRule;
/*     */ import com.mojang.datafixers.Typed;
/*     */ import com.mojang.datafixers.schemas.Schema;
/*     */ import com.mojang.datafixers.types.Type;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import com.mojang.serialization.OptionalDynamic;
/*     */ import it.unimi.dsi.fastutil.ints.Int2IntFunction;
/*     */ import it.unimi.dsi.fastutil.ints.Int2IntLinkedOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
/*     */ import it.unimi.dsi.fastutil.ints.IntSet;
/*     */ import java.util.Arrays;
/*     */ import java.util.BitSet;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Supplier;
/*     */ import java.util.stream.Collectors;
/*     */ import java.util.stream.IntStream;
/*     */ import java.util.stream.LongStream;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.datafixer.TypeReferences;
/*     */ import net.minecraft.util.Util;
/*     */ import org.apache.commons.lang3.mutable.MutableBoolean;
/*     */ import org.apache.commons.lang3.mutable.MutableObject;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ChunkHeightAndBiomeFix
/*     */   extends DataFix
/*     */ {
/*     */   public static final String CONTEXT = "__context";
/*     */   private static final String NAME = "ChunkHeightAndBiomeFix";
/*     */   private static final int CHUNK_SECTIONS_IN_OLD_CHUNK = 16;
/*     */   private static final int CHUNK_SECTIONS_IN_NEW_CHUNK = 24;
/*     */   private static final int MIN_CHUNK_SECTION_Y = -4;
/*     */   public static final int field_36214 = 4096;
/*     */   private static final int field_36215 = 64;
/*     */   private static final int field_35022 = 9;
/*     */   private static final long field_35023 = 511L;
/*     */   private static final int field_35024 = 64;
/*     */   
/*     */   public ChunkHeightAndBiomeFix(Schema outputSchema) {
/* 100 */     super(outputSchema, true);
/*     */   }
/*     */ 
/*     */   
/*     */   protected TypeRewriteRule makeRule() {
/* 105 */     Type<?> type = getInputSchema().getType(TypeReferences.CHUNK);
/* 106 */     OpticFinder<?> opticFinder = type.findField("Level");
/* 107 */     OpticFinder<?> opticFinder2 = opticFinder.type().findField("Sections");
/* 108 */     Schema schema = getOutputSchema();
/* 109 */     Type<?> type2 = schema.getType(TypeReferences.CHUNK);
/* 110 */     Type<?> type3 = type2.findField("Level").type();
/* 111 */     Type<?> type4 = type3.findField("Sections").type();
/* 112 */     return fixTypeEverywhereTyped("ChunkHeightAndBiomeFix", type, type2, chunk -> chunk.updateTyped(opticFinder, type, ()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private Dynamic<?> fixStatus(Dynamic<?> level, Set<String> blocks) {
/* 185 */     return level.update("Status", status -> {
/*     */           String string = status.asString("empty");
/*     */           
/*     */           if (STATUSES_TO_SKIP_UPDATE.contains(string)) {
/*     */             return status;
/*     */           }
/*     */           
/*     */           set.remove("minecraft:air");
/*     */           boolean bl = !set.isEmpty();
/*     */           set.removeAll(SURFACE_BLOCKS);
/*     */           boolean bl2 = !set.isEmpty();
/* 196 */           return bl2 ? status.createString("liquid_carvers") : (("noise".equals(string) || bl) ? status.createString("noise") : ("biomes".equals(string) ? status.createString("structure_references") : status));
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static Dynamic<?>[] fixBiomes(Dynamic<?> level, boolean overworld, int i, MutableBoolean heightAlreadyUpdated) {
/* 206 */     Dynamic[] arrayOfDynamic = new Dynamic[overworld ? 24 : 16];
/* 207 */     int[] is = level.get("Biomes").asIntStreamOpt().result().map(IntStream::toArray).orElse(null);
/* 208 */     if (is != null && is.length == 1536) {
/* 209 */       heightAlreadyUpdated.setValue(true);
/*     */       
/* 211 */       for (int j = 0; j < 24; j++) {
/* 212 */         int k = j;
/* 213 */         arrayOfDynamic[j] = fixBiomes(level, sectionY -> getClamped(is, i * 64 + sectionY));
/*     */       } 
/* 215 */     } else if (is != null && is.length == 1024) {
/* 216 */       for (int j = 0; j < 16; j++) {
/* 217 */         int k = j - i, l = j;
/* 218 */         arrayOfDynamic[k] = fixBiomes(level, sectionY -> getClamped(is, i * 64 + sectionY));
/*     */       } 
/*     */       
/* 221 */       if (overworld) {
/* 222 */         Dynamic<?> dynamic = fixBiomes(level, sectionY -> getClamped(is, sectionY % 16));
/* 223 */         Dynamic<?> dynamic2 = fixBiomes(level, sectionY -> getClamped(is, sectionY % 16 + 1008));
/*     */         int l;
/* 225 */         for (l = 0; l < 4; l++) {
/* 226 */           arrayOfDynamic[l] = dynamic;
/*     */         }
/*     */         
/* 229 */         for (l = 20; l < 24; l++) {
/* 230 */           arrayOfDynamic[l] = dynamic2;
/*     */         }
/*     */       } 
/*     */     } else {
/* 234 */       Arrays.fill((Object[])arrayOfDynamic, fixPalette(level.createList(Stream.of(level.createString("minecraft:plains")))));
/*     */     } 
/*     */     
/* 237 */     return (Dynamic<?>[])arrayOfDynamic;
/*     */   }
/*     */   
/*     */   private static int getClamped(int[] is, int index) {
/* 241 */     return is[index] & 0xFF;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static Dynamic<?> fixLevel(Dynamic<?> level, boolean overworld, boolean heightAlreadyUpdated, boolean atNoiseStatus, Supplier<ProtoChunkTickListFix.PalettedSection> supplier) {
/* 247 */     level = level.remove("Biomes");
/* 248 */     if (!overworld)
/* 249 */       return fixCarvingMasks(level, 16, 0); 
/* 250 */     if (heightAlreadyUpdated) {
/* 251 */       return fixCarvingMasks(level, 24, 0);
/*     */     }
/* 253 */     level = fixHeightmaps(level);
/* 254 */     level = fixChunkSectionList(level, "LiquidsToBeTicked");
/* 255 */     level = fixChunkSectionList(level, "PostProcessing");
/* 256 */     level = fixChunkSectionList(level, "ToBeTicked");
/* 257 */     level = fixCarvingMasks(level, 24, 4);
/* 258 */     level = level.update("UpgradeData", ChunkHeightAndBiomeFix::fixUpgradeData);
/* 259 */     if (!atNoiseStatus) {
/* 260 */       return level;
/*     */     }
/* 262 */     Optional<? extends Dynamic<?>> optional = level.get("Status").result();
/* 263 */     if (optional.isPresent()) {
/* 264 */       Dynamic<?> dynamic = optional.get();
/* 265 */       String string = dynamic.asString("");
/* 266 */       if (!"empty".equals(string)) {
/* 267 */         level = level.set("blending_data", level.createMap((Map)ImmutableMap.of(level.createString("old_noise"), level.createBoolean(field_35668.contains(string)))));
/* 268 */         ProtoChunkTickListFix.PalettedSection palettedSection = supplier.get();
/* 269 */         if (palettedSection != null) {
/* 270 */           BitSet bitSet = new BitSet(256);
/* 271 */           boolean bl = string.equals("noise");
/*     */           
/* 273 */           for (int i = 0; i < 16; i++) {
/* 274 */             for (int j = 0; j < 16; j++) {
/* 275 */               Dynamic<?> dynamic2 = palettedSection.get(j, 0, i);
/* 276 */               boolean bl2 = (dynamic2 != null && "minecraft:bedrock".equals(dynamic2.get("Name").asString("")));
/* 277 */               boolean bl3 = (dynamic2 != null && "minecraft:air".equals(dynamic2.get("Name").asString("")));
/* 278 */               if (bl3) {
/* 279 */                 bitSet.set(i * 16 + j);
/*     */               }
/*     */               
/* 282 */               bl |= bl2;
/*     */             } 
/*     */           } 
/*     */           
/* 286 */           if (bl && bitSet.cardinality() != bitSet.size()) {
/* 287 */             Dynamic<?> dynamic3 = "full".equals(string) ? level.createString("heightmaps") : dynamic;
/*     */ 
/*     */ 
/*     */             
/* 291 */             level = level.set("below_zero_retrogen", level.createMap((Map)ImmutableMap.of(level
/* 292 */                     .createString("target_status"), dynamic3, level.createString("missing_bedrock"), level.createLongList(LongStream.of(bitSet.toLongArray())))));
/*     */ 
/*     */ 
/*     */             
/* 296 */             level = level.set("Status", level.createString("empty"));
/*     */           } 
/*     */           
/* 299 */           level = level.set("isLightOn", level.createBoolean(false));
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 304 */     return level;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static <T> Dynamic<T> fixUpgradeData(Dynamic<T> upgradeData) {
/* 310 */     return upgradeData.update("Indices", indices -> {
/*     */           Map<Dynamic<?>, Dynamic<?>> map = new HashMap<>();
/*     */           indices.getMapValues().ifSuccess(());
/*     */           return indices.createMap(map);
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static Dynamic<?> fixCarvingMasks(Dynamic<?> level, int sectionsPerChunk, int oldBottomSectionY) {
/* 326 */     Dynamic<?> dynamic = level.get("CarvingMasks").orElseEmptyMap();
/* 327 */     dynamic = dynamic.updateMapValues(mask -> {
/*     */           long[] ls = BitSet.valueOf(((Dynamic)mask.getSecond()).asByteBuffer().array()).toLongArray();
/*     */           long[] ms = new long[64 * i];
/*     */           System.arraycopy(ls, 0, ms, 64 * j, ls.length);
/*     */           return Pair.of(mask.getFirst(), dynamic.createLongList(LongStream.of(ms)));
/*     */         });
/* 333 */     return level.set("CarvingMasks", dynamic);
/*     */   }
/*     */   
/*     */   private static Dynamic<?> fixChunkSectionList(Dynamic<?> level, String key) {
/* 337 */     List<Dynamic<?>> list = (List<Dynamic<?>>)level.get(key).orElseEmptyList().asStream().collect(Collectors.toCollection(java.util.ArrayList::new));
/* 338 */     if (list.size() == 24) {
/* 339 */       return level;
/*     */     }
/* 341 */     Dynamic<?> dynamic = level.emptyList();
/*     */     
/* 343 */     for (int i = 0; i < 4; i++) {
/* 344 */       list.add(0, dynamic);
/* 345 */       list.add(dynamic);
/*     */     } 
/*     */     
/* 348 */     return level.set(key, level.createList(list.stream()));
/*     */   }
/*     */ 
/*     */   
/*     */   private static Dynamic<?> fixHeightmaps(Dynamic<?> level) {
/* 353 */     return level.update("Heightmaps", heightmaps -> {
/*     */           for (String string : HEIGHTMAP_KEYS) {
/*     */             heightmaps = heightmaps.update(string, ChunkHeightAndBiomeFix::fixHeightmap);
/*     */           }
/*     */           return heightmaps;
/*     */         });
/*     */   }
/*     */ 
/*     */   
/*     */   private static Dynamic<?> fixHeightmap(Dynamic<?> heightmap) {
/* 363 */     return heightmap.createLongList(heightmap.asLongStream().map(entry -> {
/*     */             long l = 0L;
/*     */             for (int i = 0; i + 9 <= 64; i += 9) {
/*     */               long n;
/*     */               long m = entry >> i & 0x1FFL;
/*     */               if (m == 0L) {
/*     */                 n = 0L;
/*     */               } else {
/*     */                 n = Math.min(m + 64L, 511L);
/*     */               } 
/*     */               l |= n << i;
/*     */             } 
/*     */             return l;
/*     */           }));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static Dynamic<?> fixBiomes(Dynamic<?> level, Int2IntFunction biomeGetter) {
/* 383 */     Int2IntLinkedOpenHashMap int2IntLinkedOpenHashMap = new Int2IntLinkedOpenHashMap();
/*     */     
/* 385 */     for (int i = 0; i < 64; i++) {
/* 386 */       int i1 = biomeGetter.applyAsInt(i);
/* 387 */       if (!int2IntLinkedOpenHashMap.containsKey(i1)) {
/* 388 */         int2IntLinkedOpenHashMap.put(i1, int2IntLinkedOpenHashMap.size());
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 393 */     Dynamic<?> dynamic = level.createList(int2IntLinkedOpenHashMap.keySet().stream().map(rawBiomeId -> dynamic.createString((String)RAW_BIOME_IDS.getOrDefault(rawBiomeId.intValue(), "minecraft:plains"))));
/*     */     
/* 395 */     int j = ceilLog2(int2IntLinkedOpenHashMap.size());
/* 396 */     if (j == 0) {
/* 397 */       return fixPalette(dynamic);
/*     */     }
/* 399 */     int k = 64 / j;
/* 400 */     int l = (64 + k - 1) / k;
/* 401 */     long[] ls = new long[l];
/* 402 */     int m = 0;
/* 403 */     int n = 0;
/*     */     
/* 405 */     for (int o = 0; o < 64; o++) {
/* 406 */       int p = biomeGetter.applyAsInt(o);
/* 407 */       ls[m] = ls[m] | int2IntLinkedOpenHashMap.get(p) << n;
/* 408 */       n += j;
/* 409 */       if (n + j > 64) {
/* 410 */         m++;
/* 411 */         n = 0;
/*     */       } 
/*     */     } 
/*     */     
/* 415 */     Dynamic<?> dynamic2 = level.createLongList(Arrays.stream(ls));
/* 416 */     return fixPaletteWithData(dynamic, dynamic2);
/*     */   }
/*     */ 
/*     */   
/*     */   private static Dynamic<?> fixPalette(Dynamic<?> palette) {
/* 421 */     return palette.createMap((Map)ImmutableMap.of(palette.createString("palette"), palette));
/*     */   }
/*     */   
/*     */   private static Dynamic<?> fixPaletteWithData(Dynamic<?> palette, Dynamic<?> data) {
/* 425 */     return palette.createMap((Map)ImmutableMap.of(palette.createString("palette"), palette, palette.createString("data"), data));
/*     */   }
/*     */   
/*     */   private static Dynamic<?> fixPalette(Dynamic<?> dynamic, Dynamic<?> dynamic2) {
/* 429 */     List<Dynamic<?>> list = (List<Dynamic<?>>)dynamic.asStream().collect(Collectors.toCollection(java.util.ArrayList::new));
/* 430 */     if (list.size() == 1) {
/* 431 */       return fixPalette(dynamic);
/*     */     }
/* 433 */     dynamic = method_39781(dynamic, dynamic2, list);
/* 434 */     return fixPaletteWithData(dynamic, dynamic2);
/*     */   }
/*     */ 
/*     */   
/*     */   private static Dynamic<?> method_39781(Dynamic<?> dynamic, Dynamic<?> dynamic2, List<Dynamic<?>> list) {
/* 439 */     long l = dynamic2.asLongStream().count() * 64L;
/* 440 */     long m = l / 4096L;
/* 441 */     int i = list.size();
/* 442 */     int j = ceilLog2(i);
/* 443 */     if (m > j) {
/*     */ 
/*     */       
/* 446 */       Dynamic<?> dynamic3 = dynamic.createMap((Map)ImmutableMap.of(dynamic.createString("Name"), dynamic.createString("minecraft:air")));
/* 447 */       int k = (1 << (int)(m - 1L)) + 1;
/* 448 */       int n = k - i;
/*     */       
/* 450 */       for (int o = 0; o < n; o++) {
/* 451 */         list.add(dynamic3);
/*     */       }
/*     */       
/* 454 */       return dynamic.createList(list.stream());
/*     */     } 
/*     */     return dynamic;
/*     */   }
/*     */   public static int ceilLog2(int value) {
/* 459 */     if (value == 0) return 0;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 550 */     return (int)Math.ceil(Math.log(value) / Math.log(2.0D));
/*     */   }
/*     */   
/*     */   private static final String[] HEIGHTMAP_KEYS = new String[] { "WORLD_SURFACE_WG", "WORLD_SURFACE", "WORLD_SURFACE_IGNORE_SNOW", "OCEAN_FLOOR_WG", "OCEAN_FLOOR", "MOTION_BLOCKING", "MOTION_BLOCKING_NO_LEAVES" };
/*     */   private static final Set<String> STATUSES_TO_SKIP_UPDATE = Set.of("surface", "carvers", "liquid_carvers", "features", "light", "spawn", "heightmaps", "full");
/*     */   private static final Set<String> field_35668 = Set.of("noise", "surface", "carvers", "liquid_carvers", "features", "light", "spawn", "heightmaps", "full");
/*     */   private static final Set<String> SURFACE_BLOCKS = Set.of(new String[] { 
/*     */         "minecraft:air", "minecraft:basalt", "minecraft:bedrock", "minecraft:blackstone", "minecraft:calcite", "minecraft:cave_air", "minecraft:coarse_dirt", "minecraft:crimson_nylium", "minecraft:dirt", "minecraft:end_stone", 
/*     */         "minecraft:grass_block", "minecraft:gravel", "minecraft:ice", "minecraft:lava", "minecraft:mycelium", "minecraft:nether_wart_block", "minecraft:netherrack", "minecraft:orange_terracotta", "minecraft:packed_ice", "minecraft:podzol", 
/*     */         "minecraft:powder_snow", "minecraft:red_sand", "minecraft:red_sandstone", "minecraft:sand", "minecraft:sandstone", "minecraft:snow_block", "minecraft:soul_sand", "minecraft:soul_soil", "minecraft:stone", "minecraft:terracotta", 
/*     */         "minecraft:warped_nylium", "minecraft:warped_wart_block", "minecraft:water", "minecraft:white_terracotta" });
/*     */   private static final int field_35026 = 16;
/*     */   private static final int field_35027 = 64;
/*     */   private static final int field_35028 = 1008;
/*     */   public static final String PLAINS_ID = "minecraft:plains";
/*     */   private static final Int2ObjectMap<String> RAW_BIOME_IDS = (Int2ObjectMap<String>)new Int2ObjectOpenHashMap();
/*     */   
/*     */   static {
/*     */     RAW_BIOME_IDS.put(0, "minecraft:ocean");
/*     */     RAW_BIOME_IDS.put(1, "minecraft:plains");
/*     */     RAW_BIOME_IDS.put(2, "minecraft:desert");
/*     */     RAW_BIOME_IDS.put(3, "minecraft:mountains");
/*     */     RAW_BIOME_IDS.put(4, "minecraft:forest");
/*     */     RAW_BIOME_IDS.put(5, "minecraft:taiga");
/*     */     RAW_BIOME_IDS.put(6, "minecraft:swamp");
/*     */     RAW_BIOME_IDS.put(7, "minecraft:river");
/*     */     RAW_BIOME_IDS.put(8, "minecraft:nether_wastes");
/*     */     RAW_BIOME_IDS.put(9, "minecraft:the_end");
/*     */     RAW_BIOME_IDS.put(10, "minecraft:frozen_ocean");
/*     */     RAW_BIOME_IDS.put(11, "minecraft:frozen_river");
/*     */     RAW_BIOME_IDS.put(12, "minecraft:snowy_tundra");
/*     */     RAW_BIOME_IDS.put(13, "minecraft:snowy_mountains");
/*     */     RAW_BIOME_IDS.put(14, "minecraft:mushroom_fields");
/*     */     RAW_BIOME_IDS.put(15, "minecraft:mushroom_field_shore");
/*     */     RAW_BIOME_IDS.put(16, "minecraft:beach");
/*     */     RAW_BIOME_IDS.put(17, "minecraft:desert_hills");
/*     */     RAW_BIOME_IDS.put(18, "minecraft:wooded_hills");
/*     */     RAW_BIOME_IDS.put(19, "minecraft:taiga_hills");
/*     */     RAW_BIOME_IDS.put(20, "minecraft:mountain_edge");
/*     */     RAW_BIOME_IDS.put(21, "minecraft:jungle");
/*     */     RAW_BIOME_IDS.put(22, "minecraft:jungle_hills");
/*     */     RAW_BIOME_IDS.put(23, "minecraft:jungle_edge");
/*     */     RAW_BIOME_IDS.put(24, "minecraft:deep_ocean");
/*     */     RAW_BIOME_IDS.put(25, "minecraft:stone_shore");
/*     */     RAW_BIOME_IDS.put(26, "minecraft:snowy_beach");
/*     */     RAW_BIOME_IDS.put(27, "minecraft:birch_forest");
/*     */     RAW_BIOME_IDS.put(28, "minecraft:birch_forest_hills");
/*     */     RAW_BIOME_IDS.put(29, "minecraft:dark_forest");
/*     */     RAW_BIOME_IDS.put(30, "minecraft:snowy_taiga");
/*     */     RAW_BIOME_IDS.put(31, "minecraft:snowy_taiga_hills");
/*     */     RAW_BIOME_IDS.put(32, "minecraft:giant_tree_taiga");
/*     */     RAW_BIOME_IDS.put(33, "minecraft:giant_tree_taiga_hills");
/*     */     RAW_BIOME_IDS.put(34, "minecraft:wooded_mountains");
/*     */     RAW_BIOME_IDS.put(35, "minecraft:savanna");
/*     */     RAW_BIOME_IDS.put(36, "minecraft:savanna_plateau");
/*     */     RAW_BIOME_IDS.put(37, "minecraft:badlands");
/*     */     RAW_BIOME_IDS.put(38, "minecraft:wooded_badlands_plateau");
/*     */     RAW_BIOME_IDS.put(39, "minecraft:badlands_plateau");
/*     */     RAW_BIOME_IDS.put(40, "minecraft:small_end_islands");
/*     */     RAW_BIOME_IDS.put(41, "minecraft:end_midlands");
/*     */     RAW_BIOME_IDS.put(42, "minecraft:end_highlands");
/*     */     RAW_BIOME_IDS.put(43, "minecraft:end_barrens");
/*     */     RAW_BIOME_IDS.put(44, "minecraft:warm_ocean");
/*     */     RAW_BIOME_IDS.put(45, "minecraft:lukewarm_ocean");
/*     */     RAW_BIOME_IDS.put(46, "minecraft:cold_ocean");
/*     */     RAW_BIOME_IDS.put(47, "minecraft:deep_warm_ocean");
/*     */     RAW_BIOME_IDS.put(48, "minecraft:deep_lukewarm_ocean");
/*     */     RAW_BIOME_IDS.put(49, "minecraft:deep_cold_ocean");
/*     */     RAW_BIOME_IDS.put(50, "minecraft:deep_frozen_ocean");
/*     */     RAW_BIOME_IDS.put(127, "minecraft:the_void");
/*     */     RAW_BIOME_IDS.put(129, "minecraft:sunflower_plains");
/*     */     RAW_BIOME_IDS.put(130, "minecraft:desert_lakes");
/*     */     RAW_BIOME_IDS.put(131, "minecraft:gravelly_mountains");
/*     */     RAW_BIOME_IDS.put(132, "minecraft:flower_forest");
/*     */     RAW_BIOME_IDS.put(133, "minecraft:taiga_mountains");
/*     */     RAW_BIOME_IDS.put(134, "minecraft:swamp_hills");
/*     */     RAW_BIOME_IDS.put(140, "minecraft:ice_spikes");
/*     */     RAW_BIOME_IDS.put(149, "minecraft:modified_jungle");
/*     */     RAW_BIOME_IDS.put(151, "minecraft:modified_jungle_edge");
/*     */     RAW_BIOME_IDS.put(155, "minecraft:tall_birch_forest");
/*     */     RAW_BIOME_IDS.put(156, "minecraft:tall_birch_hills");
/*     */     RAW_BIOME_IDS.put(157, "minecraft:dark_forest_hills");
/*     */     RAW_BIOME_IDS.put(158, "minecraft:snowy_taiga_mountains");
/*     */     RAW_BIOME_IDS.put(160, "minecraft:giant_spruce_taiga");
/*     */     RAW_BIOME_IDS.put(161, "minecraft:giant_spruce_taiga_hills");
/*     */     RAW_BIOME_IDS.put(162, "minecraft:modified_gravelly_mountains");
/*     */     RAW_BIOME_IDS.put(163, "minecraft:shattered_savanna");
/*     */     RAW_BIOME_IDS.put(164, "minecraft:shattered_savanna_plateau");
/*     */     RAW_BIOME_IDS.put(165, "minecraft:eroded_badlands");
/*     */     RAW_BIOME_IDS.put(166, "minecraft:modified_wooded_badlands_plateau");
/*     */     RAW_BIOME_IDS.put(167, "minecraft:modified_badlands_plateau");
/*     */     RAW_BIOME_IDS.put(168, "minecraft:bamboo_jungle");
/*     */     RAW_BIOME_IDS.put(169, "minecraft:bamboo_jungle_hills");
/*     */     RAW_BIOME_IDS.put(170, "minecraft:soul_sand_valley");
/*     */     RAW_BIOME_IDS.put(171, "minecraft:crimson_forest");
/*     */     RAW_BIOME_IDS.put(172, "minecraft:warped_forest");
/*     */     RAW_BIOME_IDS.put(173, "minecraft:basalt_deltas");
/*     */     RAW_BIOME_IDS.put(174, "minecraft:dripstone_caves");
/*     */     RAW_BIOME_IDS.put(175, "minecraft:lush_caves");
/*     */     RAW_BIOME_IDS.put(177, "minecraft:meadow");
/*     */     RAW_BIOME_IDS.put(178, "minecraft:grove");
/*     */     RAW_BIOME_IDS.put(179, "minecraft:snowy_slopes");
/*     */     RAW_BIOME_IDS.put(180, "minecraft:snowcapped_peaks");
/*     */     RAW_BIOME_IDS.put(181, "minecraft:lofty_peaks");
/*     */     RAW_BIOME_IDS.put(182, "minecraft:stony_peaks");
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\ChunkHeightAndBiomeFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
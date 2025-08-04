/*     */ package net.minecraft.datafixer.fix;
/*     */ 
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import com.google.common.collect.Maps;
/*     */ import com.mojang.datafixers.DSL;
/*     */ import com.mojang.datafixers.DataFix;
/*     */ import com.mojang.datafixers.TypeRewriteRule;
/*     */ import com.mojang.datafixers.Typed;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.schemas.Schema;
/*     */ import com.mojang.datafixers.util.Function3;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import com.mojang.serialization.DynamicLike;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import com.mojang.serialization.OptionalDynamic;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.Locale;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.stream.Collectors;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.datafixer.TypeReferences;
/*     */ import org.apache.commons.lang3.math.NumberUtils;
/*     */ import org.apache.commons.lang3.mutable.MutableBoolean;
/*     */ import org.apache.commons.lang3.mutable.MutableInt;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class StructureSeparationDataFix
/*     */   extends DataFix
/*     */ {
/*     */   private static final String VILLAGE_STRUCTURE_ID = "minecraft:village";
/*     */   private static final String DESERT_PYRAMID_STRUCTURE_ID = "minecraft:desert_pyramid";
/*     */   private static final String IGLOO_STRUCTURE_ID = "minecraft:igloo";
/*     */   private static final String JUNGLE_PYRAMID_STRUCTURE_ID = "minecraft:jungle_pyramid";
/*     */   private static final String SWAMP_HUT_STRUCTURE_ID = "minecraft:swamp_hut";
/*     */   private static final String PILLAGER_OUTPOST_STRUCTURE_ID = "minecraft:pillager_outpost";
/*     */   private static final String END_CITY_STRUCTURE_ID = "minecraft:endcity";
/*     */   private static final String MANSION_STRUCTURE_ID = "minecraft:mansion";
/*     */   private static final String MONUMENT_STRUCTURE_ID = "minecraft:monument";
/*     */   private static final ImmutableMap<String, Information> STRUCTURE_SPACING = ImmutableMap.builder().put("minecraft:village", new Information(32, 8, 10387312)).put("minecraft:desert_pyramid", new Information(32, 8, 14357617)).put("minecraft:igloo", new Information(32, 8, 14357618)).put("minecraft:jungle_pyramid", new Information(32, 8, 14357619)).put("minecraft:swamp_hut", new Information(32, 8, 14357620)).put("minecraft:pillager_outpost", new Information(32, 8, 165745296)).put("minecraft:monument", new Information(32, 5, 10387313)).put("minecraft:endcity", new Information(20, 11, 10387313)).put("minecraft:mansion", new Information(80, 20, 10387319)).build();
/*     */   
/*     */   public StructureSeparationDataFix(Schema outputSchema) {
/*  50 */     super(outputSchema, true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected TypeRewriteRule makeRule() {
/*  58 */     return fixTypeEverywhereTyped("WorldGenSettings building", getInputSchema().getType(TypeReferences.WORLD_GEN_SETTINGS), worldGenSettingsTyped -> worldGenSettingsTyped.update(DSL.remainderFinder(), StructureSeparationDataFix::updateWorldGenSettings));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static <T> Dynamic<T> createGeneratorSettings(long seed, DynamicLike<T> worldGenSettingsDynamic, Dynamic<T> settingsDynamic, Dynamic<T> biomeSourceDynamic) {
/*  66 */     return worldGenSettingsDynamic.createMap((Map)ImmutableMap.of(worldGenSettingsDynamic
/*  67 */           .createString("type"), worldGenSettingsDynamic.createString("minecraft:noise"), worldGenSettingsDynamic
/*     */           
/*  69 */           .createString("biome_source"), biomeSourceDynamic, worldGenSettingsDynamic
/*     */           
/*  71 */           .createString("seed"), worldGenSettingsDynamic.createLong(seed), worldGenSettingsDynamic
/*     */           
/*  73 */           .createString("settings"), settingsDynamic));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static <T> Dynamic<T> createBiomeSource(Dynamic<T> worldGenSettingsDynamic, long seed, boolean legacyBiomeInitLayer, boolean largeBiomes) {
/*  83 */     ImmutableMap.Builder<Dynamic<T>, Dynamic<T>> builder = ImmutableMap.builder().put(worldGenSettingsDynamic.createString("type"), worldGenSettingsDynamic.createString("minecraft:vanilla_layered")).put(worldGenSettingsDynamic.createString("seed"), worldGenSettingsDynamic.createLong(seed)).put(worldGenSettingsDynamic.createString("large_biomes"), worldGenSettingsDynamic.createBoolean(largeBiomes));
/*  84 */     if (legacyBiomeInitLayer) {
/*  85 */       builder.put(worldGenSettingsDynamic.createString("legacy_biome_init_layer"), worldGenSettingsDynamic.createBoolean(legacyBiomeInitLayer));
/*     */     }
/*     */     
/*  88 */     return worldGenSettingsDynamic.createMap((Map)builder.build());
/*     */   }
/*     */   private static <T> Dynamic<T> updateWorldGenSettings(Dynamic<T> worldGenSettingsDynamic) {
/*     */     Dynamic<T> dynamic;
/*  92 */     DynamicOps<T> dynamicOps = worldGenSettingsDynamic.getOps();
/*  93 */     long l = worldGenSettingsDynamic.get("RandomSeed").asLong(0L);
/*     */ 
/*     */     
/*  96 */     Optional<String> optional = worldGenSettingsDynamic.get("generatorName").asString().map(generatorName -> generatorName.toLowerCase(Locale.ROOT)).result();
/*     */     
/*  98 */     Optional<String> optional2 = worldGenSettingsDynamic.get("legacy_custom_options").asString().result().map(Optional::of).orElseGet(() -> optional.equals(Optional.of("customized")) ? dynamic.get("generatorOptions").asString().result() : Optional.empty());
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 103 */     boolean bl = false;
/*     */     
/* 105 */     if (optional.equals(Optional.of("customized")))
/* 106 */     { dynamic = createDefaultOverworldGeneratorSettings(worldGenSettingsDynamic, l); }
/* 107 */     else if (optional.isEmpty())
/* 108 */     { dynamic = createDefaultOverworldGeneratorSettings(worldGenSettingsDynamic, l); }
/*     */     else
/* 110 */     { String str; boolean bl6; byte b; boolean bl7; OptionalDynamic<T> optionalDynamic; ImmutableMap.Builder<T, T> builder1; Map<Dynamic<T>, Dynamic<T>> map; OptionalDynamic<T> optionalDynamic2; OptionalDynamic<?> optionalDynamic3; Optional<String> optional3; Dynamic<T> dynamic2, dynamic3, dynamic4; switch ((String)optional.get())
/*     */       
/*     */       { case "flat":
/* 113 */           optionalDynamic = worldGenSettingsDynamic.get("generatorOptions");
/* 114 */           map = createFlatWorldStructureSettings(dynamicOps, optionalDynamic);
/*     */           
/* 116 */           dynamic = worldGenSettingsDynamic.createMap((Map)ImmutableMap.of(worldGenSettingsDynamic
/* 117 */                 .createString("type"), worldGenSettingsDynamic.createString("minecraft:flat"), worldGenSettingsDynamic
/*     */ 
/*     */ 
/*     */                 
/* 121 */                 .createString("settings"), worldGenSettingsDynamic.createMap((Map)ImmutableMap.of(worldGenSettingsDynamic
/* 122 */                     .createString("structures"), worldGenSettingsDynamic.createMap(map), worldGenSettingsDynamic
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                     
/* 129 */                     .createString("layers"), optionalDynamic.get("layers").result().orElseGet(() -> dynamic.createList(Stream.of(new Dynamic[] { dynamic.createMap((Map)ImmutableMap.of(dynamic.createString("height"), dynamic.createInt(1), dynamic.createString("block"), dynamic.createString("minecraft:bedrock"))), dynamic.createMap((Map)ImmutableMap.of(dynamic.createString("height"), dynamic.createInt(2), dynamic.createString("block"), dynamic.createString("minecraft:dirt"))), dynamic.createMap((Map)ImmutableMap.of(dynamic.createString("height"), dynamic.createInt(1), dynamic.createString("block"), dynamic.createString("minecraft:grass_block"))) }))), worldGenSettingsDynamic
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
/* 157 */                     .createString("biome"), worldGenSettingsDynamic.createString(optionalDynamic.get("biome").asString("minecraft:plains"))))));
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
/* 219 */           bl6 = worldGenSettingsDynamic.get("MapFeatures").asBoolean(true);
/* 220 */           bl7 = worldGenSettingsDynamic.get("BonusChest").asBoolean(false);
/* 221 */           builder1 = ImmutableMap.builder();
/* 222 */           builder1.put(dynamicOps.createString("seed"), dynamicOps.createLong(l));
/* 223 */           builder1.put(dynamicOps.createString("generate_features"), dynamicOps.createBoolean(bl6));
/* 224 */           builder1.put(dynamicOps.createString("bonus_chest"), dynamicOps.createBoolean(bl7));
/* 225 */           builder1.put(dynamicOps.createString("dimensions"), createDimensionSettings(worldGenSettingsDynamic, l, dynamic, bl));
/* 226 */           optional2.ifPresent(legacyCustomOptions -> builder.put(dynamicOps.createString("legacy_custom_options"), dynamicOps.createString(legacyCustomOptions)));
/* 227 */           return new Dynamic(dynamicOps, dynamicOps.createMap((Map)builder1.build()));case "debug_all_block_states": dynamic = worldGenSettingsDynamic.createMap((Map)ImmutableMap.of(worldGenSettingsDynamic.createString("type"), worldGenSettingsDynamic.createString("minecraft:debug"))); bl6 = worldGenSettingsDynamic.get("MapFeatures").asBoolean(true); bl7 = worldGenSettingsDynamic.get("BonusChest").asBoolean(false); builder1 = ImmutableMap.builder(); builder1.put(dynamicOps.createString("seed"), dynamicOps.createLong(l)); builder1.put(dynamicOps.createString("generate_features"), dynamicOps.createBoolean(bl6)); builder1.put(dynamicOps.createString("bonus_chest"), dynamicOps.createBoolean(bl7)); builder1.put(dynamicOps.createString("dimensions"), createDimensionSettings(worldGenSettingsDynamic, l, dynamic, bl)); optional2.ifPresent(legacyCustomOptions -> builder.put(dynamicOps.createString("legacy_custom_options"), dynamicOps.createString(legacyCustomOptions))); return new Dynamic(dynamicOps, dynamicOps.createMap((Map)builder1.build()));case "buffet": optionalDynamic2 = worldGenSettingsDynamic.get("generatorOptions"); optionalDynamic3 = optionalDynamic2.get("chunk_generator"); optional3 = optionalDynamic3.get("type").asString().result(); if (Objects.equals(optional3, Optional.of("minecraft:caves"))) { dynamic2 = worldGenSettingsDynamic.createString("minecraft:caves"); bl = true; } else if (Objects.equals(optional3, Optional.of("minecraft:floating_islands"))) { dynamic2 = worldGenSettingsDynamic.createString("minecraft:floating_islands"); } else { dynamic2 = worldGenSettingsDynamic.createString("minecraft:overworld"); }  dynamic3 = optionalDynamic2.get("biome_source").result().orElseGet(() -> dynamic.createMap((Map)ImmutableMap.of(dynamic.createString("type"), dynamic.createString("minecraft:fixed")))); if (dynamic3.get("type").asString().result().equals(Optional.of("minecraft:fixed"))) { String string = dynamic3.get("options").get("biomes").asStream().findFirst().flatMap(biomeDynamic -> biomeDynamic.asString().result()).orElse("minecraft:ocean"); dynamic4 = dynamic3.remove("options").set("biome", worldGenSettingsDynamic.createString(string)); } else { dynamic4 = dynamic3; }  dynamic = createGeneratorSettings(l, (DynamicLike<T>)worldGenSettingsDynamic, dynamic2, dynamic4); bl6 = worldGenSettingsDynamic.get("MapFeatures").asBoolean(true); bl7 = worldGenSettingsDynamic.get("BonusChest").asBoolean(false); builder1 = ImmutableMap.builder(); builder1.put(dynamicOps.createString("seed"), dynamicOps.createLong(l)); builder1.put(dynamicOps.createString("generate_features"), dynamicOps.createBoolean(bl6)); builder1.put(dynamicOps.createString("bonus_chest"), dynamicOps.createBoolean(bl7)); builder1.put(dynamicOps.createString("dimensions"), createDimensionSettings(worldGenSettingsDynamic, l, dynamic, bl)); optional2.ifPresent(legacyCustomOptions -> builder.put(dynamicOps.createString("legacy_custom_options"), dynamicOps.createString(legacyCustomOptions))); return new Dynamic(dynamicOps, dynamicOps.createMap((Map)builder1.build())); }  boolean bl2 = ((String)optional.get()).equals("default"); boolean bl3 = (((String)optional.get()).equals("default_1_1") || (bl2 && worldGenSettingsDynamic.get("generatorVersion").asInt(0) == 0)); boolean bl4 = ((String)optional.get()).equals("amplified"); boolean bl5 = ((String)optional.get()).equals("largebiomes"); dynamic = createGeneratorSettings(l, (DynamicLike<T>)worldGenSettingsDynamic, worldGenSettingsDynamic.createString(bl4 ? "minecraft:amplified" : "minecraft:overworld"), createBiomeSource(worldGenSettingsDynamic, l, bl3, bl5)); }  boolean bool1 = worldGenSettingsDynamic.get("MapFeatures").asBoolean(true); boolean bool2 = worldGenSettingsDynamic.get("BonusChest").asBoolean(false); ImmutableMap.Builder builder = ImmutableMap.builder(); builder.put(dynamicOps.createString("seed"), dynamicOps.createLong(l)); builder.put(dynamicOps.createString("generate_features"), dynamicOps.createBoolean(bool1)); builder.put(dynamicOps.createString("bonus_chest"), dynamicOps.createBoolean(bool2)); builder.put(dynamicOps.createString("dimensions"), createDimensionSettings(worldGenSettingsDynamic, l, dynamic, bl)); optional2.ifPresent(legacyCustomOptions -> builder.put(dynamicOps.createString("legacy_custom_options"), dynamicOps.createString(legacyCustomOptions))); return new Dynamic(dynamicOps, dynamicOps.createMap((Map)builder.build()));
/*     */   }
/*     */ 
/*     */   
/*     */   protected static <T> Dynamic<T> createDefaultOverworldGeneratorSettings(Dynamic<T> worldGenSettingsDynamic, long seed) {
/* 232 */     return createGeneratorSettings(seed, (DynamicLike<T>)worldGenSettingsDynamic, worldGenSettingsDynamic.createString("minecraft:overworld"), createBiomeSource(worldGenSettingsDynamic, seed, false, false));
/*     */   }
/*     */ 
/*     */   
/*     */   protected static <T> T createDimensionSettings(Dynamic<T> worldGenSettingsDynamic, long seed, Dynamic<T> generatorSettingsDynamic, boolean caves) {
/* 237 */     DynamicOps<T> dynamicOps = worldGenSettingsDynamic.getOps();
/*     */     
/* 239 */     return (T)dynamicOps.createMap((Map)ImmutableMap.of(dynamicOps
/*     */ 
/*     */           
/* 242 */           .createString("minecraft:overworld"), dynamicOps.createMap((Map)ImmutableMap.of(dynamicOps
/* 243 */               .createString("type"), dynamicOps.createString("minecraft:overworld" + (caves ? "_caves" : "")), dynamicOps
/*     */               
/* 245 */               .createString("generator"), generatorSettingsDynamic.getValue())), dynamicOps
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 251 */           .createString("minecraft:the_nether"), dynamicOps.createMap((Map)ImmutableMap.of(dynamicOps
/* 252 */               .createString("type"), dynamicOps.createString("minecraft:the_nether"), dynamicOps
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 260 */               .createString("generator"), createGeneratorSettings(seed, (DynamicLike<T>)worldGenSettingsDynamic, worldGenSettingsDynamic.createString("minecraft:nether"), worldGenSettingsDynamic.createMap((Map)ImmutableMap.of(worldGenSettingsDynamic
/* 261 */                     .createString("type"), worldGenSettingsDynamic.createString("minecraft:multi_noise"), worldGenSettingsDynamic
/*     */                     
/* 263 */                     .createString("seed"), worldGenSettingsDynamic.createLong(seed), worldGenSettingsDynamic
/*     */                     
/* 265 */                     .createString("preset"), worldGenSettingsDynamic.createString("minecraft:nether"))))
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 270 */               .getValue())), dynamicOps
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 275 */           .createString("minecraft:the_end"), dynamicOps.createMap((Map)ImmutableMap.of(dynamicOps
/* 276 */               .createString("type"), dynamicOps.createString("minecraft:the_end"), dynamicOps
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 284 */               .createString("generator"), createGeneratorSettings(seed, (DynamicLike<T>)worldGenSettingsDynamic, worldGenSettingsDynamic.createString("minecraft:end"), worldGenSettingsDynamic.createMap((Map)ImmutableMap.of(worldGenSettingsDynamic
/* 285 */                     .createString("type"), worldGenSettingsDynamic.createString("minecraft:the_end"), worldGenSettingsDynamic
/*     */                     
/* 287 */                     .createString("seed"), worldGenSettingsDynamic.createLong(seed))))
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 292 */               .getValue()))));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static <T> Map<Dynamic<T>, Dynamic<T>> createFlatWorldStructureSettings(DynamicOps<T> worldGenSettingsDynamicOps, OptionalDynamic<T> generatorOptionsDynamic) {
/* 302 */     MutableInt mutableInt = new MutableInt(32);
/* 303 */     MutableInt mutableInt2 = new MutableInt(3);
/* 304 */     MutableInt mutableInt3 = new MutableInt(128);
/* 305 */     MutableBoolean mutableBoolean = new MutableBoolean(false);
/* 306 */     Map<String, Information> map = Maps.newHashMap();
/* 307 */     if (generatorOptionsDynamic.result().isEmpty()) {
/* 308 */       mutableBoolean.setTrue();
/* 309 */       map.put("minecraft:village", (Information)STRUCTURE_SPACING.get("minecraft:village"));
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 319 */     generatorOptionsDynamic.get("structures").flatMap(Dynamic::getMapValues).ifSuccess(map2 -> map2.forEach(()));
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
/* 383 */     ImmutableMap.Builder<Dynamic<T>, Dynamic<T>> builder = ImmutableMap.builder();
/* 384 */     builder.put(generatorOptionsDynamic.createString("structures"), generatorOptionsDynamic.createMap((Map)map.entrySet().stream().collect(Collectors.toMap(entry -> optionalDynamic.createString((String)entry.getKey()), entry -> ((Information)entry.getValue()).method_28288(dynamicOps)))));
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
/* 397 */     if (mutableBoolean.isTrue())
/*     */     {
/*     */ 
/*     */       
/* 401 */       builder.put(generatorOptionsDynamic.createString("stronghold"), generatorOptionsDynamic.createMap((Map)ImmutableMap.of(generatorOptionsDynamic
/* 402 */               .createString("distance"), generatorOptionsDynamic.createInt(mutableInt.getValue().intValue()), generatorOptionsDynamic
/*     */               
/* 404 */               .createString("spread"), generatorOptionsDynamic.createInt(mutableInt2.getValue().intValue()), generatorOptionsDynamic
/*     */               
/* 406 */               .createString("count"), generatorOptionsDynamic.createInt(mutableInt3.getValue().intValue()))));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 413 */     return (Map<Dynamic<T>, Dynamic<T>>)builder.build();
/*     */   }
/*     */   
/*     */   private static int parseInt(String string, int defaultValue) {
/* 417 */     return NumberUtils.toInt(string, defaultValue);
/*     */   }
/*     */   
/*     */   private static int parseInt(String string, int defaultValue, int minValue) {
/* 421 */     return Math.max(minValue, parseInt(string, defaultValue));
/*     */   }
/*     */   
/*     */   private static void insertStructureSettings(Map<String, Information> map, String structureId, String spacingStr, int minSpacing) {
/* 425 */     Information information = map.getOrDefault(structureId, (Information)STRUCTURE_SPACING.get(structureId));
/* 426 */     int i = parseInt(spacingStr, information.spacing, minSpacing);
/* 427 */     map.put(structureId, new Information(i, information.separation, information.salt));
/*     */   }
/*     */   private static final class Information { public static final Codec<Information> CODEC; final int spacing; final int separation; final int salt;
/*     */     
/*     */     static {
/* 432 */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.INT.fieldOf("spacing").forGetter(()), (App)Codec.INT.fieldOf("separation").forGetter(()), (App)Codec.INT.fieldOf("salt").forGetter(())).apply((Applicative)instance, Information::new));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Information(int spacing, int separation, int salt) {
/* 444 */       this.spacing = spacing;
/* 445 */       this.separation = separation;
/* 446 */       this.salt = salt;
/*     */     }
/*     */     
/*     */     public <T> Dynamic<T> method_28288(DynamicOps<T> dynamicOps) {
/* 450 */       return new Dynamic(dynamicOps, CODEC.encodeStart(dynamicOps, this).result().orElse(dynamicOps.emptyMap()));
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\StructureSeparationDataFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
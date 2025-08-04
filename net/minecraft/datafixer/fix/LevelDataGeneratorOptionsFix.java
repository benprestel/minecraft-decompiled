/*     */ package net.minecraft.datafixer.fix;
/*     */ 
/*     */ import com.google.common.base.Splitter;
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import com.google.common.collect.Lists;
/*     */ import com.google.common.collect.Maps;
/*     */ import com.google.gson.JsonElement;
/*     */ import com.mojang.datafixers.DataFix;
/*     */ import com.mojang.datafixers.TypeRewriteRule;
/*     */ import com.mojang.datafixers.Typed;
/*     */ import com.mojang.datafixers.schemas.Schema;
/*     */ import com.mojang.datafixers.types.Type;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import com.mojang.serialization.JsonOps;
/*     */ import java.util.Collections;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.stream.Collectors;
/*     */ import net.minecraft.datafixer.TypeReferences;
/*     */ import net.minecraft.util.LenientJsonParser;
/*     */ import net.minecraft.util.Util;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class LevelDataGeneratorOptionsFix
/*     */   extends DataFix
/*     */ {
/*     */   static final Map<String, String> NUMERICAL_IDS_TO_BIOME_IDS;
/*     */   public static final String GENERATOR_OPTIONS_KEY = "generatorOptions";
/*     */   
/*     */   public LevelDataGeneratorOptionsFix(Schema schema, boolean bl) {
/* 107 */     super(schema, bl);
/*     */   }
/*     */ 
/*     */   
/*     */   protected TypeRewriteRule makeRule() {
/* 112 */     Type<?> type = getOutputSchema().getType(TypeReferences.LEVEL);
/* 113 */     return fixTypeEverywhereTyped("LevelDataGeneratorOptionsFix", getInputSchema().getType(TypeReferences.LEVEL), type, levelTyped -> Util.apply(levelTyped, type, ()));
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
/*     */   private static <T> Dynamic<T> fixGeneratorOptions(String generatorOptions, DynamicOps<T> levelDynamicOps) {
/*     */     List<Pair<Integer, String>> list;
/* 130 */     Iterator<String> iterator = Splitter.on(';').split(generatorOptions).iterator();
/* 131 */     String string = "minecraft:plains";
/* 132 */     Map<String, Map<String, String>> map = Maps.newHashMap();
/*     */     
/* 134 */     if (!generatorOptions.isEmpty() && iterator.hasNext()) {
/* 135 */       list = parseFlatLayers(iterator.next());
/* 136 */       if (!list.isEmpty()) {
/* 137 */         if (iterator.hasNext()) {
/* 138 */           string = NUMERICAL_IDS_TO_BIOME_IDS.getOrDefault(iterator.next(), "minecraft:plains");
/*     */         }
/*     */         
/* 141 */         if (iterator.hasNext()) {
/* 142 */           String[] strings = ((String)iterator.next()).toLowerCase(Locale.ROOT).split(",");
/*     */           
/* 144 */           for (String string2 : strings) {
/* 145 */             String[] strings2 = string2.split("\\(", 2);
/* 146 */             if (!strings2[0].isEmpty()) {
/* 147 */               map.put(strings2[0], Maps.newHashMap());
/* 148 */               if (strings2.length > 1 && strings2[1].endsWith(")") && strings2[1].length() > 1) {
/* 149 */                 String[] strings3 = strings2[1].substring(0, strings2[1].length() - 1).split(" ");
/*     */                 
/* 151 */                 for (String string3 : strings3) {
/* 152 */                   String[] strings4 = string3.split("=", 2);
/* 153 */                   if (strings4.length == 2) {
/* 154 */                     ((Map<String, String>)map.get(strings2[0])).put(strings4[0], strings4[1]);
/*     */                   }
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } else {
/* 161 */           map.put("village", Maps.newHashMap());
/*     */         } 
/*     */       } 
/*     */     } else {
/* 165 */       list = Lists.newArrayList();
/* 166 */       list.add(Pair.of(Integer.valueOf(1), "minecraft:bedrock"));
/* 167 */       list.add(Pair.of(Integer.valueOf(2), "minecraft:dirt"));
/* 168 */       list.add(Pair.of(Integer.valueOf(1), "minecraft:grass_block"));
/* 169 */       map.put("village", Maps.newHashMap());
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 176 */     T object = (T)levelDynamicOps.createList(list.stream().map(pair -> dynamicOps.createMap((Map)ImmutableMap.of(dynamicOps.createString("height"), dynamicOps.createInt(((Integer)pair.getFirst()).intValue()), dynamicOps.createString("block"), dynamicOps.createString((String)pair.getSecond())))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 185 */     T object2 = (T)levelDynamicOps.createMap((Map)map.entrySet().stream().map(entry -> Pair.of(dynamicOps.createString(((String)entry.getKey()).toLowerCase(Locale.ROOT)), dynamicOps.createMap((Map)((Map)entry.getValue()).entrySet().stream().map(()).collect(Collectors.toMap(Pair::getFirst, Pair::getSecond)))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 200 */         .collect(Collectors.toMap(Pair::getFirst, Pair::getSecond)));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 205 */     return new Dynamic(levelDynamicOps, levelDynamicOps.createMap((Map)ImmutableMap.of(levelDynamicOps
/* 206 */             .createString("layers"), object, levelDynamicOps
/*     */             
/* 208 */             .createString("biome"), levelDynamicOps.createString(string), levelDynamicOps
/*     */             
/* 210 */             .createString("structures"), object2)));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private static Pair<Integer, String> parseFlatLayer(String layer) {
/*     */     int i;
/* 219 */     String[] strings = layer.split("\\*", 2);
/*     */     
/* 221 */     if (strings.length == 2) {
/*     */       try {
/* 223 */         i = Integer.parseInt(strings[0]);
/* 224 */       } catch (NumberFormatException numberFormatException) {
/* 225 */         return null;
/*     */       } 
/*     */     } else {
/* 228 */       i = 1;
/*     */     } 
/*     */     
/* 231 */     String string = strings[strings.length - 1];
/* 232 */     return Pair.of(Integer.valueOf(i), string);
/*     */   }
/*     */   
/*     */   private static List<Pair<Integer, String>> parseFlatLayers(String layers) {
/* 236 */     List<Pair<Integer, String>> list = Lists.newArrayList();
/* 237 */     String[] strings = layers.split(",");
/*     */     
/* 239 */     for (String string : strings) {
/* 240 */       Pair<Integer, String> pair = parseFlatLayer(string);
/* 241 */       if (pair == null) {
/* 242 */         return Collections.emptyList();
/*     */       }
/*     */       
/* 245 */       list.add(pair);
/*     */     } 
/*     */     
/* 248 */     return list;
/*     */   }
/*     */   
/*     */   static {
/*     */     NUMERICAL_IDS_TO_BIOME_IDS = (Map<String, String>)Util.make(Maps.newHashMap(), map -> {
/*     */           map.put("0", "minecraft:ocean");
/*     */           map.put("1", "minecraft:plains");
/*     */           map.put("2", "minecraft:desert");
/*     */           map.put("3", "minecraft:mountains");
/*     */           map.put("4", "minecraft:forest");
/*     */           map.put("5", "minecraft:taiga");
/*     */           map.put("6", "minecraft:swamp");
/*     */           map.put("7", "minecraft:river");
/*     */           map.put("8", "minecraft:nether");
/*     */           map.put("9", "minecraft:the_end");
/*     */           map.put("10", "minecraft:frozen_ocean");
/*     */           map.put("11", "minecraft:frozen_river");
/*     */           map.put("12", "minecraft:snowy_tundra");
/*     */           map.put("13", "minecraft:snowy_mountains");
/*     */           map.put("14", "minecraft:mushroom_fields");
/*     */           map.put("15", "minecraft:mushroom_field_shore");
/*     */           map.put("16", "minecraft:beach");
/*     */           map.put("17", "minecraft:desert_hills");
/*     */           map.put("18", "minecraft:wooded_hills");
/*     */           map.put("19", "minecraft:taiga_hills");
/*     */           map.put("20", "minecraft:mountain_edge");
/*     */           map.put("21", "minecraft:jungle");
/*     */           map.put("22", "minecraft:jungle_hills");
/*     */           map.put("23", "minecraft:jungle_edge");
/*     */           map.put("24", "minecraft:deep_ocean");
/*     */           map.put("25", "minecraft:stone_shore");
/*     */           map.put("26", "minecraft:snowy_beach");
/*     */           map.put("27", "minecraft:birch_forest");
/*     */           map.put("28", "minecraft:birch_forest_hills");
/*     */           map.put("29", "minecraft:dark_forest");
/*     */           map.put("30", "minecraft:snowy_taiga");
/*     */           map.put("31", "minecraft:snowy_taiga_hills");
/*     */           map.put("32", "minecraft:giant_tree_taiga");
/*     */           map.put("33", "minecraft:giant_tree_taiga_hills");
/*     */           map.put("34", "minecraft:wooded_mountains");
/*     */           map.put("35", "minecraft:savanna");
/*     */           map.put("36", "minecraft:savanna_plateau");
/*     */           map.put("37", "minecraft:badlands");
/*     */           map.put("38", "minecraft:wooded_badlands_plateau");
/*     */           map.put("39", "minecraft:badlands_plateau");
/*     */           map.put("40", "minecraft:small_end_islands");
/*     */           map.put("41", "minecraft:end_midlands");
/*     */           map.put("42", "minecraft:end_highlands");
/*     */           map.put("43", "minecraft:end_barrens");
/*     */           map.put("44", "minecraft:warm_ocean");
/*     */           map.put("45", "minecraft:lukewarm_ocean");
/*     */           map.put("46", "minecraft:cold_ocean");
/*     */           map.put("47", "minecraft:deep_warm_ocean");
/*     */           map.put("48", "minecraft:deep_lukewarm_ocean");
/*     */           map.put("49", "minecraft:deep_cold_ocean");
/*     */           map.put("50", "minecraft:deep_frozen_ocean");
/*     */           map.put("127", "minecraft:the_void");
/*     */           map.put("129", "minecraft:sunflower_plains");
/*     */           map.put("130", "minecraft:desert_lakes");
/*     */           map.put("131", "minecraft:gravelly_mountains");
/*     */           map.put("132", "minecraft:flower_forest");
/*     */           map.put("133", "minecraft:taiga_mountains");
/*     */           map.put("134", "minecraft:swamp_hills");
/*     */           map.put("140", "minecraft:ice_spikes");
/*     */           map.put("149", "minecraft:modified_jungle");
/*     */           map.put("151", "minecraft:modified_jungle_edge");
/*     */           map.put("155", "minecraft:tall_birch_forest");
/*     */           map.put("156", "minecraft:tall_birch_hills");
/*     */           map.put("157", "minecraft:dark_forest_hills");
/*     */           map.put("158", "minecraft:snowy_taiga_mountains");
/*     */           map.put("160", "minecraft:giant_spruce_taiga");
/*     */           map.put("161", "minecraft:giant_spruce_taiga_hills");
/*     */           map.put("162", "minecraft:modified_gravelly_mountains");
/*     */           map.put("163", "minecraft:shattered_savanna");
/*     */           map.put("164", "minecraft:shattered_savanna_plateau");
/*     */           map.put("165", "minecraft:eroded_badlands");
/*     */           map.put("166", "minecraft:modified_wooded_badlands_plateau");
/*     */           map.put("167", "minecraft:modified_badlands_plateau");
/*     */         });
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\LevelDataGeneratorOptionsFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
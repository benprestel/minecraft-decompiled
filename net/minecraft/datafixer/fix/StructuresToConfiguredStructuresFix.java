/*     */ package net.minecraft.datafixer.fix;
/*     */ 
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import com.google.common.collect.Maps;
/*     */ import com.mojang.datafixers.DataFix;
/*     */ import com.mojang.datafixers.TypeRewriteRule;
/*     */ import com.mojang.datafixers.schemas.Schema;
/*     */ import com.mojang.datafixers.types.Type;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntArrayMap;
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntMap;
/*     */ import java.util.Comparator;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Function;
/*     */ import java.util.stream.LongStream;
/*     */ import net.minecraft.datafixer.TypeReferences;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class StructuresToConfiguredStructuresFix
/*     */   extends DataFix
/*     */ {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final Map<String, Mapping> STRUCTURE_TO_CONFIGURED_STRUCTURES_MAPPING = (Map<String, Mapping>)ImmutableMap.builder().put("mineshaft", Mapping.create(Map.of(List.of("minecraft:badlands", "minecraft:eroded_badlands", "minecraft:wooded_badlands"), "minecraft:mineshaft_mesa"), "minecraft:mineshaft")).put("shipwreck", Mapping.create(Map.of(List.of("minecraft:beach", "minecraft:snowy_beach"), "minecraft:shipwreck_beached"), "minecraft:shipwreck")).put("ocean_ruin", Mapping.create(Map.of(List.of("minecraft:warm_ocean", "minecraft:lukewarm_ocean", "minecraft:deep_lukewarm_ocean"), "minecraft:ocean_ruin_warm"), "minecraft:ocean_ruin_cold")).put("village", Mapping.create(Map.of(List.of("minecraft:desert"), "minecraft:village_desert", List.of("minecraft:savanna"), "minecraft:village_savanna", List.of("minecraft:snowy_plains"), "minecraft:village_snowy", List.of("minecraft:taiga"), "minecraft:village_taiga"), "minecraft:village_plains")).put("ruined_portal", Mapping.create(Map.of(List.of("minecraft:desert"), "minecraft:ruined_portal_desert", List.of(new String[] { 
/*     */               "minecraft:badlands", "minecraft:eroded_badlands", "minecraft:wooded_badlands", "minecraft:windswept_hills", "minecraft:windswept_forest", "minecraft:windswept_gravelly_hills", "minecraft:savanna_plateau", "minecraft:windswept_savanna", "minecraft:stony_shore", "minecraft:meadow", 
/*     */               "minecraft:frozen_peaks", "minecraft:jagged_peaks", "minecraft:stony_peaks", "minecraft:snowy_slopes" }, ), "minecraft:ruined_portal_mountain", List.of("minecraft:bamboo_jungle", "minecraft:jungle", "minecraft:sparse_jungle"), "minecraft:ruined_portal_jungle", List.of("minecraft:deep_frozen_ocean", "minecraft:deep_cold_ocean", "minecraft:deep_ocean", "minecraft:deep_lukewarm_ocean", "minecraft:frozen_ocean", "minecraft:ocean", "minecraft:cold_ocean", "minecraft:lukewarm_ocean", "minecraft:warm_ocean"), "minecraft:ruined_portal_ocean"), "minecraft:ruined_portal")).put("pillager_outpost", Mapping.create("minecraft:pillager_outpost")).put("mansion", Mapping.create("minecraft:mansion")).put("jungle_pyramid", Mapping.create("minecraft:jungle_pyramid")).put("desert_pyramid", Mapping.create("minecraft:desert_pyramid")).put("igloo", Mapping.create("minecraft:igloo")).put("swamp_hut", Mapping.create("minecraft:swamp_hut")).put("stronghold", Mapping.create("minecraft:stronghold")).put("monument", Mapping.create("minecraft:monument")).put("fortress", Mapping.create("minecraft:fortress")).put("endcity", Mapping.create("minecraft:end_city")).put("buried_treasure", Mapping.create("minecraft:buried_treasure")).put("nether_fossil", Mapping.create("minecraft:nether_fossil")).put("bastion_remnant", Mapping.create("minecraft:bastion_remnant")).build();
/*     */   
/*     */   public StructuresToConfiguredStructuresFix(Schema outputSchema) {
/* 121 */     super(outputSchema, false);
/*     */   }
/*     */ 
/*     */   
/*     */   protected TypeRewriteRule makeRule() {
/* 126 */     Type<?> type = getInputSchema().getType(TypeReferences.CHUNK);
/* 127 */     Type<?> type2 = getInputSchema().getType(TypeReferences.CHUNK);
/* 128 */     return writeFixAndRead("StucturesToConfiguredStructures", type, type2, this::fixChunk);
/*     */   }
/*     */   
/*     */   private Dynamic<?> fixChunk(Dynamic<?> chunkDynamic) {
/* 132 */     return chunkDynamic.update("structures", structuresDynamic -> structuresDynamic.update("starts", ()).update("References", ()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private Dynamic<?> fixStructureStarts(Dynamic<?> startsDynamic, Dynamic<?> chunkDynamic) {
/* 140 */     Map<? extends Dynamic<?>, ? extends Dynamic<?>> map = startsDynamic.getMapValues().result().orElse(Map.of());
/* 141 */     HashMap<Dynamic<?>, Dynamic<?>> hashMap = Maps.newHashMap();
/* 142 */     map.forEach((structureId, startDynamic) -> {
/*     */           if (startDynamic.get("id").asString("INVALID").equals("INVALID"))
/*     */             return; 
/*     */           Dynamic<?> dynamic2 = mapStructureToConfiguredStructure(structureId, dynamic);
/*     */           if (dynamic2 == null) {
/*     */             LOGGER.warn("Encountered unknown structure in datafixer: " + structureId.asString("<missing key>"));
/*     */             return;
/*     */           } 
/*     */           hashMap.computeIfAbsent(dynamic2, ());
/*     */         });
/* 152 */     return chunkDynamic.createMap(hashMap);
/*     */   }
/*     */   
/*     */   private Dynamic<?> fixStructureReferences(Dynamic<?> referencesDynamic, Dynamic<?> chunkDynamic) {
/* 156 */     Map<? extends Dynamic<?>, ? extends Dynamic<?>> map = referencesDynamic.getMapValues().result().orElse(Map.of());
/*     */ 
/*     */     
/* 159 */     HashMap<Dynamic<?>, Dynamic<?>> hashMap = Maps.newHashMap();
/* 160 */     map.forEach((structureId, referenceDynamic) -> {
/*     */           if (referenceDynamic.asLongStream().count() == 0L) {
/*     */             return;
/*     */           }
/*     */ 
/*     */           
/*     */           Dynamic<?> dynamic2 = mapStructureToConfiguredStructure(structureId, dynamic);
/*     */           
/*     */           if (dynamic2 == null) {
/*     */             LOGGER.warn("Encountered unknown structure in datafixer: " + structureId.asString("<missing key>"));
/*     */             
/*     */             return;
/*     */           } 
/*     */           
/*     */           hashMap.compute(dynamic2, ());
/*     */         });
/*     */     
/* 177 */     return chunkDynamic.createMap(hashMap);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private Dynamic<?> mapStructureToConfiguredStructure(Dynamic<?> structureIdDynamic, Dynamic<?> chunkDynamic) {
/* 182 */     String string = structureIdDynamic.asString("UNKNOWN").toLowerCase(Locale.ROOT);
/* 183 */     Mapping mapping = STRUCTURE_TO_CONFIGURED_STRUCTURES_MAPPING.get(string);
/* 184 */     if (mapping == null) {
/* 185 */       return null;
/*     */     }
/* 187 */     String string2 = mapping.fallback;
/* 188 */     if (!mapping.biomeMapping().isEmpty()) {
/* 189 */       Optional<String> optional = getBiomeRepresentativeStructure(chunkDynamic, mapping);
/* 190 */       if (optional.isPresent()) {
/* 191 */         string2 = optional.get();
/*     */       }
/*     */     } 
/*     */     
/* 195 */     return chunkDynamic.createString(string2);
/*     */   }
/*     */   
/*     */   private Optional<String> getBiomeRepresentativeStructure(Dynamic<?> chunkDynamic, Mapping mappingForStructure)
/*     */   {
/* 200 */     Object2IntArrayMap<String> object2IntArrayMap = new Object2IntArrayMap();
/* 201 */     chunkDynamic.get("sections").asList(Function.identity()).forEach(sectionDynamic -> sectionDynamic.get("biomes").get("palette").asList(Function.identity()).forEach(()));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 209 */     return object2IntArrayMap.object2IntEntrySet().stream()
/*     */       
/* 211 */       .max(Comparator.comparingInt(Object2IntMap.Entry::getIntValue))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 232 */       .map(Map.Entry::getKey); } private static final class Mapping extends Record { private static Map<String, String> flattenBiomeMapping(Map<List<String>, String> biomeMapping) { ImmutableMap.Builder<String, String> builder = ImmutableMap.builder(); for (Iterator<Map.Entry<List<String>, String>> iterator = biomeMapping.entrySet().iterator(); iterator.hasNext(); ) { Map.Entry<List<String>, String> entry = iterator.next(); ((List)entry.getKey()).forEach(key -> builder.put(key, entry.getValue())); }  return (Map<String, String>)builder.build(); }
/*     */ 
/*     */     
/*     */     private final Map<String, String> biomeMapping;
/*     */     final String fallback;
/*     */     
/*     */     private Mapping(Map<String, String> map, String string) {
/*     */       this.biomeMapping = map;
/*     */       this.fallback = string;
/*     */     }
/*     */     
/*     */     public static Mapping create(String mapping) {
/*     */       return new Mapping(Map.of(), mapping);
/*     */     }
/*     */     
/*     */     public static Mapping create(Map<List<String>, String> biomeMapping, String fallback) {
/*     */       return new Mapping(flattenBiomeMapping(biomeMapping), fallback);
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/datafixer/fix/StructuresToConfiguredStructuresFix$Mapping;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/datafixer/fix/StructuresToConfiguredStructuresFix$Mapping;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/datafixer/fix/StructuresToConfiguredStructuresFix$Mapping;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/datafixer/fix/StructuresToConfiguredStructuresFix$Mapping;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/datafixer/fix/StructuresToConfiguredStructuresFix$Mapping;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/datafixer/fix/StructuresToConfiguredStructuresFix$Mapping;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public Map<String, String> biomeMapping() {
/*     */       return this.biomeMapping;
/*     */     }
/*     */     
/*     */     public String fallback() {
/*     */       return this.fallback;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\StructuresToConfiguredStructuresFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
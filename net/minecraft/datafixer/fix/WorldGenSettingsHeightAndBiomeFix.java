/*     */ package net.minecraft.datafixer.fix;
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import com.mojang.datafixers.DSL;
/*     */ import com.mojang.datafixers.DataFix;
/*     */ import com.mojang.datafixers.OpticFinder;
/*     */ import com.mojang.datafixers.TypeRewriteRule;
/*     */ import com.mojang.datafixers.Typed;
/*     */ import com.mojang.datafixers.schemas.Schema;
/*     */ import com.mojang.datafixers.types.Type;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import com.mojang.serialization.OptionalDynamic;
/*     */ import java.util.Map;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.datafixer.TypeReferences;
/*     */ import net.minecraft.util.Util;
/*     */ import org.apache.commons.lang3.mutable.MutableBoolean;
/*     */ 
/*     */ public class WorldGenSettingsHeightAndBiomeFix extends DataFix {
/*     */   private static final String NAME = "WorldGenSettingsHeightAndBiomeFix";
/*     */   
/*     */   public WorldGenSettingsHeightAndBiomeFix(Schema outputSchema) {
/*  22 */     super(outputSchema, true);
/*     */   }
/*     */   public static final String HAS_INCREASED_HEIGHT_ALREADY_KEY = "has_increased_height_already";
/*     */   
/*     */   protected TypeRewriteRule makeRule() {
/*  27 */     Type<?> type = getInputSchema().getType(TypeReferences.WORLD_GEN_SETTINGS);
/*  28 */     OpticFinder<?> opticFinder = type.findField("dimensions");
/*  29 */     Type<?> type2 = getOutputSchema().getType(TypeReferences.WORLD_GEN_SETTINGS);
/*  30 */     Type<?> type3 = type2.findFieldType("dimensions");
/*  31 */     return fixTypeEverywhereTyped("WorldGenSettingsHeightAndBiomeFix", type, type2, worldGenSettingsTyped -> {
/*     */           OptionalDynamic<?> optionalDynamic = ((Dynamic)worldGenSettingsTyped.get(DSL.remainderFinder())).get("has_increased_height_already");
/*     */           boolean bl = optionalDynamic.result().isEmpty();
/*     */           boolean bl2 = optionalDynamic.asBoolean(true);
/*     */           return worldGenSettingsTyped.update(DSL.remainderFinder(), ()).updateTyped(opticFinder, type, ());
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static Dynamic<?> fillWithAir(Dynamic<?> dynamic) {
/* 105 */     Dynamic<?> dynamic2 = dynamic.createMap((Map)ImmutableMap.of(dynamic.createString("height"), dynamic.createInt(64), dynamic.createString("block"), dynamic.createString("minecraft:air")));
/*     */     
/* 107 */     return dynamic.createList(Stream.concat(Stream.of(dynamic2), dynamic.asStream()));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\WorldGenSettingsHeightAndBiomeFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
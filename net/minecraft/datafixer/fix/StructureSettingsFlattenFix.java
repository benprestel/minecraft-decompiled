/*    */ package net.minecraft.datafixer.fix;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.DataFixUtils;
/*    */ import com.mojang.datafixers.OpticFinder;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ import net.minecraft.util.Util;
/*    */ 
/*    */ public class StructureSettingsFlattenFix extends DataFix {
/*    */   public StructureSettingsFlattenFix(Schema outputSchema) {
/* 16 */     super(outputSchema, false);
/*    */   }
/*    */ 
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 21 */     Type<?> type = getInputSchema().getType(TypeReferences.WORLD_GEN_SETTINGS);
/* 22 */     OpticFinder<?> opticFinder = type.findField("dimensions");
/* 23 */     return fixTypeEverywhereTyped("StructureSettingsFlatten", type, worldGenSettingsTyped -> worldGenSettingsTyped.updateTyped(opticFinder, ()));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static Pair<Dynamic<?>, Dynamic<?>> fixDimensionEntry(Pair<Dynamic<?>, Dynamic<?>> dimensionEntry) {
/* 39 */     Dynamic<?> dynamic = (Dynamic)dimensionEntry.getSecond();
/* 40 */     return Pair.of(dimensionEntry.getFirst(), dynamic
/*    */         
/* 42 */         .update("generator", generatorDynamic -> generatorDynamic.update("settings", ())));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static Dynamic<?> fixStructures(Dynamic<?> structureSettingsDynamic) {
/* 52 */     Dynamic<?> dynamic = structureSettingsDynamic.get("structures").orElseEmptyMap().updateMapValues(entry -> entry.mapSecond(()));
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 57 */     return (Dynamic)DataFixUtils.orElse(structureSettingsDynamic
/* 58 */         .get("stronghold").result().map(strongholdDynamic -> dynamic.set("minecraft:stronghold", strongholdDynamic.set("type", dynamic2.createString("minecraft:concentric_rings")))), dynamic);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\StructureSettingsFlattenFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
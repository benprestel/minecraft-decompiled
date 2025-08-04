/*    */ package net.minecraft.datafixer.fix;
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class StructureReferenceFix extends DataFix {
/*    */   public StructureReferenceFix(Schema schema, boolean bl) {
/* 13 */     super(schema, bl);
/*    */   }
/*    */ 
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 18 */     Type<?> type = getInputSchema().getType(TypeReferences.STRUCTURE_FEATURE);
/* 19 */     return fixTypeEverywhereTyped("Structure Reference Fix", type, structureFeatureTyped -> structureFeatureTyped.update(DSL.remainderFinder(), StructureReferenceFix::updateReferences));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static <T> Dynamic<T> updateReferences(Dynamic<T> structureFeatureDynamic) {
/* 28 */     return structureFeatureDynamic.update("references", referencesDynamic -> referencesDynamic.createInt(((Integer)referencesDynamic.asNumber().map(Number::intValue).result().filter(()).orElse(Integer.valueOf(1))).intValue()));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\StructureReferenceFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
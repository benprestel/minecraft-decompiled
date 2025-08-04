/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ 
/*    */ public class EntityFallDistanceFloatToDoubleFix extends DataFix {
/*    */   private DSL.TypeReference field_55934;
/*    */   
/*    */   public EntityFallDistanceFloatToDoubleFix(Schema outputSchema, DSL.TypeReference typeReference) {
/* 14 */     super(outputSchema, false);
/* 15 */     this.field_55934 = typeReference;
/*    */   }
/*    */ 
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 20 */     return fixTypeEverywhereTyped("EntityFallDistanceFloatToDoubleFixFor" + this.field_55934.typeName(), getOutputSchema().getType(this.field_55934), EntityFallDistanceFloatToDoubleFix::fixFallDistance);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static Typed<?> fixFallDistance(Typed<?> typed) {
/* 28 */     return typed.update(DSL.remainderFinder(), dynamic -> dynamic.renameAndFixField("FallDistance", "fall_distance", ()));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\EntityFallDistanceFloatToDoubleFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
/*    */ package net.minecraft.datafixer.fix;
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.DataFixUtils;
/*    */ import com.mojang.datafixers.OpticFinder;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class LegacyDimensionFix extends DataFix {
/*    */   public LegacyDimensionFix(Schema outputSchema) {
/* 15 */     super(outputSchema, false);
/*    */   }
/*    */ 
/*    */   
/*    */   public TypeRewriteRule makeRule() {
/* 20 */     TypeRewriteRule typeRewriteRule = fixTypeEverywhereTyped("PlayerLegacyDimensionFix", getInputSchema().getType(TypeReferences.PLAYER), typed -> typed.update(DSL.remainderFinder(), this::fixPlayer));
/*    */ 
/*    */     
/* 23 */     Type<?> type = getInputSchema().getType(TypeReferences.SAVED_DATA_MAP_DATA);
/* 24 */     OpticFinder<?> opticFinder = type.findField("data");
/* 25 */     TypeRewriteRule typeRewriteRule2 = fixTypeEverywhereTyped("MapLegacyDimensionFix", type, typed -> typed.updateTyped(opticFinder, ()));
/*    */ 
/*    */     
/* 28 */     return TypeRewriteRule.seq(typeRewriteRule, typeRewriteRule2);
/*    */   }
/*    */   
/*    */   private <T> Dynamic<T> fixMap(Dynamic<T> dynamic) {
/* 32 */     return dynamic.update("dimension", this::fix);
/*    */   }
/*    */   
/*    */   private <T> Dynamic<T> fixPlayer(Dynamic<T> dynamic) {
/* 36 */     return dynamic.update("Dimension", this::fix);
/*    */   }
/*    */   
/*    */   private <T> Dynamic<T> fix(Dynamic<T> dynamic) {
/* 40 */     return (Dynamic<T>)DataFixUtils.orElse(dynamic.asNumber().result().map(id -> { switch (id.intValue()) { case -1: case 1:  }  return dynamic.createString("minecraft:overworld"); }), dynamic);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\LegacyDimensionFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
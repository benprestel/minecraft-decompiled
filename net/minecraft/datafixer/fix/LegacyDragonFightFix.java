/*    */ package net.minecraft.datafixer.fix;
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import com.mojang.serialization.OptionalDynamic;
/*    */ import net.minecraft.datafixer.FixUtil;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class LegacyDragonFightFix extends DataFix {
/*    */   public LegacyDragonFightFix(Schema outputSchema) {
/* 14 */     super(outputSchema, false);
/*    */   }
/*    */   
/*    */   private static <T> Dynamic<T> updateExitPortalLocation(Dynamic<T> dynamic) {
/* 18 */     return dynamic.update("ExitPortalLocation", FixUtil::fixBlockPos);
/*    */   }
/*    */ 
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 23 */     return fixTypeEverywhereTyped("LegacyDragonFightFix", getInputSchema().getType(TypeReferences.LEVEL), typed -> typed.update(DSL.remainderFinder(), ()));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\LegacyDragonFightFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
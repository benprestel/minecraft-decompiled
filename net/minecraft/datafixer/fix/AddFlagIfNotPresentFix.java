/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.DataFixUtils;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ 
/*    */ public class AddFlagIfNotPresentFix
/*    */   extends DataFix {
/*    */   private final String description;
/*    */   private final boolean value;
/*    */   
/*    */   public AddFlagIfNotPresentFix(Schema outputSchema, DSL.TypeReference typeReference, String key, boolean value) {
/* 18 */     super(outputSchema, true);
/* 19 */     this.value = value;
/* 20 */     this.key = key;
/* 21 */     this.description = "AddFlagIfNotPresentFix_" + this.key + "=" + this.value + " for " + outputSchema.getVersionKey();
/* 22 */     this.typeReference = typeReference;
/*    */   }
/*    */   private final String key; private final DSL.TypeReference typeReference;
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 27 */     Type<?> type = getInputSchema().getType(this.typeReference);
/* 28 */     return fixTypeEverywhereTyped(this.description, type, typed -> typed.update(DSL.remainderFinder(), ()));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\AddFlagIfNotPresentFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
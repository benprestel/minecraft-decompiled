/*    */ package net.minecraft.datafixer.fix;
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFixUtils;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class OptionsAddTextBackgroundFix extends DataFix {
/*    */   public OptionsAddTextBackgroundFix(Schema schema, boolean bl) {
/* 12 */     super(schema, bl);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public TypeRewriteRule makeRule() {
/* 20 */     return fixTypeEverywhereTyped("OptionsAddTextBackgroundFix", getInputSchema().getType(TypeReferences.OPTIONS), optionsTyped -> optionsTyped.update(DSL.remainderFinder(), ()));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private double convertToTextBackgroundOpacity(String chatOpacity) {
/*    */     try {
/* 31 */       double d = 0.9D * Double.parseDouble(chatOpacity) + 0.1D;
/* 32 */       return d / 2.0D;
/* 33 */     } catch (NumberFormatException numberFormatException) {
/* 34 */       return 0.5D;
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\OptionsAddTextBackgroundFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
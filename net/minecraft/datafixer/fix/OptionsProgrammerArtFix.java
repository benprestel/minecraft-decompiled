/*    */ package net.minecraft.datafixer.fix;
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class OptionsProgrammerArtFix extends DataFix {
/*    */   public OptionsProgrammerArtFix(Schema outputSchema) {
/* 12 */     super(outputSchema, false);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public TypeRewriteRule makeRule() {
/* 20 */     return fixTypeEverywhereTyped("OptionsProgrammerArtFix", getInputSchema().getType(TypeReferences.OPTIONS), typed -> typed.update(DSL.remainderFinder(), ()));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private <T> Dynamic<T> replaceTypo(Dynamic<T> option) {
/* 27 */     return option.asString().result().map(value -> dynamic.createString(value.replace("\"programer_art\"", "\"programmer_art\""))).orElse(option);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\OptionsProgrammerArtFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class DecoratedPotFieldRenameFix extends DataFix {
/*    */   private static final String DECORATED_POT_ID = "minecraft:decorated_pot";
/*    */   
/*    */   public DecoratedPotFieldRenameFix(Schema outputSchema) {
/* 13 */     super(outputSchema, true);
/*    */   }
/*    */ 
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 18 */     Type<?> type = getInputSchema().getChoiceType(TypeReferences.BLOCK_ENTITY, "minecraft:decorated_pot");
/* 19 */     Type<?> type2 = getOutputSchema().getChoiceType(TypeReferences.BLOCK_ENTITY, "minecraft:decorated_pot");
/* 20 */     return convertUnchecked("DecoratedPotFieldRenameFix", type, type2);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\DecoratedPotFieldRenameFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
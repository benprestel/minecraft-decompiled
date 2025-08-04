/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.DataFixUtils;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.function.UnaryOperator;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class AdvancementCriteriaRenameFix extends DataFix {
/*    */   private final String description;
/*    */   
/*    */   public AdvancementCriteriaRenameFix(Schema outputSchema, String description, String advancementId, UnaryOperator<String> renamer) {
/* 18 */     super(outputSchema, false);
/* 19 */     this.description = description;
/* 20 */     this.advancementId = advancementId;
/* 21 */     this.renamer = renamer;
/*    */   }
/*    */   
/*    */   private final String advancementId;
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 27 */     return fixTypeEverywhereTyped(this.description, getInputSchema().getType(TypeReferences.ADVANCEMENTS), typed -> typed.update(DSL.remainderFinder(), this::update));
/*    */   }
/*    */   private final UnaryOperator<String> renamer;
/*    */   
/*    */   private Dynamic<?> update(Dynamic<?> advancements) {
/* 32 */     return advancements.update(this.advancementId, advancement -> advancement.update("criteria", ()));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\AdvancementCriteriaRenameFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
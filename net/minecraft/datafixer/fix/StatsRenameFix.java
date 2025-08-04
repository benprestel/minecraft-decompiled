/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.OpticFinder;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.datafixers.types.templates.TaggedChoice;
/*    */ import java.util.Map;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
/*    */ 
/*    */ public class StatsRenameFix extends DataFix {
/*    */   private final String name;
/*    */   
/*    */   public StatsRenameFix(Schema outputSchema, String name, Map<String, String> replacements) {
/* 19 */     super(outputSchema, false);
/* 20 */     this.name = name;
/* 21 */     this.replacements = replacements;
/*    */   }
/*    */   private final Map<String, String> replacements;
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 26 */     return TypeRewriteRule.seq(renameStats(), renameObjectives());
/*    */   }
/*    */   
/*    */   private TypeRewriteRule renameObjectives() {
/* 30 */     Type<?> type = getOutputSchema().getType(TypeReferences.OBJECTIVE);
/* 31 */     Type<?> type2 = getInputSchema().getType(TypeReferences.OBJECTIVE);
/* 32 */     OpticFinder<?> opticFinder = type2.findField("CriteriaType");
/*    */ 
/*    */     
/* 35 */     TaggedChoice.TaggedChoiceType<?> taggedChoiceType = (TaggedChoice.TaggedChoiceType)opticFinder.type().findChoiceType("type", -1).orElseThrow(() -> new IllegalStateException("Can't find choice type for criteria"));
/* 36 */     Type<?> type3 = (Type)taggedChoiceType.types().get("minecraft:custom");
/* 37 */     if (type3 == null) {
/* 38 */       throw new IllegalStateException("Failed to find custom criterion type variant");
/*    */     }
/* 40 */     OpticFinder<?> opticFinder2 = DSL.namedChoice("minecraft:custom", type3);
/* 41 */     OpticFinder<String> opticFinder3 = DSL.fieldFinder("id", IdentifierNormalizingSchema.getIdentifierType());
/* 42 */     return fixTypeEverywhereTyped(this.name, type2, type, objectiveTyped -> objectiveTyped.updateTyped(opticFinder, ()));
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
/*    */   private TypeRewriteRule renameStats() {
/* 57 */     Type<?> type = getOutputSchema().getType(TypeReferences.STATS);
/* 58 */     Type<?> type2 = getInputSchema().getType(TypeReferences.STATS);
/* 59 */     OpticFinder<?> opticFinder = type2.findField("stats");
/* 60 */     OpticFinder<?> opticFinder2 = opticFinder.type().findField("minecraft:custom");
/* 61 */     OpticFinder<String> opticFinder3 = IdentifierNormalizingSchema.getIdentifierType().finder();
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 66 */     return fixTypeEverywhereTyped(this.name, type2, type, statsTyped -> statsTyped.updateTyped(opticFinder, ()));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\StatsRenameFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
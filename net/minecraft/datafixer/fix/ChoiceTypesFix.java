/*    */ package net.minecraft.datafixer.fix;
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.datafixers.types.templates.TaggedChoice;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import java.util.Locale;
/*    */ import java.util.function.Function;
/*    */ 
/*    */ public class ChoiceTypesFix extends DataFix {
/*    */   private final String name;
/*    */   
/*    */   public ChoiceTypesFix(Schema outputSchema, String name, DSL.TypeReference types) {
/* 17 */     super(outputSchema, true);
/* 18 */     this.name = name;
/* 19 */     this.types = types;
/*    */   }
/*    */   private final DSL.TypeReference types;
/*    */   
/*    */   public TypeRewriteRule makeRule() {
/* 24 */     TaggedChoice.TaggedChoiceType<?> taggedChoiceType = getInputSchema().findChoiceType(this.types);
/* 25 */     TaggedChoice.TaggedChoiceType<?> taggedChoiceType2 = getOutputSchema().findChoiceType(this.types);
/* 26 */     return fixChoiceTypes(taggedChoiceType, taggedChoiceType2);
/*    */   }
/*    */   
/*    */   private <K> TypeRewriteRule fixChoiceTypes(TaggedChoice.TaggedChoiceType<K> inputChoiceType, TaggedChoice.TaggedChoiceType<?> outputChoiceType) {
/* 30 */     if (inputChoiceType.getKeyType() != outputChoiceType.getKeyType()) {
/* 31 */       throw new IllegalStateException("Could not inject: key type is not the same");
/*    */     }
/* 33 */     TaggedChoice.TaggedChoiceType<K> taggedChoiceType = (TaggedChoice.TaggedChoiceType)outputChoiceType; return fixTypeEverywhere(this.name, (Type)inputChoiceType, (Type)taggedChoiceType, dynamicOps -> ());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\ChoiceTypesFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
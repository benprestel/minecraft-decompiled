/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.datafixers.types.templates.TaggedChoice;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import java.util.Locale;
/*    */ import java.util.Objects;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
/*    */ 
/*    */ public abstract class EntityRenameFix extends DataFix {
/*    */   public EntityRenameFix(String name, Schema outputSchema, boolean changesType) {
/* 19 */     super(outputSchema, changesType);
/* 20 */     this.name = name;
/*    */   }
/*    */ 
/*    */   
/*    */   public TypeRewriteRule makeRule() {
/* 25 */     TaggedChoice.TaggedChoiceType<String> taggedChoiceType = getInputSchema().findChoiceType(TypeReferences.ENTITY);
/* 26 */     TaggedChoice.TaggedChoiceType<String> taggedChoiceType2 = getOutputSchema().findChoiceType(TypeReferences.ENTITY);
/* 27 */     Type<Pair<String, String>> type = DSL.named(TypeReferences.ENTITY_NAME.typeName(), IdentifierNormalizingSchema.getIdentifierType());
/* 28 */     if (!Objects.equals(getOutputSchema().getType(TypeReferences.ENTITY_NAME), type)) {
/* 29 */       throw new IllegalStateException("Entity name type is not what was expected.");
/*    */     }
/* 31 */     return TypeRewriteRule.seq(fixTypeEverywhere(this.name, (Type)taggedChoiceType, (Type)taggedChoiceType2, dynamicOps -> ()), 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */         
/* 40 */         fixTypeEverywhere(this.name + " for entity name", type, dynamicOps -> ()));
/*    */   }
/*    */   
/*    */   private final String name;
/*    */   
/*    */   protected abstract String rename(String paramString);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\EntityRenameFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
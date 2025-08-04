/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.datafixers.types.templates.TaggedChoice;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import java.util.Locale;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.datafixer.FixUtil;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ import net.minecraft.util.Util;
/*    */ 
/*    */ public abstract class EntityTransformFix extends DataFix {
/*    */   protected final String name;
/*    */   
/*    */   public EntityTransformFix(String name, Schema outputSchema, boolean changesType) {
/* 21 */     super(outputSchema, changesType);
/* 22 */     this.name = name;
/*    */   }
/*    */ 
/*    */   
/*    */   public TypeRewriteRule makeRule() {
/* 27 */     TaggedChoice.TaggedChoiceType<String> taggedChoiceType = getInputSchema().findChoiceType(TypeReferences.ENTITY);
/* 28 */     TaggedChoice.TaggedChoiceType<String> taggedChoiceType2 = getOutputSchema().findChoiceType(TypeReferences.ENTITY);
/* 29 */     Function<String, Type<?>> function = Util.memoize(string -> {
/*    */           Type<?> type = (Type)taggedChoiceType.types().get(string);
/*    */           return FixUtil.withTypeChanged(type, (Type)taggedChoiceType, (Type)taggedChoiceType2);
/*    */         });
/* 33 */     return fixTypeEverywhere(this.name, (Type)taggedChoiceType, (Type)taggedChoiceType2, dynamicOps -> ());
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
/*    */   private <A> Typed<A> makeTyped(Object object, DynamicOps<?> dynamicOps, Type<A> type) {
/* 47 */     return new Typed(type, dynamicOps, object);
/*    */   }
/*    */   
/*    */   protected abstract Pair<String, Typed<?>> transform(String paramString, Typed<?> paramTyped);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\EntityTransformFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
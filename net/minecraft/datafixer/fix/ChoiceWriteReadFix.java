/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.OpticFinder;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import net.minecraft.datafixer.FixUtil;
/*    */ import net.minecraft.util.Util;
/*    */ 
/*    */ public abstract class ChoiceWriteReadFix
/*    */   extends DataFix {
/*    */   private final String name;
/*    */   private final String choiceName;
/*    */   private final DSL.TypeReference type;
/*    */   
/*    */   public ChoiceWriteReadFix(Schema schema, boolean bl, String string, DSL.TypeReference typeReference, String string2) {
/* 21 */     super(schema, bl);
/* 22 */     this.name = string;
/* 23 */     this.type = typeReference;
/* 24 */     this.choiceName = string2;
/*    */   }
/*    */ 
/*    */   
/*    */   public TypeRewriteRule makeRule() {
/* 29 */     Type<?> type = getInputSchema().getType(this.type);
/* 30 */     Type<?> type2 = getInputSchema().getChoiceType(this.type, this.choiceName);
/* 31 */     Type<?> type3 = getOutputSchema().getType(this.type);
/* 32 */     OpticFinder<?> opticFinder = DSL.namedChoice(this.choiceName, type2);
/* 33 */     Type<?> type4 = FixUtil.withTypeChanged(type, type, type3);
/* 34 */     return makeRule(type, type3, type4, opticFinder);
/*    */   }
/*    */   
/*    */   private <S, T, A> TypeRewriteRule makeRule(Type<S> type, Type<T> outputType, Type<?> type2, OpticFinder<A> opticFinder) {
/* 38 */     return fixTypeEverywhereTyped(this.name, type, outputType, typed -> {
/*    */           if (typed.getOptional(opticFinder).isEmpty())
/*    */             return FixUtil.withType(type, typed); 
/*    */           Typed<?> typed2 = FixUtil.withType(type2, typed);
/*    */           return Util.apply(typed2, type, this::transform);
/*    */         });
/*    */   }
/*    */   
/*    */   protected abstract <T> Dynamic<T> transform(Dynamic<T> paramDynamic);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\ChoiceWriteReadFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
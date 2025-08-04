/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.OpticFinder;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import java.util.function.Function;
/*    */ import java.util.function.UnaryOperator;
/*    */ import net.minecraft.datafixer.FixUtil;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ import net.minecraft.util.Util;
/*    */ 
/*    */ public class ArrowStoredWeaponFix extends DataFix {
/*    */   public ArrowStoredWeaponFix(Schema outputSchema) {
/* 18 */     super(outputSchema, true);
/*    */   }
/*    */ 
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 23 */     Type<?> type = getInputSchema().getType(TypeReferences.ENTITY);
/* 24 */     Type<?> type2 = getOutputSchema().getType(TypeReferences.ENTITY);
/*    */     
/* 26 */     return fixTypeEverywhereTyped("Fix Arrow stored weapon", type, type2, FixUtil.compose(new Function[] { fixFor("minecraft:arrow"), fixFor("minecraft:spectral_arrow") }));
/*    */   }
/*    */ 
/*    */   
/*    */   private Function<Typed<?>, Typed<?>> fixFor(String entityId) {
/* 31 */     Type<?> type = getInputSchema().getChoiceType(TypeReferences.ENTITY, entityId);
/* 32 */     Type<?> type2 = getOutputSchema().getChoiceType(TypeReferences.ENTITY, entityId);
/* 33 */     return method_59912(entityId, type, type2);
/*    */   }
/*    */   
/*    */   private static <T> Function<Typed<?>, Typed<?>> method_59912(String name, Type<?> type, Type<T> type2) {
/* 37 */     OpticFinder<?> opticFinder = DSL.namedChoice(name, type);
/* 38 */     return typed -> typed.updateTyped(opticFinder, type, ());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\ArrowStoredWeaponFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
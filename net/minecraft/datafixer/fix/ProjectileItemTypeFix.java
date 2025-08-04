/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.google.common.collect.ImmutableMap;
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.OpticFinder;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.Map;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.datafixer.FixUtil;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ import net.minecraft.util.Util;
/*    */ 
/*    */ public class ProjectileItemTypeFix
/*    */   extends DataFix {
/*    */   public ProjectileItemTypeFix(Schema outputSchema) {
/* 21 */     super(outputSchema, true);
/*    */   }
/*    */   private static final String EMPTY_ID = "minecraft:empty";
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 26 */     Type<?> type = getInputSchema().getType(TypeReferences.ENTITY);
/* 27 */     Type<?> type2 = getOutputSchema().getType(TypeReferences.ENTITY);
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 32 */     return fixTypeEverywhereTyped("Fix AbstractArrow item type", type, type2, FixUtil.compose(new Function[] {
/* 33 */             createFixApplier("minecraft:trident", ProjectileItemTypeFix::fixTrident), 
/* 34 */             createFixApplier("minecraft:arrow", ProjectileItemTypeFix::fixArrow), 
/* 35 */             createFixApplier("minecraft:spectral_arrow", ProjectileItemTypeFix::fixSpectralArrow)
/*    */           }));
/*    */   }
/*    */ 
/*    */   
/*    */   private Function<Typed<?>, Typed<?>> createFixApplier(String id, Fixer<?> fixer) {
/* 41 */     Type<?> type = getInputSchema().getChoiceType(TypeReferences.ENTITY, id);
/* 42 */     Type<?> type2 = getOutputSchema().getChoiceType(TypeReferences.ENTITY, id);
/* 43 */     return createFixApplier(id, fixer, type, type2);
/*    */   }
/*    */   
/*    */   private static <T> Function<Typed<?>, Typed<?>> createFixApplier(String id, Fixer<?> fixer, Type<?> inputType, Type<T> outputType) {
/* 47 */     OpticFinder<?> opticFinder = DSL.namedChoice(id, inputType); Fixer<T> fixer2 = (Fixer)fixer;
/* 48 */     return typed -> typed.updateTyped(opticFinder, type, ());
/*    */   }
/*    */   
/*    */   private static <T> Typed<T> fixArrow(Typed<?> typed, Type<T> type) {
/* 52 */     return Util.apply(typed, type, data -> data.set("item", createStack(data, getArrowId(data))));
/*    */   }
/*    */   
/*    */   private static String getArrowId(Dynamic<?> arrowData) {
/* 56 */     return arrowData.get("Potion").asString("minecraft:empty").equals("minecraft:empty") ? "minecraft:arrow" : "minecraft:tipped_arrow";
/*    */   }
/*    */   
/*    */   private static <T> Typed<T> fixSpectralArrow(Typed<?> typed, Type<T> type) {
/* 60 */     return Util.apply(typed, type, data -> data.set("item", createStack(data, "minecraft:spectral_arrow")));
/*    */   }
/*    */ 
/*    */   
/*    */   private static Dynamic<?> createStack(Dynamic<?> projectileData, String id) {
/* 65 */     return projectileData.createMap((Map)ImmutableMap.of(projectileData.createString("id"), projectileData.createString(id), projectileData.createString("Count"), projectileData.createInt(1)));
/*    */   }
/*    */ 
/*    */   
/*    */   private static <T> Typed<T> fixTrident(Typed<?> typed, Type<T> type) {
/* 70 */     return new Typed(type, typed.getOps(), typed.getValue());
/*    */   }
/*    */   
/*    */   private static interface Fixer<F> {
/*    */     Typed<F> fix(Typed<?> param1Typed, Type<F> param1Type);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\ProjectileItemTypeFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
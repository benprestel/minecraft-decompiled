/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.google.common.collect.Lists;
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.OpticFinder;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.datafixers.util.Either;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import com.mojang.datafixers.util.Unit;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class FurnaceRecipesFix extends DataFix {
/*    */   public FurnaceRecipesFix(Schema schema, boolean bl) {
/* 21 */     super(schema, bl);
/*    */   }
/*    */ 
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 26 */     return updateBlockEntities(getOutputSchema().getTypeRaw(TypeReferences.RECIPE));
/*    */   }
/*    */   
/*    */   private <R> TypeRewriteRule updateBlockEntities(Type<R> recipeType) {
/* 30 */     Type<Pair<Either<Pair<List<Pair<R, Integer>>, Dynamic<?>>, Unit>, Dynamic<?>>> type = DSL.and(
/* 31 */         DSL.optional((Type)DSL.field("RecipesUsed", DSL.and((Type)DSL.compoundList(recipeType, DSL.intType()), DSL.remainderType()))), DSL.remainderType());
/*    */     
/* 33 */     OpticFinder<?> opticFinder = DSL.namedChoice("minecraft:furnace", getInputSchema().getChoiceType(TypeReferences.BLOCK_ENTITY, "minecraft:furnace"));
/*    */     
/* 35 */     OpticFinder<?> opticFinder2 = DSL.namedChoice("minecraft:blast_furnace", getInputSchema().getChoiceType(TypeReferences.BLOCK_ENTITY, "minecraft:blast_furnace"));
/*    */     
/* 37 */     OpticFinder<?> opticFinder3 = DSL.namedChoice("minecraft:smoker", getInputSchema().getChoiceType(TypeReferences.BLOCK_ENTITY, "minecraft:smoker"));
/* 38 */     Type<?> type2 = getOutputSchema().getChoiceType(TypeReferences.BLOCK_ENTITY, "minecraft:furnace");
/* 39 */     Type<?> type3 = getOutputSchema().getChoiceType(TypeReferences.BLOCK_ENTITY, "minecraft:blast_furnace");
/* 40 */     Type<?> type4 = getOutputSchema().getChoiceType(TypeReferences.BLOCK_ENTITY, "minecraft:smoker");
/* 41 */     Type<?> type5 = getInputSchema().getType(TypeReferences.BLOCK_ENTITY);
/* 42 */     Type<?> type6 = getOutputSchema().getType(TypeReferences.BLOCK_ENTITY);
/* 43 */     return fixTypeEverywhereTyped("FurnaceRecipesFix", type5, type6, blockEntityTyped -> blockEntityTyped.updateTyped(opticFinder, type, ()).updateTyped(opticFinder2, type4, ()).updateTyped(opticFinder3, type5, ()));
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
/*    */   private <R> Typed<?> updateBlockEntityData(Type<R> recipeType, Type<Pair<Either<Pair<List<Pair<R, Integer>>, Dynamic<?>>, Unit>, Dynamic<?>>> recipesUsedType, Typed<?> smelterTyped) {
/* 56 */     Dynamic<?> dynamic = (Dynamic)smelterTyped.getOrCreate(DSL.remainderFinder());
/* 57 */     int i = dynamic.get("RecipesUsedSize").asInt(0);
/* 58 */     dynamic = dynamic.remove("RecipesUsedSize");
/* 59 */     List<Pair<R, Integer>> list = Lists.newArrayList();
/*    */     
/* 61 */     for (int j = 0; j < i; j++) {
/* 62 */       String string = "RecipeLocation" + j;
/* 63 */       String string2 = "RecipeAmount" + j;
/* 64 */       Optional<? extends Dynamic<?>> optional = dynamic.get(string).result();
/* 65 */       int k = dynamic.get(string2).asInt(0);
/* 66 */       if (k > 0) {
/* 67 */         optional.ifPresent(dynamic -> {
/*    */               Optional<? extends Pair<R, ? extends Dynamic<?>>> optional = type.read(dynamic).result();
/*    */               
/*    */               optional.ifPresent(());
/*    */             });
/*    */       }
/* 73 */       dynamic = dynamic.remove(string).remove(string2);
/*    */     } 
/*    */     
/* 76 */     return smelterTyped.set(DSL.remainderFinder(), recipesUsedType, Pair.of(Either.left(Pair.of(list, dynamic.emptyMap())), dynamic));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\FurnaceRecipesFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
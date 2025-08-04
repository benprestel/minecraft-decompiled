/*    */ package net.minecraft.datafixer.fix;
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
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class HorseChestIndexingFix extends DataFix {
/*    */   public HorseChestIndexingFix(Schema outputSchema) {
/* 17 */     super(outputSchema, false);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 23 */     OpticFinder<Pair<String, Pair<Either<Pair<String, String>, Unit>, Pair<Either<?, Unit>, Dynamic<?>>>>> opticFinder = DSL.typeFinder(getInputSchema().getType(TypeReferences.ITEM_STACK));
/*    */     
/* 25 */     Type<?> type = getInputSchema().getType(TypeReferences.ENTITY);
/* 26 */     return TypeRewriteRule.seq(
/* 27 */         fixIndexing(opticFinder, type, "minecraft:llama"), new TypeRewriteRule[] {
/* 28 */           fixIndexing(opticFinder, type, "minecraft:trader_llama"), 
/* 29 */           fixIndexing(opticFinder, type, "minecraft:mule"), 
/* 30 */           fixIndexing(opticFinder, type, "minecraft:donkey")
/*    */         });
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private TypeRewriteRule fixIndexing(OpticFinder<Pair<String, Pair<Either<Pair<String, String>, Unit>, Pair<Either<?, Unit>, Dynamic<?>>>>> itemStackOpticFinder, Type<?> entityType, String entityId) {
/* 39 */     Type<?> type = getInputSchema().getChoiceType(TypeReferences.ENTITY, entityId);
/* 40 */     OpticFinder<?> opticFinder = DSL.namedChoice(entityId, type);
/* 41 */     OpticFinder<?> opticFinder2 = type.findField("Items");
/* 42 */     return fixTypeEverywhereTyped("Fix non-zero indexing in chest horse type " + entityId, entityType, entityTyped -> entityTyped.updateTyped(opticFinder, ()));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\HorseChestIndexingFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.OpticFinder;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Predicate;
/*    */ import java.util.function.UnaryOperator;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
/*    */ 
/*    */ public abstract class ItemNbtFix extends DataFix {
/*    */   private final String name;
/*    */   private final Predicate<String> itemIdPredicate;
/*    */   
/*    */   public ItemNbtFix(Schema outputSchema, String name, Predicate<String> itemIdPredicate) {
/* 22 */     super(outputSchema, false);
/* 23 */     this.name = name;
/* 24 */     this.itemIdPredicate = itemIdPredicate;
/*    */   }
/*    */ 
/*    */   
/*    */   public final TypeRewriteRule makeRule() {
/* 29 */     Type<?> type = getInputSchema().getType(TypeReferences.ITEM_STACK);
/* 30 */     return fixTypeEverywhereTyped(this.name, type, fixNbt(type, this.itemIdPredicate, this::fix));
/*    */   }
/*    */ 
/*    */   
/*    */   public static UnaryOperator<Typed<?>> fixNbt(Type<?> itemStackType, Predicate<String> itemIdPredicate, UnaryOperator<Typed<?>> nbtFixer) {
/* 35 */     OpticFinder<Pair<String, String>> opticFinder = DSL.fieldFinder("id", DSL.named(TypeReferences.ITEM_NAME.typeName(), IdentifierNormalizingSchema.getIdentifierType()));
/*    */     
/* 37 */     OpticFinder<?> opticFinder2 = itemStackType.findField("tag");
/* 38 */     return itemStackTyped -> {
/*    */         Optional<Pair<String, String>> optional = itemStackTyped.getOptional(opticFinder);
/* 40 */         return (optional.isPresent() && predicate.test((String)((Pair)optional.get()).getSecond())) ? itemStackTyped.updateTyped(opticFinder2, unaryOperator) : itemStackTyped;
/*    */       };
/*    */   }
/*    */   
/*    */   protected abstract Typed<?> fix(Typed<?> paramTyped);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\ItemNbtFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
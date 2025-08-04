/*    */ package net.minecraft.datafixer.fix;
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.OpticFinder;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.Map;
/*    */ import java.util.Objects;
/*    */ import java.util.function.Function;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
/*    */ 
/*    */ public class RenameEnchantmentFix extends DataFix {
/*    */   final String name;
/*    */   
/*    */   public RenameEnchantmentFix(Schema outputSchema, String name, Map<String, String> oldToNewIds) {
/* 20 */     super(outputSchema, false);
/* 21 */     this.name = name;
/* 22 */     this.oldToNewIds = oldToNewIds;
/*    */   }
/*    */   final Map<String, String> oldToNewIds;
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 27 */     Type<?> type = getInputSchema().getType(TypeReferences.ITEM_STACK);
/* 28 */     OpticFinder<?> opticFinder = type.findField("tag");
/*    */     
/* 30 */     return fixTypeEverywhereTyped(this.name, type, itemStackTyped -> itemStackTyped.updateTyped(opticFinder, ()));
/*    */   }
/*    */ 
/*    */   
/*    */   private Dynamic<?> fixIds(Dynamic<?> itemTagDynamic) {
/* 35 */     itemTagDynamic = fixIds(itemTagDynamic, "Enchantments");
/* 36 */     return fixIds(itemTagDynamic, "StoredEnchantments");
/*    */   }
/*    */   
/*    */   private Dynamic<?> fixIds(Dynamic<?> itemTagDynamic, String enchantmentsKey) {
/* 40 */     return itemTagDynamic.update(enchantmentsKey, enchantmentsDynamic -> {
/*    */           Objects.requireNonNull(enchantmentsDynamic);
/*    */           return (Dynamic)enchantmentsDynamic.asStreamOpt().map(()).map(enchantmentsDynamic::createList).mapOrElse(Function.identity(), ());
/*    */         });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\RenameEnchantmentFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
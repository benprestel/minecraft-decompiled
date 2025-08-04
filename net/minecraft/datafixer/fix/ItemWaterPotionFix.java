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
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
/*    */ 
/*    */ public class ItemWaterPotionFix extends DataFix {
/*    */   public ItemWaterPotionFix(Schema schema, boolean bl) {
/* 18 */     super(schema, bl);
/*    */   }
/*    */ 
/*    */   
/*    */   public TypeRewriteRule makeRule() {
/* 23 */     Type<?> type = getInputSchema().getType(TypeReferences.ITEM_STACK);
/*    */     
/* 25 */     OpticFinder<Pair<String, String>> opticFinder = DSL.fieldFinder("id", DSL.named(TypeReferences.ITEM_NAME.typeName(), IdentifierNormalizingSchema.getIdentifierType()));
/*    */     
/* 27 */     OpticFinder<?> opticFinder2 = type.findField("tag");
/* 28 */     return fixTypeEverywhereTyped("ItemWaterPotionFix", type, itemStackTyped -> {
/*    */           Optional<Pair<String, String>> optional = itemStackTyped.getOptional(opticFinder);
/*    */           if (optional.isPresent()) {
/*    */             String string = (String)((Pair)optional.get()).getSecond();
/*    */             if ("minecraft:potion".equals(string) || "minecraft:splash_potion".equals(string) || "minecraft:lingering_potion".equals(string) || "minecraft:tipped_arrow".equals(string)) {
/*    */               Typed<?> typed = itemStackTyped.getOrCreateTyped(opticFinder2);
/*    */               Dynamic<?> dynamic = (Dynamic)typed.get(DSL.remainderFinder());
/*    */               if (dynamic.get("Potion").asString().result().isEmpty())
/*    */                 dynamic = dynamic.set("Potion", dynamic.createString("minecraft:water")); 
/*    */               return itemStackTyped.set(opticFinder2, typed.set(DSL.remainderFinder(), dynamic));
/*    */             } 
/*    */           } 
/*    */           return itemStackTyped;
/*    */         });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\ItemWaterPotionFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
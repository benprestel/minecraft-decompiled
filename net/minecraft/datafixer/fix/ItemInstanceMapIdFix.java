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
/*    */ import java.util.Objects;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
/*    */ 
/*    */ public class ItemInstanceMapIdFix extends DataFix {
/*    */   public ItemInstanceMapIdFix(Schema schema, boolean bl) {
/* 19 */     super(schema, bl);
/*    */   }
/*    */ 
/*    */   
/*    */   public TypeRewriteRule makeRule() {
/* 24 */     Type<?> type = getInputSchema().getType(TypeReferences.ITEM_STACK);
/*    */     
/* 26 */     OpticFinder<Pair<String, String>> opticFinder = DSL.fieldFinder("id", DSL.named(TypeReferences.ITEM_NAME.typeName(), IdentifierNormalizingSchema.getIdentifierType()));
/*    */     
/* 28 */     OpticFinder<?> opticFinder2 = type.findField("tag");
/* 29 */     return fixTypeEverywhereTyped("ItemInstanceMapIdFix", type, itemStack -> {
/*    */           Optional<Pair<String, String>> optional = itemStack.getOptional(opticFinder);
/*    */           if (optional.isPresent() && Objects.equals(((Pair)optional.get()).getSecond(), "minecraft:filled_map")) {
/*    */             Dynamic<?> dynamic = (Dynamic)itemStack.get(DSL.remainderFinder());
/*    */             Typed<?> typed = itemStack.getOrCreateTyped(opticFinder2);
/*    */             Dynamic<?> dynamic2 = (Dynamic)typed.get(DSL.remainderFinder());
/*    */             dynamic2 = dynamic2.set("map", dynamic2.createInt(dynamic.get("Damage").asInt(0)));
/*    */             return itemStack.set(opticFinder2, typed.set(DSL.remainderFinder(), dynamic2));
/*    */           } 
/*    */           return itemStack;
/*    */         });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\ItemInstanceMapIdFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
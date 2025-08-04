/*    */ package net.minecraft.datafixer.fix;
/*    */ import com.google.common.collect.ImmutableMap;
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.OpticFinder;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.Map;
/*    */ import java.util.Objects;
/*    */ import java.util.Optional;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
/*    */ 
/*    */ public class ItemBannerColorFix extends DataFix {
/*    */   public ItemBannerColorFix(Schema schema, boolean bl) {
/* 21 */     super(schema, bl);
/*    */   }
/*    */ 
/*    */   
/*    */   public TypeRewriteRule makeRule() {
/* 26 */     Type<?> type = getInputSchema().getType(TypeReferences.ITEM_STACK);
/*    */     
/* 28 */     OpticFinder<Pair<String, String>> opticFinder = DSL.fieldFinder("id", DSL.named(TypeReferences.ITEM_NAME.typeName(), IdentifierNormalizingSchema.getIdentifierType()));
/*    */     
/* 30 */     OpticFinder<?> opticFinder2 = type.findField("tag");
/* 31 */     OpticFinder<?> opticFinder3 = opticFinder2.type().findField("BlockEntityTag");
/* 32 */     return fixTypeEverywhereTyped("ItemBannerColorFix", type, itemStackTyped -> {
/*    */           Optional<Pair<String, String>> optional = itemStackTyped.getOptional(opticFinder);
/*    */           if (optional.isPresent() && Objects.equals(((Pair)optional.get()).getSecond(), "minecraft:banner")) {
/*    */             Dynamic<?> dynamic = (Dynamic)itemStackTyped.get(DSL.remainderFinder());
/*    */             Optional<? extends Typed<?>> optional2 = itemStackTyped.getOptionalTyped(opticFinder2);
/*    */             if (optional2.isPresent()) {
/*    */               Typed<?> typed = optional2.get();
/*    */               Optional<? extends Typed<?>> optional3 = typed.getOptionalTyped(opticFinder3);
/*    */               if (optional3.isPresent()) {
/*    */                 Typed<?> typed2 = optional3.get();
/*    */                 Dynamic<?> dynamic2 = (Dynamic)typed.get(DSL.remainderFinder());
/*    */                 Dynamic<?> dynamic3 = (Dynamic)typed2.getOrCreate(DSL.remainderFinder());
/*    */                 if (dynamic3.get("Base").asNumber().result().isPresent()) {
/*    */                   dynamic = dynamic.set("Damage", dynamic.createShort((short)(dynamic3.get("Base").asInt(0) & 0xF)));
/*    */                   Optional<? extends Dynamic<?>> optional4 = dynamic2.get("display").result();
/*    */                   if (optional4.isPresent()) {
/*    */                     Dynamic<?> dynamic4 = optional4.get();
/*    */                     Dynamic<?> dynamic5 = dynamic4.createMap((Map)ImmutableMap.of(dynamic4.createString("Lore"), dynamic4.createList(Stream.of(dynamic4.createString("(+NBT")))));
/*    */                     if (Objects.equals(dynamic4, dynamic5))
/*    */                       return itemStackTyped.set(DSL.remainderFinder(), dynamic); 
/*    */                   } 
/*    */                   dynamic3.remove("Base");
/*    */                   return itemStackTyped.set(DSL.remainderFinder(), dynamic).set(opticFinder2, typed.set(opticFinder3, typed2.set(DSL.remainderFinder(), dynamic3)));
/*    */                 } 
/*    */               } 
/*    */             } 
/*    */             return itemStackTyped.set(DSL.remainderFinder(), dynamic);
/*    */           } 
/*    */           return itemStackTyped;
/*    */         });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\ItemBannerColorFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
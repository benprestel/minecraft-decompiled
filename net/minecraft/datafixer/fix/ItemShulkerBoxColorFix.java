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
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ItemShulkerBoxColorFix
/*    */   extends DataFix
/*    */ {
/*    */   public static final String[] COLORED_SHULKER_BOX_IDS = new String[] { 
/*    */       "minecraft:white_shulker_box", "minecraft:orange_shulker_box", "minecraft:magenta_shulker_box", "minecraft:light_blue_shulker_box", "minecraft:yellow_shulker_box", "minecraft:lime_shulker_box", "minecraft:pink_shulker_box", "minecraft:gray_shulker_box", "minecraft:silver_shulker_box", "minecraft:cyan_shulker_box", 
/*    */       "minecraft:purple_shulker_box", "minecraft:blue_shulker_box", "minecraft:brown_shulker_box", "minecraft:green_shulker_box", "minecraft:red_shulker_box", "minecraft:black_shulker_box" };
/*    */   
/*    */   public ItemShulkerBoxColorFix(Schema schema, boolean bl) {
/* 38 */     super(schema, bl);
/*    */   }
/*    */ 
/*    */   
/*    */   public TypeRewriteRule makeRule() {
/* 43 */     Type<?> type = getInputSchema().getType(TypeReferences.ITEM_STACK);
/*    */     
/* 45 */     OpticFinder<Pair<String, String>> opticFinder = DSL.fieldFinder("id", DSL.named(TypeReferences.ITEM_NAME.typeName(), IdentifierNormalizingSchema.getIdentifierType()));
/*    */     
/* 47 */     OpticFinder<?> opticFinder2 = type.findField("tag");
/* 48 */     OpticFinder<?> opticFinder3 = opticFinder2.type().findField("BlockEntityTag");
/* 49 */     return fixTypeEverywhereTyped("ItemShulkerBoxColorFix", type, itemStack -> {
/*    */           Optional<Pair<String, String>> optional = itemStack.getOptional(opticFinder);
/*    */           if (optional.isPresent() && Objects.equals(((Pair)optional.get()).getSecond(), "minecraft:shulker_box")) {
/*    */             Optional<? extends Typed<?>> optional2 = itemStack.getOptionalTyped(opticFinder2);
/*    */             if (optional2.isPresent()) {
/*    */               Typed<?> typed = optional2.get();
/*    */               Optional<? extends Typed<?>> optional3 = typed.getOptionalTyped(opticFinder3);
/*    */               if (optional3.isPresent()) {
/*    */                 Typed<?> typed2 = optional3.get();
/*    */                 Dynamic<?> dynamic = (Dynamic)typed2.get(DSL.remainderFinder());
/*    */                 int i = dynamic.get("Color").asInt(0);
/*    */                 dynamic.remove("Color");
/*    */                 return itemStack.set(opticFinder2, typed.set(opticFinder3, typed2.set(DSL.remainderFinder(), dynamic))).set(opticFinder, Pair.of(TypeReferences.ITEM_NAME.typeName(), COLORED_SHULKER_BOX_IDS[i % 16]));
/*    */               } 
/*    */             } 
/*    */           } 
/*    */           return itemStack;
/*    */         });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\ItemShulkerBoxColorFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
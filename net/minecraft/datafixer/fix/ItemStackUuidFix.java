/*    */ package net.minecraft.datafixer.fix;
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.OpticFinder;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
/*    */ 
/*    */ public class ItemStackUuidFix extends AbstractUuidFix {
/*    */   public ItemStackUuidFix(Schema outputSchema) {
/* 14 */     super(outputSchema, TypeReferences.ITEM_STACK);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public TypeRewriteRule makeRule() {
/* 20 */     OpticFinder<Pair<String, String>> opticFinder = DSL.fieldFinder("id", DSL.named(TypeReferences.ITEM_NAME.typeName(), IdentifierNormalizingSchema.getIdentifierType()));
/*    */     
/* 22 */     return fixTypeEverywhereTyped("ItemStackUUIDFix", getInputSchema().getType(this.typeReference), itemStackTyped -> {
/*    */           OpticFinder<?> opticFinder2 = itemStackTyped.getType().findField("tag");
/*    */           return itemStackTyped.updateTyped(opticFinder2, ());
/*    */         });
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private Dynamic<?> fixAttributeModifiers(Dynamic<?> tagDynamic) {
/* 36 */     return tagDynamic.update("AttributeModifiers", attributeModifiersDynamic -> dynamic.createList(attributeModifiersDynamic.asStream().map(())));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private Dynamic<?> fixSkullOwner(Dynamic<?> tagDynamic) {
/* 45 */     return tagDynamic.update("SkullOwner", skullOwner -> (Dynamic)updateStringUuid(skullOwner, "Id", "Id").orElse(skullOwner));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\ItemStackUuidFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
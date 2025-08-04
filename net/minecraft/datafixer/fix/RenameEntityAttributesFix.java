/*    */ package net.minecraft.datafixer.fix;
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.DataFix;
/*    */ import com.mojang.datafixers.DataFixUtils;
/*    */ import com.mojang.datafixers.OpticFinder;
/*    */ import com.mojang.datafixers.TypeRewriteRule;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.serialization.Dynamic;
/*    */ import java.util.Objects;
/*    */ import java.util.function.UnaryOperator;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ 
/*    */ public class RenameEntityAttributesFix extends DataFix {
/*    */   private final String description;
/*    */   
/*    */   public RenameEntityAttributesFix(Schema outputSchema, String description, UnaryOperator<String> renames) {
/* 20 */     super(outputSchema, false);
/* 21 */     this.description = description;
/* 22 */     this.renames = renames;
/*    */   }
/*    */   private final UnaryOperator<String> renames;
/*    */   
/*    */   protected TypeRewriteRule makeRule() {
/* 27 */     Type<?> type = getInputSchema().getType(TypeReferences.ITEM_STACK);
/* 28 */     OpticFinder<?> opticFinder = type.findField("tag");
/* 29 */     return TypeRewriteRule.seq(
/* 30 */         fixTypeEverywhereTyped(this.description + " (ItemStack)", type, itemStackTyped -> itemStackTyped.updateTyped(opticFinder, this::updateAttributeModifiers)), new TypeRewriteRule[] {
/*    */ 
/*    */           
/* 33 */           fixTypeEverywhereTyped(this.description + " (Entity)", getInputSchema().getType(TypeReferences.ENTITY), this::updateEntityAttributes), 
/* 34 */           fixTypeEverywhereTyped(this.description + " (Player)", getInputSchema().getType(TypeReferences.PLAYER), this::updateEntityAttributes)
/*    */         });
/*    */   }
/*    */   
/*    */   private Dynamic<?> updateAttributeName(Dynamic<?> attributeNameDynamic) {
/* 39 */     Objects.requireNonNull(attributeNameDynamic); return (Dynamic)DataFixUtils.orElse(attributeNameDynamic.asString().result().map(this.renames).map(attributeNameDynamic::createString), attributeNameDynamic);
/*    */   }
/*    */   
/*    */   private Typed<?> updateAttributeModifiers(Typed<?> tagTyped) {
/* 43 */     return tagTyped.update(DSL.remainderFinder(), tagDynamic -> tagDynamic.update("AttributeModifiers", ()));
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private Typed<?> updateEntityAttributes(Typed<?> entityTyped) {
/* 61 */     return entityTyped.update(DSL.remainderFinder(), entityDynamic -> entityDynamic.update("Attributes", ()));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\RenameEntityAttributesFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
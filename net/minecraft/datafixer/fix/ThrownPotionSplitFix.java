/*    */ package net.minecraft.datafixer.fix;
/*    */ 
/*    */ import com.google.common.base.Supplier;
/*    */ import com.google.common.base.Suppliers;
/*    */ import com.mojang.datafixers.DSL;
/*    */ import com.mojang.datafixers.OpticFinder;
/*    */ import com.mojang.datafixers.Typed;
/*    */ import com.mojang.datafixers.schemas.Schema;
/*    */ import com.mojang.datafixers.types.Type;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.datafixer.FixUtil;
/*    */ import net.minecraft.datafixer.TypeReferences;
/*    */ import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ThrownPotionSplitFix
/*    */   extends EntityTransformFix
/*    */ {
/*    */   private final Supplier<class_10681> field_56251;
/*    */   
/*    */   public ThrownPotionSplitFix(Schema schema) {
/* 29 */     super("ThrownPotionSplitFix", schema, true); this.field_56251 = (Supplier<class_10681>)Suppliers.memoize(() -> {
/*    */           Type<?> type = getInputSchema().getChoiceType(TypeReferences.ENTITY, "minecraft:potion"); Type<?> type2 = FixUtil.withTypeChanged(type, getInputSchema().getType(TypeReferences.ENTITY), getOutputSchema().getType(TypeReferences.ENTITY));
/*    */           OpticFinder<?> opticFinder = type2.findField("Item");
/*    */           OpticFinder<Pair<String, String>> opticFinder2 = DSL.fieldFinder("id", DSL.named(TypeReferences.ITEM_NAME.typeName(), IdentifierNormalizingSchema.getIdentifierType()));
/*    */           return (Supplier)new class_10681(opticFinder, opticFinder2);
/* 34 */         }); } protected Pair<String, Typed<?>> transform(String choice, Typed<?> entityTyped) { if (!choice.equals("minecraft:potion")) {
/* 35 */       return Pair.of(choice, entityTyped);
/*    */     }
/* 37 */     String string = ((class_10681)this.field_56251.get()).method_67102(entityTyped);
/* 38 */     return "minecraft:lingering_potion".equals(string) ? Pair.of("minecraft:lingering_potion", entityTyped) : Pair.of("minecraft:splash_potion", entityTyped); }
/*    */ 
/*    */   
/*    */   private static final class class_10681 extends Record { private final OpticFinder<?> itemFinder;
/*    */     
/*    */     public String method_67102(Typed<?> typed) {
/* 44 */       return typed.getOptionalTyped(this.itemFinder)
/* 45 */         .flatMap(typed -> typed.getOptional(this.itemIdFinder))
/* 46 */         .map(Pair::getSecond)
/* 47 */         .map(IdentifierNormalizingSchema::normalize)
/* 48 */         .orElse("");
/*    */     }
/*    */     
/*    */     private final OpticFinder<Pair<String, String>> itemIdFinder;
/*    */     
/*    */     class_10681(OpticFinder<?> opticFinder, OpticFinder<Pair<String, String>> opticFinder2) {
/*    */       this.itemFinder = opticFinder;
/*    */       this.itemIdFinder = opticFinder2;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/datafixer/fix/ThrownPotionSplitFix$class_10681;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/datafixer/fix/ThrownPotionSplitFix$class_10681;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/datafixer/fix/ThrownPotionSplitFix$class_10681;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/datafixer/fix/ThrownPotionSplitFix$class_10681;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/datafixer/fix/ThrownPotionSplitFix$class_10681;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/datafixer/fix/ThrownPotionSplitFix$class_10681;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public OpticFinder<?> itemFinder() {
/*    */       return this.itemFinder;
/*    */     }
/*    */     
/*    */     public OpticFinder<Pair<String, String>> itemIdFinder() {
/*    */       return this.itemIdFinder;
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\fix\ThrownPotionSplitFix.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
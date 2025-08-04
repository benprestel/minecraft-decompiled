/*    */ package net.minecraft.predicate.item;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function5;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.component.type.AttributeModifierSlot;
/*    */ import net.minecraft.component.type.AttributeModifiersComponent;
/*    */ import net.minecraft.entity.attribute.EntityAttribute;
/*    */ import net.minecraft.entity.attribute.EntityAttributeModifier;
/*    */ import net.minecraft.predicate.NumberRange;
/*    */ import net.minecraft.predicate.collection.CollectionPredicate;
/*    */ import net.minecraft.registry.RegistryCodecs;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntryList;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public final class AttributeModifiersPredicate extends Record implements ComponentSubPredicate<AttributeModifiersComponent> {
/*    */   private final Optional<CollectionPredicate<AttributeModifiersComponent.Entry, AttributeModifierPredicate>> modifiers;
/*    */   public static final Codec<AttributeModifiersPredicate> CODEC;
/*    */   
/*    */   static {
/* 25 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)CollectionPredicate.createCodec(AttributeModifierPredicate.CODEC).optionalFieldOf("modifiers").forGetter(AttributeModifiersPredicate::modifiers)).apply((Applicative)instance, AttributeModifiersPredicate::new));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ComponentType<AttributeModifiersComponent> getComponentType() {
/* 35 */     return DataComponentTypes.ATTRIBUTE_MODIFIERS;
/*    */   }
/*    */ 
/*    */   
/*    */   public static final class AttributeModifierPredicate
/*    */     extends Record
/*    */     implements Predicate<AttributeModifiersComponent.Entry>
/*    */   {
/*    */     private final Optional<RegistryEntryList<EntityAttribute>> attribute;
/*    */     private final Optional<Identifier> id;
/*    */     private final NumberRange.DoubleRange amount;
/*    */     private final Optional<EntityAttributeModifier.Operation> operation;
/*    */     private final Optional<AttributeModifierSlot> slot;
/*    */     
/*    */     static {
/* 50 */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)RegistryCodecs.entryList(RegistryKeys.ATTRIBUTE).optionalFieldOf("attribute").forGetter(AttributeModifierPredicate::attribute), (App)Identifier.CODEC.optionalFieldOf("id").forGetter(AttributeModifierPredicate::id), (App)NumberRange.DoubleRange.CODEC.optionalFieldOf("amount", NumberRange.DoubleRange.ANY).forGetter(AttributeModifierPredicate::amount), (App)EntityAttributeModifier.Operation.CODEC.optionalFieldOf("operation").forGetter(AttributeModifierPredicate::operation), (App)AttributeModifierSlot.CODEC.optionalFieldOf("slot").forGetter(AttributeModifierPredicate::slot)).apply((Applicative)instance, AttributeModifierPredicate::new));
/*    */     }
/*    */     public static final Codec<AttributeModifierPredicate> CODEC;
/*    */     public Optional<AttributeModifierSlot> slot() { return this.slot; }
/*    */     public Optional<EntityAttributeModifier.Operation> operation() { return this.operation; } public NumberRange.DoubleRange amount() { return this.amount; } public Optional<Identifier> id() { return this.id; } public Optional<RegistryEntryList<EntityAttribute>> attribute() {
/*    */       return this.attribute;
/*    */     } public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/item/AttributeModifiersPredicate$AttributeModifierPredicate;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/predicate/item/AttributeModifiersPredicate$AttributeModifierPredicate;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     } public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/item/AttributeModifiersPredicate$AttributeModifierPredicate;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/predicate/item/AttributeModifiersPredicate$AttributeModifierPredicate;
/*    */     } public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/item/AttributeModifiersPredicate$AttributeModifierPredicate;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/predicate/item/AttributeModifiersPredicate$AttributeModifierPredicate;
/*    */     } public boolean test(AttributeModifiersComponent.Entry entry) {
/* 63 */       if (this.attribute.isPresent() && !((RegistryEntryList)this.attribute.get()).contains(entry.attribute()))
/* 64 */         return false; 
/* 65 */       if (this.id.isPresent() && !((Identifier)this.id.get()).equals(entry.modifier().id()))
/* 66 */         return false; 
/* 67 */       if (!this.amount.test(entry.modifier().value())) {
/* 68 */         return false;
/*    */       }
/* 70 */       if (this.operation.isPresent() && this.operation.get() != entry.modifier().operation())
/* 71 */         return false; 
/* 72 */       return !(this.slot.isPresent() && this.slot.get() != entry.slot()); } public AttributeModifierPredicate(Optional<RegistryEntryList<EntityAttribute>> optional, Optional<Identifier> optional2, NumberRange.DoubleRange doubleRange, Optional<EntityAttributeModifier.Operation> optional3, Optional<AttributeModifierSlot> optional4) { this.attribute = optional; this.id = optional2; this.amount = doubleRange; this.operation = optional3; this.slot = optional4; } } public boolean test(AttributeModifiersComponent attributeModifiersComponent) { return !(this.modifiers.isPresent() && !((CollectionPredicate)this.modifiers.get()).test(attributeModifiersComponent.modifiers())); }
/*    */ 
/*    */   
/*    */   public AttributeModifiersPredicate(Optional<CollectionPredicate<AttributeModifiersComponent.Entry, AttributeModifierPredicate>> optional) {
/*    */     this.modifiers = optional;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/predicate/item/AttributeModifiersPredicate;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/item/AttributeModifiersPredicate;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/predicate/item/AttributeModifiersPredicate;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/predicate/item/AttributeModifiersPredicate;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/predicate/item/AttributeModifiersPredicate;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/predicate/item/AttributeModifiersPredicate;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Optional<CollectionPredicate<AttributeModifiersComponent.Entry, AttributeModifierPredicate>> modifiers() {
/*    */     return this.modifiers;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\item\AttributeModifiersPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
/*     */ package net.minecraft.loot.function;
/*     */ 
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function5;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import net.minecraft.component.type.AttributeModifierSlot;
/*     */ import net.minecraft.entity.attribute.EntityAttribute;
/*     */ import net.minecraft.entity.attribute.EntityAttributeModifier;
/*     */ import net.minecraft.loot.provider.number.LootNumberProvider;
/*     */ import net.minecraft.loot.provider.number.LootNumberProviderTypes;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.dynamic.Codecs;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ final class Attribute
/*     */   extends Record
/*     */ {
/*     */   final Identifier id;
/*     */   final RegistryEntry<EntityAttribute> attribute;
/*     */   final EntityAttributeModifier.Operation operation;
/*     */   final LootNumberProvider amount;
/*     */   final List<AttributeModifierSlot> slots;
/* 108 */   private static final Codec<List<AttributeModifierSlot>> EQUIPMENT_SLOT_LIST_CODEC = Codecs.nonEmptyList(Codecs.listOrSingle(AttributeModifierSlot.CODEC)); static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Identifier.CODEC.fieldOf("id").forGetter(Attribute::id), (App)EntityAttribute.CODEC.fieldOf("attribute").forGetter(Attribute::attribute), (App)EntityAttributeModifier.Operation.CODEC.fieldOf("operation").forGetter(Attribute::operation), (App)LootNumberProviderTypes.CODEC.fieldOf("amount").forGetter(Attribute::amount), (App)EQUIPMENT_SLOT_LIST_CODEC.fieldOf("slot").forGetter(Attribute::slots)).apply((Applicative)instance, Attribute::new)); }
/*     */ 
/*     */   
/*     */   public static final Codec<Attribute> CODEC;
/*     */   
/*     */   Attribute(Identifier identifier, RegistryEntry<EntityAttribute> registryEntry, EntityAttributeModifier.Operation operation, LootNumberProvider amount, List<AttributeModifierSlot> list) {
/*     */     this.id = identifier;
/*     */     this.attribute = registryEntry;
/*     */     this.operation = operation;
/*     */     this.amount = amount;
/*     */     this.slots = list;
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/loot/function/SetAttributesLootFunction$Attribute;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/loot/function/SetAttributesLootFunction$Attribute;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/loot/function/SetAttributesLootFunction$Attribute;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/loot/function/SetAttributesLootFunction$Attribute;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/loot/function/SetAttributesLootFunction$Attribute;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/loot/function/SetAttributesLootFunction$Attribute;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public Identifier id() {
/*     */     return this.id;
/*     */   }
/*     */   
/*     */   public RegistryEntry<EntityAttribute> attribute() {
/*     */     return this.attribute;
/*     */   }
/*     */   
/*     */   public EntityAttributeModifier.Operation operation() {
/*     */     return this.operation;
/*     */   }
/*     */   
/*     */   public LootNumberProvider amount() {
/*     */     return this.amount;
/*     */   }
/*     */   
/*     */   public List<AttributeModifierSlot> slots() {
/*     */     return this.slots;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\SetAttributesLootFunction$Attribute.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
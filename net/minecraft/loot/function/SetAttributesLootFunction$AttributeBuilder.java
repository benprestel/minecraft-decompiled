/*     */ package net.minecraft.loot.function;
/*     */ 
/*     */ import java.util.EnumSet;
/*     */ import java.util.List;
/*     */ import java.util.Set;
/*     */ import net.minecraft.component.type.AttributeModifierSlot;
/*     */ import net.minecraft.entity.attribute.EntityAttribute;
/*     */ import net.minecraft.entity.attribute.EntityAttributeModifier;
/*     */ import net.minecraft.loot.provider.number.LootNumberProvider;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.util.Identifier;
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
/*     */ public class AttributeBuilder
/*     */ {
/*     */   private final Identifier id;
/*     */   private final RegistryEntry<EntityAttribute> attribute;
/*     */   private final EntityAttributeModifier.Operation operation;
/*     */   private final LootNumberProvider amount;
/*     */   private final Set<AttributeModifierSlot> slots;
/*     */   
/*     */   public AttributeBuilder(Identifier id, RegistryEntry<EntityAttribute> attribute, EntityAttributeModifier.Operation operation, LootNumberProvider amount) {
/* 127 */     this.slots = EnumSet.noneOf(AttributeModifierSlot.class); this.id = id;
/* 128 */     this.attribute = attribute;
/* 129 */     this.operation = operation;
/* 130 */     this.amount = amount;
/*     */   }
/*     */   
/*     */   public AttributeBuilder slot(AttributeModifierSlot slot) {
/* 134 */     this.slots.add(slot);
/* 135 */     return this;
/*     */   }
/*     */   
/*     */   public SetAttributesLootFunction.Attribute build() {
/* 139 */     return new SetAttributesLootFunction.Attribute(this.id, this.attribute, this.operation, this.amount, List.copyOf(this.slots));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\loot\function\SetAttributesLootFunction$AttributeBuilder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
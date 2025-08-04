/*    */ package net.minecraft.item.equipment;
/*    */ 
/*    */ import java.util.Map;
/*    */ import net.minecraft.component.type.AttributeModifierSlot;
/*    */ import net.minecraft.component.type.AttributeModifiersComponent;
/*    */ import net.minecraft.entity.attribute.EntityAttributeModifier;
/*    */ import net.minecraft.entity.attribute.EntityAttributes;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.registry.tag.TagKey;
/*    */ import net.minecraft.sound.SoundEvent;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class ArmorMaterial
/*    */   extends Record
/*    */ {
/*    */   private final int durability;
/*    */   private final Map<EquipmentType, Integer> defense;
/*    */   private final int enchantmentValue;
/*    */   private final RegistryEntry<SoundEvent> equipSound;
/*    */   
/*    */   public AttributeModifiersComponent createAttributeModifiers(EquipmentType equipmentType) {
/* 32 */     int i = ((Integer)this.defense.getOrDefault(equipmentType, Integer.valueOf(0))).intValue();
/* 33 */     AttributeModifiersComponent.Builder builder = AttributeModifiersComponent.builder();
/* 34 */     AttributeModifierSlot attributeModifierSlot = AttributeModifierSlot.forEquipmentSlot(equipmentType.getEquipmentSlot());
/* 35 */     Identifier identifier = Identifier.ofVanilla("armor." + equipmentType.getName());
/* 36 */     builder.add(EntityAttributes.ARMOR, new EntityAttributeModifier(identifier, i, EntityAttributeModifier.Operation.ADD_VALUE), attributeModifierSlot);
/* 37 */     builder.add(EntityAttributes.ARMOR_TOUGHNESS, new EntityAttributeModifier(identifier, this.toughness, EntityAttributeModifier.Operation.ADD_VALUE), attributeModifierSlot);
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 42 */     if (this.knockbackResistance > 0.0F) {
/* 43 */       builder.add(EntityAttributes.KNOCKBACK_RESISTANCE, new EntityAttributeModifier(identifier, this.knockbackResistance, EntityAttributeModifier.Operation.ADD_VALUE), attributeModifierSlot);
/*    */     }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 50 */     return builder.build();
/*    */   }
/*    */   
/*    */   private final float toughness;
/*    */   private final float knockbackResistance;
/*    */   private final TagKey<Item> repairIngredient;
/*    */   private final RegistryKey<EquipmentAsset> assetId;
/*    */   
/*    */   public ArmorMaterial(int i, Map<EquipmentType, Integer> map, int j, RegistryEntry<SoundEvent> registryEntry, float f, float g, TagKey<Item> tagKey, RegistryKey<EquipmentAsset> registryKey) {
/*    */     this.durability = i;
/*    */     this.defense = map;
/*    */     this.enchantmentValue = j;
/*    */     this.equipSound = registryEntry;
/*    */     this.toughness = f;
/*    */     this.knockbackResistance = g;
/*    */     this.repairIngredient = tagKey;
/*    */     this.assetId = registryKey;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/item/equipment/ArmorMaterial;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/item/equipment/ArmorMaterial;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/item/equipment/ArmorMaterial;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/item/equipment/ArmorMaterial;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/item/equipment/ArmorMaterial;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/item/equipment/ArmorMaterial;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public int durability() {
/*    */     return this.durability;
/*    */   }
/*    */   
/*    */   public Map<EquipmentType, Integer> defense() {
/*    */     return this.defense;
/*    */   }
/*    */   
/*    */   public int enchantmentValue() {
/*    */     return this.enchantmentValue;
/*    */   }
/*    */   
/*    */   public RegistryEntry<SoundEvent> equipSound() {
/*    */     return this.equipSound;
/*    */   }
/*    */   
/*    */   public float toughness() {
/*    */     return this.toughness;
/*    */   }
/*    */   
/*    */   public float knockbackResistance() {
/*    */     return this.knockbackResistance;
/*    */   }
/*    */   
/*    */   public TagKey<Item> repairIngredient() {
/*    */     return this.repairIngredient;
/*    */   }
/*    */   
/*    */   public RegistryKey<EquipmentAsset> assetId() {
/*    */     return this.assetId;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\equipment\ArmorMaterial.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
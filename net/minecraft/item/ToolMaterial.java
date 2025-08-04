/*     */ package net.minecraft.item;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.AttributeModifierSlot;
/*     */ import net.minecraft.component.type.AttributeModifiersComponent;
/*     */ import net.minecraft.component.type.ToolComponent;
/*     */ import net.minecraft.component.type.WeaponComponent;
/*     */ import net.minecraft.entity.attribute.EntityAttributeModifier;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ 
/*     */ public final class ToolMaterial extends Record {
/*     */   private final TagKey<Block> incorrectBlocksForDrops;
/*     */   private final int durability;
/*     */   private final float speed;
/*     */   private final float attackDamageBonus;
/*     */   private final int enchantmentValue;
/*     */   private final TagKey<Item> repairItems;
/*     */   
/*     */   private Item.Settings applyBaseSettings(Item.Settings settings) {
/*  31 */     return settings.maxDamage(this.durability).repairable(this.repairItems).enchantable(this.enchantmentValue);
/*     */   }
/*     */   
/*     */   public static final ToolMaterial WOOD = new ToolMaterial(BlockTags.INCORRECT_FOR_WOODEN_TOOL, 59, 2.0F, 0.0F, 15, ItemTags.WOODEN_TOOL_MATERIALS); public static final ToolMaterial STONE = new ToolMaterial(BlockTags.INCORRECT_FOR_STONE_TOOL, 131, 4.0F, 1.0F, 5, ItemTags.STONE_TOOL_MATERIALS);
/*     */   public static final ToolMaterial IRON = new ToolMaterial(BlockTags.INCORRECT_FOR_IRON_TOOL, 250, 6.0F, 2.0F, 14, ItemTags.IRON_TOOL_MATERIALS);
/*     */   
/*  37 */   public Item.Settings applyToolSettings(Item.Settings settings, TagKey<Block> effectiveBlocks, float attackDamage, float attackSpeed, float disableBlockingForSeconds) { RegistryEntryLookup<Block> registryEntryLookup = Registries.createEntryLookup((Registry)Registries.BLOCK);
/*  38 */     return applyBaseSettings(settings)
/*  39 */       .<ToolComponent>component(DataComponentTypes.TOOL, new ToolComponent(
/*     */ 
/*     */           
/*  42 */           List.of(
/*  43 */             ToolComponent.Rule.ofNeverDropping((RegistryEntryList)registryEntryLookup.getOrThrow(this.incorrectBlocksForDrops)), 
/*  44 */             ToolComponent.Rule.ofAlwaysDropping((RegistryEntryList)registryEntryLookup.getOrThrow(effectiveBlocks), this.speed)), 1.0F, 1, true))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  51 */       .attributeModifiers(createToolAttributeModifiers(attackDamage, attackSpeed))
/*  52 */       .component(DataComponentTypes.WEAPON, new WeaponComponent(2, disableBlockingForSeconds)); }
/*     */   public static final ToolMaterial DIAMOND = new ToolMaterial(BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 1561, 8.0F, 3.0F, 10, ItemTags.DIAMOND_TOOL_MATERIALS); public static final ToolMaterial GOLD = new ToolMaterial(BlockTags.INCORRECT_FOR_GOLD_TOOL, 32, 12.0F, 0.0F, 22, ItemTags.GOLD_TOOL_MATERIALS); public static final ToolMaterial NETHERITE = new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 2031, 9.0F, 4.0F, 15, ItemTags.NETHERITE_TOOL_MATERIALS); public ToolMaterial(TagKey<Block> tagKey, int i, float f, float g, int j, TagKey<Item> tagKey2) { this.incorrectBlocksForDrops = tagKey; this.durability = i; this.speed = f;
/*     */     this.attackDamageBonus = g;
/*     */     this.enchantmentValue = j;
/*  56 */     this.repairItems = tagKey2; } private AttributeModifiersComponent createToolAttributeModifiers(float attackDamage, float attackSpeed) { return AttributeModifiersComponent.builder()
/*  57 */       .add(EntityAttributes.ATTACK_DAMAGE, new EntityAttributeModifier(Item.BASE_ATTACK_DAMAGE_MODIFIER_ID, (attackDamage + this.attackDamageBonus), EntityAttributeModifier.Operation.ADD_VALUE), AttributeModifierSlot.MAINHAND)
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  62 */       .add(EntityAttributes.ATTACK_SPEED, new EntityAttributeModifier(Item.BASE_ATTACK_SPEED_MODIFIER_ID, attackSpeed, EntityAttributeModifier.Operation.ADD_VALUE), AttributeModifierSlot.MAINHAND)
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  67 */       .build(); }
/*     */ 
/*     */   
/*     */   public Item.Settings applySwordSettings(Item.Settings settings, float attackDamage, float attackSpeed) {
/*  71 */     RegistryEntryLookup<Block> registryEntryLookup = Registries.createEntryLookup((Registry)Registries.BLOCK);
/*  72 */     return applyBaseSettings(settings)
/*  73 */       .<ToolComponent>component(DataComponentTypes.TOOL, new ToolComponent(
/*     */ 
/*     */           
/*  76 */           List.of(
/*  77 */             ToolComponent.Rule.ofAlwaysDropping((RegistryEntryList)RegistryEntryList.of(new RegistryEntry[] { (RegistryEntry)Blocks.COBWEB.getRegistryEntry() }, ), 15.0F), 
/*  78 */             ToolComponent.Rule.of((RegistryEntryList)registryEntryLookup.getOrThrow(BlockTags.SWORD_INSTANTLY_MINES), Float.MAX_VALUE), 
/*  79 */             ToolComponent.Rule.of((RegistryEntryList)registryEntryLookup.getOrThrow(BlockTags.SWORD_EFFICIENT), 1.5F)), 1.0F, 2, false))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  86 */       .attributeModifiers(createSwordAttributeModifiers(attackDamage, attackSpeed))
/*  87 */       .component(DataComponentTypes.WEAPON, new WeaponComponent(1));
/*     */   }
/*     */   
/*     */   private AttributeModifiersComponent createSwordAttributeModifiers(float attackDamage, float attackSpeed) {
/*  91 */     return AttributeModifiersComponent.builder()
/*  92 */       .add(EntityAttributes.ATTACK_DAMAGE, new EntityAttributeModifier(Item.BASE_ATTACK_DAMAGE_MODIFIER_ID, (attackDamage + this.attackDamageBonus), EntityAttributeModifier.Operation.ADD_VALUE), AttributeModifierSlot.MAINHAND)
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  97 */       .add(EntityAttributes.ATTACK_SPEED, new EntityAttributeModifier(Item.BASE_ATTACK_SPEED_MODIFIER_ID, attackSpeed, EntityAttributeModifier.Operation.ADD_VALUE), AttributeModifierSlot.MAINHAND)
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 102 */       .build();
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/item/ToolMaterial;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/item/ToolMaterial;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/item/ToolMaterial;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/item/ToolMaterial;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/item/ToolMaterial;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/item/ToolMaterial;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public TagKey<Block> incorrectBlocksForDrops() {
/*     */     return this.incorrectBlocksForDrops;
/*     */   }
/*     */   
/*     */   public int durability() {
/*     */     return this.durability;
/*     */   }
/*     */   
/*     */   public float speed() {
/*     */     return this.speed;
/*     */   }
/*     */   
/*     */   public float attackDamageBonus() {
/*     */     return this.attackDamageBonus;
/*     */   }
/*     */   
/*     */   public int enchantmentValue() {
/*     */     return this.enchantmentValue;
/*     */   }
/*     */   
/*     */   public TagKey<Item> repairItems() {
/*     */     return this.repairItems;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\ToolMaterial.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
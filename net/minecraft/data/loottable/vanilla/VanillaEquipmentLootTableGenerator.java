/*     */ package net.minecraft.data.loottable.vanilla;
/*     */ import java.util.function.BiConsumer;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.enchantment.Enchantment;
/*     */ import net.minecraft.enchantment.Enchantments;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.item.equipment.trim.ArmorTrim;
/*     */ import net.minecraft.item.equipment.trim.ArmorTrimMaterial;
/*     */ import net.minecraft.item.equipment.trim.ArmorTrimMaterials;
/*     */ import net.minecraft.item.equipment.trim.ArmorTrimPattern;
/*     */ import net.minecraft.item.equipment.trim.ArmorTrimPatterns;
/*     */ import net.minecraft.loot.LootPool;
/*     */ import net.minecraft.loot.LootTable;
/*     */ import net.minecraft.loot.LootTables;
/*     */ import net.minecraft.loot.entry.ItemEntry;
/*     */ import net.minecraft.loot.entry.LootPoolEntry;
/*     */ import net.minecraft.loot.entry.LootTableEntry;
/*     */ import net.minecraft.loot.function.LootFunction;
/*     */ import net.minecraft.loot.function.SetEnchantmentsLootFunction;
/*     */ import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
/*     */ import net.minecraft.loot.provider.number.LootNumberProvider;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ 
/*     */ public final class VanillaEquipmentLootTableGenerator extends Record implements LootTableGenerator {
/*     */   public void accept(BiConsumer<RegistryKey<LootTable>, LootTable.Builder> lootTableBiConsumer) {
/*  31 */     RegistryWrapper.Impl<ArmorTrimPattern> impl = this.registries.getOrThrow(RegistryKeys.TRIM_PATTERN);
/*  32 */     RegistryWrapper.Impl<ArmorTrimMaterial> impl2 = this.registries.getOrThrow(RegistryKeys.TRIM_MATERIAL);
/*  33 */     RegistryWrapper.Impl<Enchantment> impl3 = this.registries.getOrThrow(RegistryKeys.ENCHANTMENT);
/*  34 */     ArmorTrim armorTrim = new ArmorTrim((RegistryEntry)impl2.getOrThrow(ArmorTrimMaterials.COPPER), (RegistryEntry)impl.getOrThrow(ArmorTrimPatterns.FLOW));
/*  35 */     ArmorTrim armorTrim2 = new ArmorTrim((RegistryEntry)impl2.getOrThrow(ArmorTrimMaterials.COPPER), (RegistryEntry)impl.getOrThrow(ArmorTrimPatterns.BOLT));
/*  36 */     lootTableBiConsumer.accept(LootTables.TRIAL_CHAMBER_EQUIPMENT, 
/*     */         
/*  38 */         LootTable.builder()
/*  39 */         .pool(LootPool.builder()
/*     */           
/*  41 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  42 */           .with((LootPoolEntry.Builder)LootTableEntry.builder(createEquipmentTableBuilder(Items.CHAINMAIL_HELMET, Items.CHAINMAIL_CHESTPLATE, armorTrim2, impl3).build()).weight(4))
/*  43 */           .with((LootPoolEntry.Builder)LootTableEntry.builder(createEquipmentTableBuilder(Items.IRON_HELMET, Items.IRON_CHESTPLATE, armorTrim, impl3).build()).weight(2))
/*  44 */           .with((LootPoolEntry.Builder)LootTableEntry.builder(createEquipmentTableBuilder(Items.DIAMOND_HELMET, Items.DIAMOND_CHESTPLATE, armorTrim, impl3).build()).weight(1))));
/*     */ 
/*     */     
/*  47 */     lootTableBiConsumer.accept(LootTables.TRIAL_CHAMBER_MELEE_EQUIPMENT, 
/*     */         
/*  49 */         LootTable.builder()
/*  50 */         .pool(LootPool.builder().rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F)).with((LootPoolEntry.Builder)LootTableEntry.builder(LootTables.TRIAL_CHAMBER_EQUIPMENT)))
/*  51 */         .pool(LootPool.builder()
/*     */           
/*  53 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  54 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_SWORD).weight(4))
/*     */ 
/*     */           
/*  57 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_SWORD).apply((LootFunction.Builder)(new SetEnchantmentsLootFunction.Builder()).enchantment((RegistryEntry)impl3.getOrThrow(Enchantments.SHARPNESS), (LootNumberProvider)ConstantLootNumberProvider.create(1.0F))))
/*     */ 
/*     */ 
/*     */           
/*  61 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_SWORD).apply((LootFunction.Builder)(new SetEnchantmentsLootFunction.Builder()).enchantment((RegistryEntry)impl3.getOrThrow(Enchantments.KNOCKBACK), (LootNumberProvider)ConstantLootNumberProvider.create(1.0F))))
/*     */           
/*  63 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND_SWORD))));
/*     */ 
/*     */     
/*  66 */     lootTableBiConsumer.accept(LootTables.TRIAL_CHAMBER_RANGED_EQUIPMENT, 
/*     */         
/*  68 */         LootTable.builder()
/*  69 */         .pool(LootPool.builder().rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F)).with((LootPoolEntry.Builder)LootTableEntry.builder(LootTables.TRIAL_CHAMBER_EQUIPMENT)))
/*  70 */         .pool(LootPool.builder()
/*     */           
/*  72 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  73 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BOW).weight(2))
/*     */ 
/*     */           
/*  76 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BOW).apply((LootFunction.Builder)(new SetEnchantmentsLootFunction.Builder()).enchantment((RegistryEntry)impl3.getOrThrow(Enchantments.POWER), (LootNumberProvider)ConstantLootNumberProvider.create(1.0F))))
/*     */ 
/*     */ 
/*     */           
/*  80 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BOW).apply((LootFunction.Builder)(new SetEnchantmentsLootFunction.Builder()).enchantment((RegistryEntry)impl3.getOrThrow(Enchantments.PUNCH), (LootNumberProvider)ConstantLootNumberProvider.create(1.0F))))));
/*     */   }
/*     */   private final RegistryWrapper.WrapperLookup registries;
/*     */   
/*     */   public VanillaEquipmentLootTableGenerator(RegistryWrapper.WrapperLookup wrapperLookup) {
/*     */     this.registries = wrapperLookup;
/*     */   }
/*     */   
/*     */   public static LootTable.Builder createEquipmentTableBuilder(Item helmet, Item chestplate, ArmorTrim trim, RegistryWrapper.Impl<Enchantment> enchantmentRegistryWrapper) {
/*  89 */     return LootTable.builder()
/*  90 */       .pool(LootPool.builder()
/*     */         
/*  92 */         .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  93 */         .conditionally(RandomChanceLootCondition.builder(0.5F))
/*     */ 
/*     */ 
/*     */         
/*  97 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)helmet).apply((LootFunction.Builder)SetComponentsLootFunction.builder(DataComponentTypes.TRIM, trim)).apply((LootFunction.Builder)(new SetEnchantmentsLootFunction.Builder())
/*     */             
/*  99 */             .enchantment((RegistryEntry)enchantmentRegistryWrapper.getOrThrow(Enchantments.PROTECTION), (LootNumberProvider)ConstantLootNumberProvider.create(4.0F))
/* 100 */             .enchantment((RegistryEntry)enchantmentRegistryWrapper.getOrThrow(Enchantments.PROJECTILE_PROTECTION), (LootNumberProvider)ConstantLootNumberProvider.create(4.0F))
/* 101 */             .enchantment((RegistryEntry)enchantmentRegistryWrapper.getOrThrow(Enchantments.FIRE_PROTECTION), (LootNumberProvider)ConstantLootNumberProvider.create(4.0F)))))
/*     */ 
/*     */ 
/*     */       
/* 105 */       .pool(LootPool.builder()
/*     */         
/* 107 */         .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 108 */         .conditionally(RandomChanceLootCondition.builder(0.5F))
/*     */ 
/*     */ 
/*     */         
/* 112 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)chestplate).apply((LootFunction.Builder)SetComponentsLootFunction.builder(DataComponentTypes.TRIM, trim)).apply((LootFunction.Builder)(new SetEnchantmentsLootFunction.Builder())
/*     */             
/* 114 */             .enchantment((RegistryEntry)enchantmentRegistryWrapper.getOrThrow(Enchantments.PROTECTION), (LootNumberProvider)ConstantLootNumberProvider.create(4.0F))
/* 115 */             .enchantment((RegistryEntry)enchantmentRegistryWrapper.getOrThrow(Enchantments.PROJECTILE_PROTECTION), (LootNumberProvider)ConstantLootNumberProvider.create(4.0F))
/* 116 */             .enchantment((RegistryEntry)enchantmentRegistryWrapper.getOrThrow(Enchantments.FIRE_PROTECTION), (LootNumberProvider)ConstantLootNumberProvider.create(4.0F)))));
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/data/loottable/vanilla/VanillaEquipmentLootTableGenerator;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/data/loottable/vanilla/VanillaEquipmentLootTableGenerator;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/data/loottable/vanilla/VanillaEquipmentLootTableGenerator;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/data/loottable/vanilla/VanillaEquipmentLootTableGenerator;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/data/loottable/vanilla/VanillaEquipmentLootTableGenerator;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/data/loottable/vanilla/VanillaEquipmentLootTableGenerator;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public RegistryWrapper.WrapperLookup registries() {
/*     */     return this.registries;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\loottable\vanilla\VanillaEquipmentLootTableGenerator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
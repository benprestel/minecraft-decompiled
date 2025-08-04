/*    */ package net.minecraft.data.loottable.vanilla;
/*    */ import java.util.function.BiConsumer;
/*    */ import net.minecraft.data.loottable.LootTableGenerator;
/*    */ import net.minecraft.enchantment.Enchantment;
/*    */ import net.minecraft.enchantment.Enchantments;
/*    */ import net.minecraft.item.ItemConvertible;
/*    */ import net.minecraft.item.Items;
/*    */ import net.minecraft.loot.LootTable;
/*    */ import net.minecraft.loot.entry.ItemEntry;
/*    */ import net.minecraft.loot.entry.LootPoolEntry;
/*    */ import net.minecraft.loot.function.EnchantRandomlyLootFunction;
/*    */ import net.minecraft.loot.function.LootFunction;
/*    */ import net.minecraft.loot.function.SetCountLootFunction;
/*    */ import net.minecraft.loot.function.SetPotionLootFunction;
/*    */ import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
/*    */ import net.minecraft.loot.provider.number.LootNumberProvider;
/*    */ import net.minecraft.loot.provider.number.UniformLootNumberProvider;
/*    */ import net.minecraft.potion.Potions;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ 
/*    */ public final class VanillaBarterLootTableGenerator extends Record implements LootTableGenerator {
/*    */   public void accept(BiConsumer<RegistryKey<LootTable>, LootTable.Builder> lootTableBiConsumer) {
/* 25 */     RegistryWrapper.Impl<Enchantment> impl = this.registries.getOrThrow(RegistryKeys.ENCHANTMENT);
/* 26 */     lootTableBiConsumer.accept(LootTables.PIGLIN_BARTERING_GAMEPLAY, 
/*    */         
/* 28 */         LootTable.builder()
/* 29 */         .pool(LootPool.builder()
/*    */           
/* 31 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 32 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BOOK).weight(5).apply((LootFunction.Builder)(new EnchantRandomlyLootFunction.Builder()).option((RegistryEntry)impl.getOrThrow(Enchantments.SOUL_SPEED))))
/* 33 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_BOOTS).weight(8).apply((LootFunction.Builder)(new EnchantRandomlyLootFunction.Builder()).option((RegistryEntry)impl.getOrThrow(Enchantments.SOUL_SPEED))))
/* 34 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.POTION).weight(8).apply((LootFunction.Builder)SetPotionLootFunction.builder(Potions.FIRE_RESISTANCE)))
/* 35 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SPLASH_POTION).weight(8).apply((LootFunction.Builder)SetPotionLootFunction.builder(Potions.FIRE_RESISTANCE)))
/* 36 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.POTION).weight(10).apply((LootFunction.Builder)SetPotionLootFunction.builder(Potions.WATER)))
/* 37 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_NUGGET).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(10.0F, 36.0F))))
/* 38 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ENDER_PEARL).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 4.0F))))
/* 39 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DRIED_GHAST).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))))
/* 40 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.STRING).weight(20).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(3.0F, 9.0F))))
/* 41 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.QUARTZ).weight(20).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(5.0F, 12.0F))))
/* 42 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.OBSIDIAN).weight(40))
/* 43 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.CRYING_OBSIDIAN).weight(40).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/* 44 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.FIRE_CHARGE).weight(40))
/* 45 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LEATHER).weight(40).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 4.0F))))
/* 46 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SOUL_SAND).weight(40).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 8.0F))))
/* 47 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.NETHER_BRICK).weight(40).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 8.0F))))
/* 48 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SPECTRAL_ARROW).weight(40).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(6.0F, 12.0F))))
/* 49 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GRAVEL).weight(40).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(8.0F, 16.0F))))
/* 50 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BLACKSTONE).weight(40).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(8.0F, 16.0F))))));
/*    */   }
/*    */   
/*    */   private final RegistryWrapper.WrapperLookup registries;
/*    */   
/*    */   public VanillaBarterLootTableGenerator(RegistryWrapper.WrapperLookup wrapperLookup) {
/*    */     this.registries = wrapperLookup;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/data/loottable/vanilla/VanillaBarterLootTableGenerator;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/data/loottable/vanilla/VanillaBarterLootTableGenerator;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/data/loottable/vanilla/VanillaBarterLootTableGenerator;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/data/loottable/vanilla/VanillaBarterLootTableGenerator;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/data/loottable/vanilla/VanillaBarterLootTableGenerator;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/data/loottable/vanilla/VanillaBarterLootTableGenerator;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public RegistryWrapper.WrapperLookup registries() {
/*    */     return this.registries;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\loottable\vanilla\VanillaBarterLootTableGenerator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
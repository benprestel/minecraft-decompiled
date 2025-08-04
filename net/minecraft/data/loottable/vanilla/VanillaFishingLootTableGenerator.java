/*     */ package net.minecraft.data.loottable.vanilla;
/*     */ import java.util.function.BiConsumer;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.data.loottable.LootTableGenerator;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.loot.LootPool;
/*     */ import net.minecraft.loot.LootTable;
/*     */ import net.minecraft.loot.LootTables;
/*     */ import net.minecraft.loot.condition.EntityPropertiesLootCondition;
/*     */ import net.minecraft.loot.entry.ItemEntry;
/*     */ import net.minecraft.loot.entry.LootPoolEntry;
/*     */ import net.minecraft.loot.entry.LootTableEntry;
/*     */ import net.minecraft.loot.function.EnchantWithLevelsLootFunction;
/*     */ import net.minecraft.loot.function.LootFunction;
/*     */ import net.minecraft.loot.function.SetCountLootFunction;
/*     */ import net.minecraft.loot.function.SetDamageLootFunction;
/*     */ import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
/*     */ import net.minecraft.loot.provider.number.LootNumberProvider;
/*     */ import net.minecraft.loot.provider.number.UniformLootNumberProvider;
/*     */ import net.minecraft.potion.Potions;
/*     */ import net.minecraft.predicate.entity.EntityPredicate;
/*     */ import net.minecraft.predicate.entity.EntitySubPredicate;
/*     */ import net.minecraft.predicate.entity.LocationPredicate;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.world.biome.Biome;
/*     */ import net.minecraft.world.biome.BiomeKeys;
/*     */ 
/*     */ public final class VanillaFishingLootTableGenerator extends Record implements LootTableGenerator {
/*     */   public void accept(BiConsumer<RegistryKey<LootTable>, LootTable.Builder> lootTableBiConsumer) {
/*  35 */     RegistryWrapper.Impl<Biome> impl = this.registries.getOrThrow(RegistryKeys.BIOME);
/*  36 */     lootTableBiConsumer.accept(LootTables.FISHING_GAMEPLAY, 
/*     */         
/*  38 */         LootTable.builder()
/*  39 */         .pool(LootPool.builder()
/*     */           
/*  41 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  42 */           .with((LootPoolEntry.Builder)LootTableEntry.builder(LootTables.FISHING_JUNK_GAMEPLAY).weight(10).quality(-2))
/*  43 */           .with(LootTableEntry.builder(LootTables.FISHING_TREASURE_GAMEPLAY).weight(5).quality(2)
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*  48 */             .conditionally(EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().typeSpecific((EntitySubPredicate)FishingHookPredicate.of(true)))))
/*     */ 
/*     */           
/*  51 */           .with((LootPoolEntry.Builder)LootTableEntry.builder(LootTables.FISHING_FISH_GAMEPLAY).weight(85).quality(-1))));
/*     */ 
/*     */     
/*  54 */     lootTableBiConsumer.accept(LootTables.FISHING_FISH_GAMEPLAY, createFishTableBuilder());
/*  55 */     lootTableBiConsumer.accept(LootTables.FISHING_JUNK_GAMEPLAY, 
/*     */         
/*  57 */         LootTable.builder()
/*  58 */         .pool(LootPool.builder()
/*     */           
/*  60 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.LILY_PAD).weight(17))
/*  61 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LEATHER_BOOTS).weight(10).apply((LootFunction.Builder)SetDamageLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 0.9F))))
/*  62 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LEATHER).weight(10))
/*  63 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BONE).weight(10))
/*  64 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.POTION).weight(10).apply((LootFunction.Builder)SetPotionLootFunction.builder(Potions.WATER)))
/*  65 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.STRING).weight(5))
/*  66 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.FISHING_ROD).weight(2).apply((LootFunction.Builder)SetDamageLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 0.9F))))
/*  67 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BOWL).weight(10))
/*  68 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.STICK).weight(5))
/*  69 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.INK_SAC).weight(1).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(10.0F))))
/*  70 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.TRIPWIRE_HOOK).weight(10))
/*  71 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ROTTEN_FLESH).weight(10))
/*  72 */           .with((LootPoolEntry.Builder)((LeafEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.BAMBOO)
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*  77 */             .conditionally(LocationCheckLootCondition.builder(LocationPredicate.Builder.create().biome((RegistryEntryList)RegistryEntryList.of(new RegistryEntry[] { (RegistryEntry)impl.getOrThrow(BiomeKeys.JUNGLE), (RegistryEntry)impl.getOrThrow(BiomeKeys.SPARSE_JUNGLE), (RegistryEntry)impl.getOrThrow(BiomeKeys.BAMBOO_JUNGLE)
/*     */ 
/*     */                     
/*  80 */                     }))))).weight(10))));
/*     */ 
/*     */ 
/*     */     
/*  84 */     lootTableBiConsumer.accept(LootTables.FISHING_TREASURE_GAMEPLAY, 
/*     */         
/*  86 */         LootTable.builder()
/*  87 */         .pool(LootPool.builder()
/*     */           
/*  89 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.NAME_TAG))
/*  90 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SADDLE))
/*  91 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BOW)
/*     */             
/*  93 */             .apply((LootFunction.Builder)SetDamageLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 0.25F)))
/*  94 */             .apply((LootFunction.Builder)EnchantWithLevelsLootFunction.builder(this.registries, (LootNumberProvider)ConstantLootNumberProvider.create(30.0F))))
/*     */           
/*  96 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.FISHING_ROD)
/*     */             
/*  98 */             .apply((LootFunction.Builder)SetDamageLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 0.25F)))
/*  99 */             .apply((LootFunction.Builder)EnchantWithLevelsLootFunction.builder(this.registries, (LootNumberProvider)ConstantLootNumberProvider.create(30.0F))))
/*     */           
/* 101 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BOOK).apply((LootFunction.Builder)EnchantWithLevelsLootFunction.builder(this.registries, (LootNumberProvider)ConstantLootNumberProvider.create(30.0F))))
/* 102 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.NAUTILUS_SHELL))));
/*     */   } private final RegistryWrapper.WrapperLookup registries;
/*     */   public VanillaFishingLootTableGenerator(RegistryWrapper.WrapperLookup wrapperLookup) {
/*     */     this.registries = wrapperLookup;
/*     */   }
/*     */   public static LootTable.Builder createFishTableBuilder() {
/* 108 */     return LootTable.builder()
/* 109 */       .pool(LootPool.builder()
/*     */         
/* 111 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.COD).weight(60))
/* 112 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SALMON).weight(25))
/* 113 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.TROPICAL_FISH).weight(2))
/* 114 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.PUFFERFISH).weight(13)));
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/data/loottable/vanilla/VanillaFishingLootTableGenerator;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/data/loottable/vanilla/VanillaFishingLootTableGenerator;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/data/loottable/vanilla/VanillaFishingLootTableGenerator;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/data/loottable/vanilla/VanillaFishingLootTableGenerator;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/data/loottable/vanilla/VanillaFishingLootTableGenerator;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/data/loottable/vanilla/VanillaFishingLootTableGenerator;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public RegistryWrapper.WrapperLookup registries() {
/*     */     return this.registries;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\loottable\vanilla\VanillaFishingLootTableGenerator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
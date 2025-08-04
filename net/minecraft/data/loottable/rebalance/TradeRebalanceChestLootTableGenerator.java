/*     */ package net.minecraft.data.loottable.rebalance;
/*     */ import java.util.function.BiConsumer;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.enchantment.Enchantment;
/*     */ import net.minecraft.enchantment.Enchantments;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.loot.LootPool;
/*     */ import net.minecraft.loot.LootTable;
/*     */ import net.minecraft.loot.LootTables;
/*     */ import net.minecraft.loot.entry.EmptyEntry;
/*     */ import net.minecraft.loot.entry.ItemEntry;
/*     */ import net.minecraft.loot.entry.LootPoolEntry;
/*     */ import net.minecraft.loot.function.EnchantRandomlyLootFunction;
/*     */ import net.minecraft.loot.function.EnchantWithLevelsLootFunction;
/*     */ import net.minecraft.loot.function.LootFunction;
/*     */ import net.minecraft.loot.function.SetCountLootFunction;
/*     */ import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
/*     */ import net.minecraft.loot.provider.number.LootNumberProvider;
/*     */ import net.minecraft.loot.provider.number.UniformLootNumberProvider;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.InstrumentTags;
/*     */ 
/*     */ public final class TradeRebalanceChestLootTableGenerator extends Record implements LootTableGenerator {
/*     */   private final RegistryWrapper.WrapperLookup registries;
/*     */   
/*     */   public void accept(BiConsumer<RegistryKey<LootTable>, LootTable.Builder> lootTableBiConsumer) {
/*  31 */     RegistryWrapper.Impl<Enchantment> impl = this.registries.getOrThrow(RegistryKeys.ENCHANTMENT);
/*  32 */     lootTableBiConsumer.accept(LootTables.ABANDONED_MINESHAFT_CHEST, 
/*     */         
/*  34 */         LootTable.builder()
/*  35 */         .pool(LootPool.builder()
/*     */           
/*  37 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  38 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_APPLE).weight(20))
/*  39 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ENCHANTED_GOLDEN_APPLE))
/*  40 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.NAME_TAG).weight(30))
/*  41 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BOOK).weight(10).apply((LootFunction.Builder)EnchantRandomlyLootFunction.builder(this.registries)))
/*  42 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_PICKAXE).weight(5))
/*  43 */           .with((LootPoolEntry.Builder)EmptyEntry.builder().weight(5)))
/*     */         
/*  45 */         .pool(LootPool.builder()
/*     */           
/*  47 */           .rolls((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 4.0F))
/*  48 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_INGOT).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 5.0F))))
/*  49 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLD_INGOT).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/*  50 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.REDSTONE).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(4.0F, 9.0F))))
/*  51 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LAPIS_LAZULI).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(4.0F, 9.0F))))
/*  52 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND).weight(3).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 2.0F))))
/*  53 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.COAL).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(3.0F, 8.0F))))
/*  54 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BREAD).weight(15).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/*  55 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GLOW_BERRIES).weight(15).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(3.0F, 6.0F))))
/*  56 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.MELON_SEEDS).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 4.0F))))
/*  57 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.PUMPKIN_SEEDS).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 4.0F))))
/*  58 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BEETROOT_SEEDS).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 4.0F)))))
/*     */         
/*  60 */         .pool(LootPool.builder()
/*     */           
/*  62 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(3.0F))
/*  63 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.RAIL).weight(20).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(4.0F, 8.0F))))
/*  64 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.POWERED_RAIL).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 4.0F))))
/*  65 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.DETECTOR_RAIL).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 4.0F))))
/*  66 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.ACTIVATOR_RAIL).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 4.0F))))
/*  67 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.TORCH).weight(15).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 16.0F)))))
/*     */         
/*  69 */         .pool(LootPool.builder()
/*     */           
/*  71 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  72 */           .with((LootPoolEntry.Builder)EmptyEntry.builder().weight(4))
/*  73 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BOOK).weight(1).apply((LootFunction.Builder)(new EnchantRandomlyLootFunction.Builder()).option((RegistryEntry)impl.getOrThrow(Enchantments.EFFICIENCY))))));
/*     */ 
/*     */     
/*  76 */     lootTableBiConsumer.accept(LootTables.ANCIENT_CITY_CHEST, createAncientCityChestTableBuilder());
/*  77 */     lootTableBiConsumer.accept(LootTables.DESERT_PYRAMID_CHEST, createDesertPyramidChestTableBuilder());
/*  78 */     lootTableBiConsumer.accept(LootTables.JUNGLE_TEMPLE_CHEST, createJungleTempleChestTableBuilder());
/*  79 */     lootTableBiConsumer.accept(LootTables.PILLAGER_OUTPOST_CHEST, createPillagerOutpostChestTableBuilder());
/*     */   } public TradeRebalanceChestLootTableGenerator(RegistryWrapper.WrapperLookup wrapperLookup) {
/*     */     this.registries = wrapperLookup;
/*     */   } public LootTable.Builder createPillagerOutpostChestTableBuilder() {
/*  83 */     RegistryWrapper.Impl<Enchantment> impl = this.registries.getOrThrow(RegistryKeys.ENCHANTMENT);
/*  84 */     return LootTable.builder()
/*  85 */       .pool(LootPool.builder().rolls((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F)).with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.CROSSBOW)))
/*  86 */       .pool(LootPool.builder()
/*     */         
/*  88 */         .rolls((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 3.0F))
/*  89 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.WHEAT).weight(7).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(3.0F, 5.0F))))
/*  90 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.POTATO).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 5.0F))))
/*  91 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.CARROT).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(3.0F, 5.0F)))))
/*     */       
/*  93 */       .pool(LootPool.builder()
/*     */         
/*  95 */         .rolls((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))
/*  96 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.DARK_OAK_LOG).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 3.0F)))))
/*     */       
/*  98 */       .pool(LootPool.builder()
/*     */         
/* 100 */         .rolls((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 3.0F))
/* 101 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.EXPERIENCE_BOTTLE).weight(7))
/* 102 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.STRING).weight(4).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 6.0F))))
/* 103 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ARROW).weight(4).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 7.0F))))
/* 104 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.TRIPWIRE_HOOK).weight(3).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/* 105 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_INGOT).weight(3).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/* 106 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BOOK).weight(1).apply((LootFunction.Builder)EnchantRandomlyLootFunction.builder(this.registries))))
/*     */       
/* 108 */       .pool(LootPool.builder()
/*     */         
/* 110 */         .rolls((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))
/* 111 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOAT_HORN)).apply((LootFunction.Builder)SetInstrumentLootFunction.builder(InstrumentTags.REGULAR_GOAT_HORNS)))
/*     */ 
/*     */       
/* 114 */       .pool(LootPool.builder()
/*     */         
/* 116 */         .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 117 */         .with((LootPoolEntry.Builder)EmptyEntry.builder().weight(3))
/* 118 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SENTRY_ARMOR_TRIM_SMITHING_TEMPLATE).weight(1).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(2.0F)))))
/*     */       
/* 120 */       .pool(LootPool.builder()
/*     */         
/* 122 */         .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 123 */         .with((LootPoolEntry.Builder)EmptyEntry.builder().weight(1))
/* 124 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BOOK).weight(2).apply((LootFunction.Builder)(new EnchantRandomlyLootFunction.Builder()).option((RegistryEntry)impl.getOrThrow(Enchantments.QUICK_CHARGE)))));
/*     */   }
/*     */ 
/*     */   
/*     */   public LootTable.Builder createDesertPyramidChestTableBuilder() {
/* 129 */     RegistryWrapper.Impl<Enchantment> impl = this.registries.getOrThrow(RegistryKeys.ENCHANTMENT);
/* 130 */     return LootTable.builder()
/* 131 */       .pool(LootPool.builder()
/*     */         
/* 133 */         .rolls((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 4.0F))
/* 134 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/* 135 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_INGOT).weight(15).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 5.0F))))
/* 136 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLD_INGOT).weight(15).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 7.0F))))
/* 137 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.EMERALD).weight(15).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/* 138 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BONE).weight(25).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(4.0F, 6.0F))))
/* 139 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SPIDER_EYE).weight(25).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/* 140 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ROTTEN_FLESH).weight(25).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(3.0F, 7.0F))))
/* 141 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SADDLE).weight(20))
/* 142 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_HORSE_ARMOR).weight(15))
/* 143 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_HORSE_ARMOR).weight(10))
/* 144 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND_HORSE_ARMOR).weight(5))
/* 145 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BOOK).weight(10).apply((LootFunction.Builder)EnchantRandomlyLootFunction.builder(this.registries)))
/* 146 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_APPLE).weight(20))
/* 147 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ENCHANTED_GOLDEN_APPLE).weight(2))
/* 148 */         .with((LootPoolEntry.Builder)EmptyEntry.builder().weight(15)))
/*     */       
/* 150 */       .pool(LootPool.builder()
/*     */         
/* 152 */         .rolls((LootNumberProvider)ConstantLootNumberProvider.create(4.0F))
/* 153 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BONE).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 8.0F))))
/* 154 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GUNPOWDER).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 8.0F))))
/* 155 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ROTTEN_FLESH).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 8.0F))))
/* 156 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.STRING).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 8.0F))))
/* 157 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.SAND).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 8.0F)))))
/*     */       
/* 159 */       .pool(LootPool.builder()
/*     */         
/* 161 */         .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 162 */         .with((LootPoolEntry.Builder)EmptyEntry.builder().weight(4))
/* 163 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DUNE_ARMOR_TRIM_SMITHING_TEMPLATE).weight(1).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(2.0F))))
/* 164 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BOOK).weight(2).apply((LootFunction.Builder)(new EnchantRandomlyLootFunction.Builder()).option((RegistryEntry)impl.getOrThrow(Enchantments.UNBREAKING)))));
/*     */   }
/*     */ 
/*     */   
/*     */   public LootTable.Builder createAncientCityChestTableBuilder() {
/* 169 */     RegistryWrapper.Impl<Enchantment> impl = this.registries.getOrThrow(RegistryKeys.ENCHANTMENT);
/* 170 */     return LootTable.builder()
/* 171 */       .pool(LootPool.builder()
/*     */         
/* 173 */         .rolls((LootNumberProvider)UniformLootNumberProvider.create(5.0F, 10.0F))
/* 174 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ENCHANTED_GOLDEN_APPLE).weight(1).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 2.0F))))
/* 175 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.MUSIC_DISC_OTHERSIDE).weight(1))
/* 176 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.COMPASS).weight(2).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))))
/* 177 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SCULK_CATALYST).weight(2).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 2.0F))))
/* 178 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.NAME_TAG).weight(2))
/*     */         
/* 180 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND_HOE).weight(2).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))).apply((LootFunction.Builder)SetDamageLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.8F, 1.0F))).apply((LootFunction.Builder)EnchantWithLevelsLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(30.0F, 50.0F))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 186 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LEAD).weight(2).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))))
/* 187 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND_HORSE_ARMOR).weight(2).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))))
/* 188 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SADDLE).weight(2).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))))
/* 189 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.MUSIC_DISC_13).weight(2))
/* 190 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.MUSIC_DISC_CAT).weight(2))
/*     */         
/* 192 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND_LEGGINGS).weight(2).apply((LootFunction.Builder)EnchantWithLevelsLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(30.0F, 50.0F))))
/*     */ 
/*     */ 
/*     */         
/* 196 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BOOK).weight(3).apply((LootFunction.Builder)(new EnchantRandomlyLootFunction.Builder()).option((RegistryEntry)impl.getOrThrow(Enchantments.SWIFT_SNEAK))))
/* 197 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SCULK).weight(3).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(4.0F, 10.0F))))
/* 198 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SCULK_SENSOR).weight(3).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/* 199 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.CANDLE).weight(3).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 4.0F))))
/* 200 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.AMETHYST_SHARD).weight(3).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 15.0F))))
/* 201 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.EXPERIENCE_BOTTLE).weight(3).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/* 202 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GLOW_BERRIES).weight(3).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 15.0F))))
/*     */         
/* 204 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_LEGGINGS).weight(3).apply((LootFunction.Builder)EnchantWithLevelsLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(20.0F, 39.0F))))
/*     */ 
/*     */ 
/*     */         
/* 208 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ECHO_SHARD).weight(4).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/* 209 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DISC_FRAGMENT_5).weight(4).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/*     */         
/* 211 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.POTION).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))).apply((LootFunction.Builder)SetPotionLootFunction.builder(Potions.STRONG_REGENERATION)))
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 216 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BOOK).weight(5).apply((LootFunction.Builder)EnchantRandomlyLootFunction.builder(this.registries)))
/* 217 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BOOK).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(3.0F, 10.0F))))
/* 218 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BONE).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 15.0F))))
/* 219 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SOUL_TORCH).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 15.0F))))
/* 220 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.COAL).weight(7).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(6.0F, 15.0F)))))
/*     */       
/* 222 */       .pool(LootPool.builder()
/*     */         
/* 224 */         .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 225 */         .with((LootPoolEntry.Builder)EmptyEntry.builder().weight(71))
/* 226 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BOOK).weight(4).apply((LootFunction.Builder)(new EnchantRandomlyLootFunction.Builder()).option((RegistryEntry)impl.getOrThrow(Enchantments.MENDING))))
/* 227 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.WARD_ARMOR_TRIM_SMITHING_TEMPLATE).weight(4))
/* 228 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SILENCE_ARMOR_TRIM_SMITHING_TEMPLATE).weight(1)));
/*     */   }
/*     */ 
/*     */   
/*     */   public LootTable.Builder createJungleTempleChestTableBuilder() {
/* 233 */     RegistryWrapper.Impl<Enchantment> impl = this.registries.getOrThrow(RegistryKeys.ENCHANTMENT);
/* 234 */     return LootTable.builder()
/* 235 */       .pool(LootPool.builder()
/*     */         
/* 237 */         .rolls((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 6.0F))
/* 238 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND).weight(3).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/* 239 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_INGOT).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 5.0F))))
/* 240 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLD_INGOT).weight(15).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 7.0F))))
/* 241 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.BAMBOO).weight(15).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/* 242 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.EMERALD).weight(2).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/* 243 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BONE).weight(20).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(4.0F, 6.0F))))
/* 244 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ROTTEN_FLESH).weight(16).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(3.0F, 7.0F))))
/* 245 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SADDLE).weight(3))
/* 246 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_HORSE_ARMOR))
/* 247 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_HORSE_ARMOR))
/* 248 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND_HORSE_ARMOR))
/* 249 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BOOK).apply((LootFunction.Builder)EnchantWithLevelsLootFunction.builder(this.registries, (LootNumberProvider)ConstantLootNumberProvider.create(30.0F)))))
/*     */       
/* 251 */       .pool(LootPool.builder()
/*     */         
/* 253 */         .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 254 */         .with((LootPoolEntry.Builder)EmptyEntry.builder().weight(2))
/* 255 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.WILD_ARMOR_TRIM_SMITHING_TEMPLATE).weight(1).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(2.0F)))))
/*     */       
/* 257 */       .pool(LootPool.builder()
/*     */         
/* 259 */         .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 260 */         .with((LootPoolEntry.Builder)EmptyEntry.builder().weight(1))
/* 261 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BOOK).apply((LootFunction.Builder)(new EnchantRandomlyLootFunction.Builder()).option((RegistryEntry)impl.getOrThrow(Enchantments.UNBREAKING)))));
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/data/loottable/rebalance/TradeRebalanceChestLootTableGenerator;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/data/loottable/rebalance/TradeRebalanceChestLootTableGenerator;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/data/loottable/rebalance/TradeRebalanceChestLootTableGenerator;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/data/loottable/rebalance/TradeRebalanceChestLootTableGenerator;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/data/loottable/rebalance/TradeRebalanceChestLootTableGenerator;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/data/loottable/rebalance/TradeRebalanceChestLootTableGenerator;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public RegistryWrapper.WrapperLookup registries() {
/*     */     return this.registries;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\loottable\rebalance\TradeRebalanceChestLootTableGenerator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
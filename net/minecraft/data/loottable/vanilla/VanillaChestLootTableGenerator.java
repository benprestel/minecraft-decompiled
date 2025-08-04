/*      */ package net.minecraft.data.loottable.vanilla;
/*      */ import java.util.function.BiConsumer;
/*      */ import net.minecraft.block.Blocks;
/*      */ import net.minecraft.enchantment.Enchantment;
/*      */ import net.minecraft.enchantment.Enchantments;
/*      */ import net.minecraft.entity.effect.StatusEffects;
/*      */ import net.minecraft.item.ItemConvertible;
/*      */ import net.minecraft.item.Items;
/*      */ import net.minecraft.item.map.MapDecorationTypes;
/*      */ import net.minecraft.loot.LootPool;
/*      */ import net.minecraft.loot.LootTable;
/*      */ import net.minecraft.loot.LootTables;
/*      */ import net.minecraft.loot.entry.EmptyEntry;
/*      */ import net.minecraft.loot.entry.ItemEntry;
/*      */ import net.minecraft.loot.entry.LootPoolEntry;
/*      */ import net.minecraft.loot.entry.LootTableEntry;
/*      */ import net.minecraft.loot.function.EnchantRandomlyLootFunction;
/*      */ import net.minecraft.loot.function.EnchantWithLevelsLootFunction;
/*      */ import net.minecraft.loot.function.ExplorationMapLootFunction;
/*      */ import net.minecraft.loot.function.LootFunction;
/*      */ import net.minecraft.loot.function.SetCountLootFunction;
/*      */ import net.minecraft.loot.function.SetDamageLootFunction;
/*      */ import net.minecraft.loot.function.SetNameLootFunction;
/*      */ import net.minecraft.loot.function.SetOminousBottleAmplifierLootFunction;
/*      */ import net.minecraft.loot.function.SetPotionLootFunction;
/*      */ import net.minecraft.loot.function.SetStewEffectLootFunction;
/*      */ import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
/*      */ import net.minecraft.loot.provider.number.LootNumberProvider;
/*      */ import net.minecraft.loot.provider.number.UniformLootNumberProvider;
/*      */ import net.minecraft.potion.Potions;
/*      */ import net.minecraft.registry.RegistryKey;
/*      */ import net.minecraft.registry.RegistryKeys;
/*      */ import net.minecraft.registry.RegistryWrapper;
/*      */ import net.minecraft.registry.entry.RegistryEntry;
/*      */ import net.minecraft.registry.entry.RegistryEntryList;
/*      */ import net.minecraft.registry.tag.StructureTags;
/*      */ import net.minecraft.text.Text;
/*      */ 
/*      */ public final class VanillaChestLootTableGenerator extends Record implements LootTableGenerator {
/*      */   private final RegistryWrapper.WrapperLookup registries;
/*      */   
/*      */   public void accept(BiConsumer<RegistryKey<LootTable>, LootTable.Builder> lootTableBiConsumer) {
/*   43 */     RegistryWrapper.Impl<Enchantment> impl = this.registries.getOrThrow(RegistryKeys.ENCHANTMENT);
/*   44 */     lootTableBiConsumer.accept(LootTables.ABANDONED_MINESHAFT_CHEST, 
/*      */         
/*   46 */         LootTable.builder()
/*   47 */         .pool(LootPool.builder()
/*      */           
/*   49 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*   50 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_APPLE).weight(20))
/*   51 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ENCHANTED_GOLDEN_APPLE))
/*   52 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.NAME_TAG).weight(30))
/*   53 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BOOK).weight(10).apply((LootFunction.Builder)EnchantRandomlyLootFunction.builder(this.registries)))
/*   54 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_PICKAXE).weight(5))
/*   55 */           .with((LootPoolEntry.Builder)EmptyEntry.builder().weight(5)))
/*      */         
/*   57 */         .pool(LootPool.builder()
/*      */           
/*   59 */           .rolls((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 4.0F))
/*   60 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_INGOT).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 5.0F))))
/*   61 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLD_INGOT).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/*   62 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.REDSTONE).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(4.0F, 9.0F))))
/*   63 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LAPIS_LAZULI).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(4.0F, 9.0F))))
/*   64 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND).weight(3).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 2.0F))))
/*   65 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.COAL).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(3.0F, 8.0F))))
/*   66 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BREAD).weight(15).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/*   67 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GLOW_BERRIES).weight(15).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(3.0F, 6.0F))))
/*   68 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.MELON_SEEDS).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 4.0F))))
/*   69 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.PUMPKIN_SEEDS).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 4.0F))))
/*   70 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BEETROOT_SEEDS).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 4.0F)))))
/*      */         
/*   72 */         .pool(LootPool.builder()
/*      */           
/*   74 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(3.0F))
/*   75 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.RAIL).weight(20).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(4.0F, 8.0F))))
/*   76 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.POWERED_RAIL).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 4.0F))))
/*   77 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.DETECTOR_RAIL).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 4.0F))))
/*   78 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.ACTIVATOR_RAIL).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 4.0F))))
/*   79 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.TORCH).weight(15).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 16.0F))))));
/*      */ 
/*      */     
/*   82 */     lootTableBiConsumer.accept(LootTables.BASTION_BRIDGE_CHEST, createBastionBridgeChestTableBuilder());
/*   83 */     lootTableBiConsumer.accept(LootTables.BASTION_HOGLIN_STABLE_CHEST, createBastionHoglinStableChestTableBuilder());
/*   84 */     lootTableBiConsumer.accept(LootTables.BASTION_OTHER_CHEST, createBastionOtherChestTableBuilder());
/*   85 */     lootTableBiConsumer.accept(LootTables.BASTION_TREASURE_CHEST, createBastionTreasureChestTableBuilder());
/*   86 */     lootTableBiConsumer.accept(LootTables.BURIED_TREASURE_CHEST, 
/*      */         
/*   88 */         LootTable.builder()
/*   89 */         .pool(LootPool.builder().rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F)).with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.HEART_OF_THE_SEA)))
/*   90 */         .pool(LootPool.builder()
/*      */           
/*   92 */           .rolls((LootNumberProvider)UniformLootNumberProvider.create(5.0F, 8.0F))
/*   93 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_INGOT).weight(20).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 4.0F))))
/*   94 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLD_INGOT).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 4.0F))))
/*   95 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.TNT).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 2.0F)))))
/*      */         
/*   97 */         .pool(LootPool.builder()
/*      */           
/*   99 */           .rolls((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))
/*  100 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.EMERALD).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(4.0F, 8.0F))))
/*  101 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 2.0F))))
/*  102 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.PRISMARINE_CRYSTALS).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 5.0F)))))
/*      */         
/*  104 */         .pool(LootPool.builder()
/*      */           
/*  106 */           .rolls((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))
/*  107 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LEATHER_CHESTPLATE))
/*  108 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_SWORD)))
/*      */         
/*  110 */         .pool(LootPool.builder()
/*      */           
/*  112 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(2.0F))
/*  113 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.COOKED_COD).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 4.0F))))
/*  114 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.COOKED_SALMON).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 4.0F)))))
/*      */         
/*  116 */         .pool(LootPool.builder()
/*      */           
/*  118 */           .rolls((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 2.0F))
/*  119 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.POTION)).apply((LootFunction.Builder)SetPotionLootFunction.builder(Potions.WATER_BREATHING))));
/*      */ 
/*      */ 
/*      */     
/*  123 */     lootTableBiConsumer.accept(LootTables.ANCIENT_CITY_CHEST, createAncientCityChestTableBuilder());
/*  124 */     lootTableBiConsumer.accept(LootTables.ANCIENT_CITY_ICE_BOX_CHEST, 
/*      */         
/*  126 */         LootTable.builder()
/*  127 */         .pool(LootPool.builder()
/*      */           
/*  129 */           .rolls((LootNumberProvider)UniformLootNumberProvider.create(4.0F, 10.0F))
/*  130 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SUSPICIOUS_STEW).weight(1).apply((LootFunction.Builder)SetStewEffectLootFunction.builder()
/*      */ 
/*      */ 
/*      */ 
/*      */               
/*  135 */               .withEffect(StatusEffects.NIGHT_VISION, (LootNumberProvider)UniformLootNumberProvider.create(7.0F, 10.0F))
/*  136 */               .withEffect(StatusEffects.BLINDNESS, (LootNumberProvider)UniformLootNumberProvider.create(5.0F, 7.0F)))
/*      */             
/*  138 */             .apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 6.0F))))
/*      */           
/*  140 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_CARROT).weight(1).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 10.0F))))
/*  141 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BAKED_POTATO).weight(1).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 10.0F))))
/*  142 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.PACKED_ICE).weight(2).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 6.0F))))
/*  143 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SNOWBALL).weight(4).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 6.0F))))));
/*      */ 
/*      */     
/*  146 */     lootTableBiConsumer.accept(LootTables.DESERT_PYRAMID_CHEST, createDesertPyramidChestTableBuilder());
/*  147 */     lootTableBiConsumer.accept(LootTables.END_CITY_TREASURE_CHEST, createEndCityTreasureChestTableBuilder());
/*  148 */     lootTableBiConsumer.accept(LootTables.IGLOO_CHEST_CHEST, 
/*      */         
/*  150 */         LootTable.builder()
/*  151 */         .pool(LootPool.builder()
/*      */           
/*  153 */           .rolls((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 8.0F))
/*  154 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.APPLE).weight(15).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/*  155 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.COAL).weight(15).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 4.0F))))
/*  156 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLD_NUGGET).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/*  157 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.STONE_AXE).weight(2))
/*  158 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ROTTEN_FLESH).weight(10))
/*  159 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.EMERALD))
/*  160 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.WHEAT).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 3.0F)))))
/*      */         
/*  162 */         .pool(LootPool.builder().rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F)).with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_APPLE))));
/*      */     
/*  164 */     lootTableBiConsumer.accept(LootTables.JUNGLE_TEMPLE_CHEST, createJungleTempleChestTableBuilder());
/*  165 */     lootTableBiConsumer.accept(LootTables.JUNGLE_TEMPLE_DISPENSER_CHEST, 
/*      */         
/*  167 */         LootTable.builder()
/*  168 */         .pool(LootPool.builder()
/*      */           
/*  170 */           .rolls((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 2.0F))
/*  171 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ARROW).weight(30).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 7.0F))))));
/*      */ 
/*      */     
/*  174 */     lootTableBiConsumer.accept(LootTables.NETHER_BRIDGE_CHEST, createNetherBridgeChestTableBuilder());
/*  175 */     lootTableBiConsumer.accept(LootTables.PILLAGER_OUTPOST_CHEST, createPillagerOutpostChestTableBuilder());
/*  176 */     lootTableBiConsumer.accept(LootTables.SHIPWRECK_MAP_CHEST, createShipwreckMapChestTableBuilder());
/*  177 */     lootTableBiConsumer.accept(LootTables.SHIPWRECK_SUPPLY_CHEST, createShipwreckSupplyChestTableBuilder());
/*  178 */     lootTableBiConsumer.accept(LootTables.SHIPWRECK_TREASURE_CHEST, createShipwreckTreasureChestTableBuilder());
/*  179 */     lootTableBiConsumer.accept(LootTables.SIMPLE_DUNGEON_CHEST, 
/*      */         
/*  181 */         LootTable.builder()
/*  182 */         .pool(LootPool.builder()
/*      */           
/*  184 */           .rolls((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))
/*  185 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LEATHER).weight(20).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 5.0F))))
/*  186 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_APPLE).weight(15))
/*  187 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ENCHANTED_GOLDEN_APPLE).weight(2))
/*  188 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.MUSIC_DISC_OTHERSIDE).weight(2))
/*  189 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.MUSIC_DISC_13).weight(15))
/*  190 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.MUSIC_DISC_CAT).weight(15))
/*  191 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.NAME_TAG).weight(20))
/*  192 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_HORSE_ARMOR).weight(10))
/*  193 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_HORSE_ARMOR).weight(15))
/*  194 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND_HORSE_ARMOR).weight(5))
/*  195 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BOOK).weight(10).apply((LootFunction.Builder)EnchantRandomlyLootFunction.builder(this.registries))))
/*      */         
/*  197 */         .pool(LootPool.builder()
/*      */           
/*  199 */           .rolls((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 4.0F))
/*  200 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_INGOT).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 4.0F))))
/*  201 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLD_INGOT).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 4.0F))))
/*  202 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BREAD).weight(20))
/*  203 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.WHEAT).weight(20).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 4.0F))))
/*  204 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BUCKET).weight(10))
/*  205 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.REDSTONE).weight(15).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 4.0F))))
/*  206 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.COAL).weight(15).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 4.0F))))
/*  207 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.MELON_SEEDS).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 4.0F))))
/*  208 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.PUMPKIN_SEEDS).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 4.0F))))
/*  209 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BEETROOT_SEEDS).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 4.0F)))))
/*      */         
/*  211 */         .pool(LootPool.builder()
/*      */           
/*  213 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(3.0F))
/*  214 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BONE).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 8.0F))))
/*  215 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GUNPOWDER).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 8.0F))))
/*  216 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ROTTEN_FLESH).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 8.0F))))
/*  217 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.STRING).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 8.0F))))));
/*      */ 
/*      */     
/*  220 */     lootTableBiConsumer.accept(LootTables.SPAWN_BONUS_CHEST, 
/*      */         
/*  222 */         LootTable.builder()
/*  223 */         .pool(LootPool.builder()
/*      */           
/*  225 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  226 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.STONE_AXE))
/*  227 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.WOODEN_AXE).weight(3)))
/*      */         
/*  229 */         .pool(LootPool.builder()
/*      */           
/*  231 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  232 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.STONE_PICKAXE))
/*  233 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.WOODEN_PICKAXE).weight(3)))
/*      */         
/*  235 */         .pool(LootPool.builder()
/*      */           
/*  237 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(3.0F))
/*  238 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.APPLE).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 2.0F))))
/*  239 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BREAD).weight(3).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 2.0F))))
/*  240 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SALMON).weight(3).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 2.0F)))))
/*      */         
/*  242 */         .pool(LootPool.builder()
/*      */           
/*  244 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(4.0F))
/*  245 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.STICK).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 12.0F))))
/*  246 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.OAK_PLANKS).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 12.0F))))
/*  247 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.OAK_LOG).weight(3).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/*  248 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.SPRUCE_LOG).weight(3).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/*  249 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.BIRCH_LOG).weight(3).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/*  250 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.JUNGLE_LOG).weight(3).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/*  251 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.ACACIA_LOG).weight(3).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/*  252 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.DARK_OAK_LOG).weight(3).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/*  253 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.MANGROVE_LOG).weight(3).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))));
/*      */ 
/*      */     
/*  256 */     lootTableBiConsumer.accept(LootTables.STRONGHOLD_CORRIDOR_CHEST, createStrongholdCorridorChestTableBuilder());
/*  257 */     lootTableBiConsumer.accept(LootTables.STRONGHOLD_CROSSING_CHEST, 
/*      */         
/*  259 */         LootTable.builder()
/*  260 */         .pool(LootPool.builder()
/*      */           
/*  262 */           .rolls((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 4.0F))
/*  263 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_INGOT).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 5.0F))))
/*  264 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLD_INGOT).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/*  265 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.REDSTONE).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(4.0F, 9.0F))))
/*  266 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.COAL).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(3.0F, 8.0F))))
/*  267 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BREAD).weight(15).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/*  268 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.APPLE).weight(15).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/*  269 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_PICKAXE))
/*  270 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BOOK).apply((LootFunction.Builder)EnchantWithLevelsLootFunction.builder(this.registries, (LootNumberProvider)ConstantLootNumberProvider.create(30.0F))))));
/*      */ 
/*      */     
/*  273 */     lootTableBiConsumer.accept(LootTables.STRONGHOLD_LIBRARY_CHEST, createStrongholdLibraryChestTableBuilder());
/*  274 */     lootTableBiConsumer.accept(LootTables.UNDERWATER_RUIN_BIG_CHEST, 
/*      */         
/*  276 */         LootTable.builder()
/*  277 */         .pool(LootPool.builder()
/*      */           
/*  279 */           .rolls((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 8.0F))
/*  280 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.COAL).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 4.0F))))
/*  281 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLD_NUGGET).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/*  282 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.EMERALD))
/*  283 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.WHEAT).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 3.0F)))))
/*      */         
/*  285 */         .pool(LootPool.builder()
/*      */           
/*  287 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  288 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_APPLE))
/*  289 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BOOK).weight(5).apply((LootFunction.Builder)EnchantRandomlyLootFunction.builder(this.registries)))
/*  290 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LEATHER_CHESTPLATE))
/*  291 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_HELMET))
/*  292 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.FISHING_ROD).weight(5).apply((LootFunction.Builder)EnchantRandomlyLootFunction.builder(this.registries)))
/*      */           
/*  294 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.MAP).weight(10).apply((LootFunction.Builder)ExplorationMapLootFunction.builder().withDestination(StructureTags.ON_TREASURE_MAPS).withDecoration(MapDecorationTypes.RED_X).withZoom((byte)1).withSkipExistingChunks(false)).apply((LootFunction.Builder)SetNameLootFunction.builder((Text)Text.translatable("filled_map.buried_treasure"), SetNameLootFunction.Target.ITEM_NAME)))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  307 */     lootTableBiConsumer.accept(LootTables.UNDERWATER_RUIN_SMALL_CHEST, 
/*      */         
/*  309 */         LootTable.builder()
/*  310 */         .pool(LootPool.builder()
/*      */           
/*  312 */           .rolls((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 8.0F))
/*  313 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.COAL).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 4.0F))))
/*  314 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.STONE_AXE).weight(2))
/*  315 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ROTTEN_FLESH).weight(5))
/*  316 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.EMERALD))
/*  317 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.WHEAT).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 3.0F)))))
/*      */         
/*  319 */         .pool(LootPool.builder()
/*      */           
/*  321 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  322 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LEATHER_CHESTPLATE))
/*  323 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_HELMET))
/*  324 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.FISHING_ROD).weight(5).apply((LootFunction.Builder)EnchantRandomlyLootFunction.builder(this.registries)))
/*      */           
/*  326 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.MAP).weight(5).apply((LootFunction.Builder)ExplorationMapLootFunction.builder().withDestination(StructureTags.ON_TREASURE_MAPS).withDecoration(MapDecorationTypes.RED_X).withZoom((byte)1).withSkipExistingChunks(false)).apply((LootFunction.Builder)SetNameLootFunction.builder((Text)Text.translatable("filled_map.buried_treasure"), SetNameLootFunction.Target.ITEM_NAME)))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  339 */     lootTableBiConsumer.accept(LootTables.VILLAGE_WEAPONSMITH_CHEST, 
/*      */         
/*  341 */         LootTable.builder()
/*  342 */         .pool(LootPool.builder()
/*      */           
/*  344 */           .rolls((LootNumberProvider)UniformLootNumberProvider.create(3.0F, 8.0F))
/*  345 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND).weight(3).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/*  346 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_INGOT).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 5.0F))))
/*  347 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLD_INGOT).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/*  348 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BREAD).weight(15).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/*  349 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.APPLE).weight(15).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/*  350 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_PICKAXE).weight(5))
/*  351 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_SWORD).weight(5))
/*  352 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_CHESTPLATE).weight(5))
/*  353 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_HELMET).weight(5))
/*  354 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_LEGGINGS).weight(5))
/*  355 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_BOOTS).weight(5))
/*  356 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.OBSIDIAN).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(3.0F, 7.0F))))
/*  357 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.OAK_SAPLING).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(3.0F, 7.0F))))
/*  358 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SADDLE).weight(3))
/*  359 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_HORSE_ARMOR))
/*  360 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_HORSE_ARMOR))
/*  361 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND_HORSE_ARMOR)))
/*      */         
/*  363 */         .pool(LootPool.builder()
/*      */           
/*  365 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  366 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BUNDLE).weight(1).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))))
/*  367 */           .with((LootPoolEntry.Builder)EmptyEntry.builder().weight(2))));
/*      */ 
/*      */     
/*  370 */     lootTableBiConsumer.accept(LootTables.VILLAGE_TOOLSMITH_CHEST, 
/*      */         
/*  372 */         LootTable.builder()
/*  373 */         .pool(LootPool.builder()
/*      */           
/*  375 */           .rolls((LootNumberProvider)UniformLootNumberProvider.create(3.0F, 8.0F))
/*  376 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND).weight(1).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/*  377 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_INGOT).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 5.0F))))
/*  378 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLD_INGOT).weight(1).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/*  379 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BREAD).weight(15).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/*  380 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_PICKAXE).weight(5))
/*  381 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.COAL).weight(1).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/*  382 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.STICK).weight(20).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/*  383 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_SHOVEL).weight(5))));
/*      */ 
/*      */     
/*  386 */     lootTableBiConsumer.accept(LootTables.VILLAGE_CARTOGRAPHER_CHEST, 
/*      */         
/*  388 */         LootTable.builder()
/*  389 */         .pool(LootPool.builder()
/*      */           
/*  391 */           .rolls((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 5.0F))
/*  392 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.MAP).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/*  393 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.PAPER).weight(15).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 5.0F))))
/*  394 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.COMPASS).weight(5))
/*  395 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BREAD).weight(15).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 4.0F))))
/*  396 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.STICK).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 2.0F)))))
/*      */         
/*  398 */         .pool(LootPool.builder()
/*      */           
/*  400 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  401 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BUNDLE).weight(1).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))))
/*  402 */           .with((LootPoolEntry.Builder)EmptyEntry.builder().weight(2))));
/*      */ 
/*      */     
/*  405 */     lootTableBiConsumer.accept(LootTables.VILLAGE_MASON_CHEST, 
/*      */         
/*  407 */         LootTable.builder()
/*  408 */         .pool(LootPool.builder()
/*      */           
/*  410 */           .rolls((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 5.0F))
/*  411 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.CLAY_BALL).weight(1).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/*  412 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.FLOWER_POT).weight(1))
/*  413 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.STONE).weight(2))
/*  414 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.STONE_BRICKS).weight(2))
/*  415 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BREAD).weight(4).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 4.0F))))
/*  416 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.YELLOW_DYE).weight(1))
/*  417 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.SMOOTH_STONE).weight(1))
/*  418 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.EMERALD).weight(1))));
/*      */ 
/*      */     
/*  421 */     lootTableBiConsumer.accept(LootTables.VILLAGE_ARMORER_CHEST, 
/*      */         
/*  423 */         LootTable.builder()
/*  424 */         .pool(LootPool.builder()
/*      */           
/*  426 */           .rolls((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 5.0F))
/*  427 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_INGOT).weight(2).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/*  428 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BREAD).weight(4).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 4.0F))))
/*  429 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_HELMET).weight(1))
/*  430 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.EMERALD).weight(1))));
/*      */ 
/*      */     
/*  433 */     lootTableBiConsumer.accept(LootTables.VILLAGE_SHEPARD_CHEST, 
/*      */         
/*  435 */         LootTable.builder()
/*  436 */         .pool(LootPool.builder()
/*      */           
/*  438 */           .rolls((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 5.0F))
/*  439 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.WHITE_WOOL).weight(6).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 8.0F))))
/*  440 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.BLACK_WOOL).weight(3).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/*  441 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.GRAY_WOOL).weight(2).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/*  442 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.BROWN_WOOL).weight(2).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/*  443 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.LIGHT_GRAY_WOOL).weight(2).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/*  444 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.EMERALD).weight(1))
/*  445 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SHEARS).weight(1))
/*  446 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.WHEAT).weight(6).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 6.0F))))));
/*      */ 
/*      */     
/*  449 */     lootTableBiConsumer.accept(LootTables.VILLAGE_BUTCHER_CHEST, 
/*      */         
/*  451 */         LootTable.builder()
/*  452 */         .pool(LootPool.builder()
/*      */           
/*  454 */           .rolls((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 5.0F))
/*  455 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.EMERALD).weight(1))
/*  456 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.PORKCHOP).weight(6).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/*  457 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.WHEAT).weight(6).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/*  458 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BEEF).weight(6).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/*  459 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.MUTTON).weight(6).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/*  460 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.COAL).weight(3).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))));
/*      */ 
/*      */     
/*  463 */     lootTableBiConsumer.accept(LootTables.VILLAGE_FLETCHER_CHEST, 
/*      */         
/*  465 */         LootTable.builder()
/*  466 */         .pool(LootPool.builder()
/*      */           
/*  468 */           .rolls((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 5.0F))
/*  469 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.EMERALD).weight(1))
/*  470 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ARROW).weight(2).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/*  471 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.FEATHER).weight(6).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/*  472 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.EGG).weight(2).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/*  473 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.FLINT).weight(6).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/*  474 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.STICK).weight(6).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))));
/*      */ 
/*      */     
/*  477 */     lootTableBiConsumer.accept(LootTables.VILLAGE_FISHER_CHEST, 
/*      */         
/*  479 */         LootTable.builder()
/*  480 */         .pool(LootPool.builder()
/*      */           
/*  482 */           .rolls((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 5.0F))
/*  483 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.EMERALD).weight(1))
/*  484 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.COD).weight(2).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/*  485 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SALMON).weight(1).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/*  486 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.WATER_BUCKET).weight(1).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/*  487 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BARREL).weight(1).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/*  488 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.WHEAT_SEEDS).weight(3).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/*  489 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.COAL).weight(2).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))));
/*      */ 
/*      */     
/*  492 */     lootTableBiConsumer.accept(LootTables.VILLAGE_TANNERY_CHEST, 
/*      */         
/*  494 */         LootTable.builder()
/*  495 */         .pool(LootPool.builder()
/*      */           
/*  497 */           .rolls((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 5.0F))
/*  498 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LEATHER).weight(1).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/*  499 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LEATHER_CHESTPLATE).weight(2))
/*  500 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LEATHER_BOOTS).weight(2))
/*  501 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LEATHER_HELMET).weight(2))
/*  502 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BREAD).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 4.0F))))
/*  503 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LEATHER_LEGGINGS).weight(2))
/*  504 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SADDLE).weight(1))
/*  505 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.EMERALD).weight(1).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 4.0F)))))
/*      */         
/*  507 */         .pool(LootPool.builder()
/*      */           
/*  509 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  510 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BUNDLE).weight(1).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))))
/*  511 */           .with((LootPoolEntry.Builder)EmptyEntry.builder().weight(2))));
/*      */ 
/*      */     
/*  514 */     lootTableBiConsumer.accept(LootTables.VILLAGE_TEMPLE_CHEST, 
/*      */         
/*  516 */         LootTable.builder()
/*  517 */         .pool(LootPool.builder()
/*      */           
/*  519 */           .rolls((LootNumberProvider)UniformLootNumberProvider.create(3.0F, 8.0F))
/*  520 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.REDSTONE).weight(2).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 4.0F))))
/*  521 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BREAD).weight(7).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 4.0F))))
/*  522 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ROTTEN_FLESH).weight(7).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 4.0F))))
/*  523 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LAPIS_LAZULI).weight(1).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 4.0F))))
/*  524 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLD_INGOT).weight(1).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 4.0F))))
/*  525 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.EMERALD).weight(1).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 4.0F))))));
/*      */ 
/*      */     
/*  528 */     lootTableBiConsumer.accept(LootTables.VILLAGE_PLAINS_CHEST, 
/*      */         
/*  530 */         LootTable.builder()
/*  531 */         .pool(LootPool.builder()
/*      */           
/*  533 */           .rolls((LootNumberProvider)UniformLootNumberProvider.create(3.0F, 8.0F))
/*  534 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLD_NUGGET).weight(1).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/*  535 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DANDELION).weight(2))
/*  536 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.POPPY).weight(1))
/*  537 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.POTATO).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 7.0F))))
/*  538 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BREAD).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 4.0F))))
/*  539 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.APPLE).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 5.0F))))
/*  540 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BOOK).weight(1))
/*  541 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.FEATHER).weight(1))
/*  542 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.EMERALD).weight(2).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 4.0F))))
/*  543 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.OAK_SAPLING).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 2.0F)))))
/*      */         
/*  545 */         .pool(LootPool.builder()
/*      */           
/*  547 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  548 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BUNDLE).weight(1).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))))
/*  549 */           .with((LootPoolEntry.Builder)EmptyEntry.builder().weight(2))));
/*      */ 
/*      */     
/*  552 */     lootTableBiConsumer.accept(LootTables.VILLAGE_TAIGA_HOUSE_CHEST, 
/*      */         
/*  554 */         LootTable.builder()
/*  555 */         .pool(LootPool.builder()
/*      */           
/*  557 */           .rolls((LootNumberProvider)UniformLootNumberProvider.create(3.0F, 8.0F))
/*  558 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_NUGGET).weight(1).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 5.0F))))
/*  559 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.FERN).weight(2))
/*  560 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LARGE_FERN).weight(2))
/*  561 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.POTATO).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 7.0F))))
/*  562 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SWEET_BERRIES).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 7.0F))))
/*  563 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BREAD).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 4.0F))))
/*  564 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.PUMPKIN_SEEDS).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 5.0F))))
/*  565 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.PUMPKIN_PIE).weight(1))
/*  566 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.EMERALD).weight(2).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 4.0F))))
/*  567 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.SPRUCE_SAPLING).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 5.0F))))
/*  568 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SPRUCE_SIGN).weight(1))
/*  569 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SPRUCE_LOG).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 5.0F)))))
/*      */         
/*  571 */         .pool(LootPool.builder()
/*      */           
/*  573 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  574 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BUNDLE).weight(1).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))))
/*  575 */           .with((LootPoolEntry.Builder)EmptyEntry.builder().weight(2))));
/*      */ 
/*      */     
/*  578 */     lootTableBiConsumer.accept(LootTables.VILLAGE_SAVANNA_HOUSE_CHEST, 
/*      */         
/*  580 */         LootTable.builder()
/*  581 */         .pool(LootPool.builder()
/*      */           
/*  583 */           .rolls((LootNumberProvider)UniformLootNumberProvider.create(3.0F, 8.0F))
/*  584 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLD_NUGGET).weight(1).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/*  585 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SHORT_GRASS).weight(5))
/*  586 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.TALL_GRASS).weight(5))
/*  587 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BREAD).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 4.0F))))
/*  588 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.WHEAT_SEEDS).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 5.0F))))
/*  589 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.EMERALD).weight(2).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 4.0F))))
/*  590 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.ACACIA_SAPLING).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 2.0F))))
/*  591 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SADDLE).weight(1))
/*  592 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.TORCH).weight(1).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 2.0F))))
/*  593 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BUCKET).weight(1)))
/*      */         
/*  595 */         .pool(LootPool.builder()
/*      */           
/*  597 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  598 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BUNDLE).weight(1).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))))
/*  599 */           .with((LootPoolEntry.Builder)EmptyEntry.builder().weight(2))));
/*      */ 
/*      */     
/*  602 */     lootTableBiConsumer.accept(LootTables.VILLAGE_SNOWY_HOUSE_CHEST, 
/*      */         
/*  604 */         LootTable.builder()
/*  605 */         .pool(LootPool.builder()
/*      */           
/*  607 */           .rolls((LootNumberProvider)UniformLootNumberProvider.create(3.0F, 8.0F))
/*  608 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.BLUE_ICE).weight(1))
/*  609 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.SNOW_BLOCK).weight(4))
/*  610 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.POTATO).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 7.0F))))
/*  611 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BREAD).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 4.0F))))
/*  612 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BEETROOT_SEEDS).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 5.0F))))
/*  613 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BEETROOT_SOUP).weight(1))
/*  614 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.FURNACE).weight(1))
/*  615 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.EMERALD).weight(1).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 4.0F))))
/*  616 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SNOWBALL).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 7.0F))))
/*  617 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.COAL).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 4.0F)))))
/*      */         
/*  619 */         .pool(LootPool.builder()
/*      */           
/*  621 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  622 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BUNDLE).weight(1).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))))
/*  623 */           .with((LootPoolEntry.Builder)EmptyEntry.builder().weight(2))));
/*      */ 
/*      */     
/*  626 */     lootTableBiConsumer.accept(LootTables.VILLAGE_DESERT_HOUSE_CHEST, 
/*      */         
/*  628 */         LootTable.builder()
/*  629 */         .pool(LootPool.builder()
/*      */           
/*  631 */           .rolls((LootNumberProvider)UniformLootNumberProvider.create(3.0F, 8.0F))
/*  632 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.CLAY_BALL).weight(1))
/*  633 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GREEN_DYE).weight(1))
/*  634 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.CACTUS).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 4.0F))))
/*  635 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.WHEAT).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 7.0F))))
/*  636 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BREAD).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 4.0F))))
/*  637 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BOOK).weight(1))
/*  638 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.DEAD_BUSH).weight(2).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/*  639 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.EMERALD).weight(1).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F)))))
/*      */         
/*  641 */         .pool(LootPool.builder()
/*      */           
/*  643 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  644 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BUNDLE).weight(1).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))))
/*  645 */           .with((LootPoolEntry.Builder)EmptyEntry.builder().weight(2))));
/*      */ 
/*      */     
/*  648 */     lootTableBiConsumer.accept(LootTables.WOODLAND_MANSION_CHEST, createWoodlandMansionChestTableBuilder());
/*  649 */     lootTableBiConsumer.accept(LootTables.RUINED_PORTAL_CHEST, 
/*      */         
/*  651 */         LootTable.builder()
/*  652 */         .pool(LootPool.builder()
/*      */           
/*  654 */           .rolls((LootNumberProvider)UniformLootNumberProvider.create(4.0F, 8.0F))
/*  655 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.OBSIDIAN).weight(40).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 2.0F))))
/*  656 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.FLINT).weight(40).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 4.0F))))
/*  657 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_NUGGET).weight(40).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(9.0F, 18.0F))))
/*  658 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.FLINT_AND_STEEL).weight(40))
/*  659 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.FIRE_CHARGE).weight(40))
/*  660 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_APPLE).weight(15))
/*  661 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLD_NUGGET).weight(15).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(4.0F, 24.0F))))
/*  662 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_SWORD).weight(15).apply((LootFunction.Builder)EnchantRandomlyLootFunction.builder(this.registries)))
/*  663 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_AXE).weight(15).apply((LootFunction.Builder)EnchantRandomlyLootFunction.builder(this.registries)))
/*  664 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_HOE).weight(15).apply((LootFunction.Builder)EnchantRandomlyLootFunction.builder(this.registries)))
/*  665 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_SHOVEL).weight(15).apply((LootFunction.Builder)EnchantRandomlyLootFunction.builder(this.registries)))
/*  666 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_PICKAXE).weight(15).apply((LootFunction.Builder)EnchantRandomlyLootFunction.builder(this.registries)))
/*  667 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_BOOTS).weight(15).apply((LootFunction.Builder)EnchantRandomlyLootFunction.builder(this.registries)))
/*  668 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_CHESTPLATE).weight(15).apply((LootFunction.Builder)EnchantRandomlyLootFunction.builder(this.registries)))
/*  669 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_HELMET).weight(15).apply((LootFunction.Builder)EnchantRandomlyLootFunction.builder(this.registries)))
/*  670 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_LEGGINGS).weight(15).apply((LootFunction.Builder)EnchantRandomlyLootFunction.builder(this.registries)))
/*  671 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GLISTERING_MELON_SLICE).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(4.0F, 12.0F))))
/*  672 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_HORSE_ARMOR).weight(5))
/*  673 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LIGHT_WEIGHTED_PRESSURE_PLATE).weight(5))
/*  674 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_CARROT).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(4.0F, 12.0F))))
/*  675 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.CLOCK).weight(5))
/*  676 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLD_INGOT).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 8.0F))))
/*  677 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BELL).weight(1))
/*  678 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ENCHANTED_GOLDEN_APPLE).weight(1))
/*  679 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLD_BLOCK).weight(1).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 2.0F)))))
/*      */         
/*  681 */         .pool(LootPool.builder()
/*      */           
/*  683 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  684 */           .with((LootPoolEntry.Builder)EmptyEntry.builder().weight(1))
/*  685 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LODESTONE).weight(2).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 2.0F))))));
/*      */ 
/*      */     
/*  688 */     lootTableBiConsumer.accept(LootTables.TRIAL_CHAMBERS_CORRIDOR_DISPENSER, 
/*      */         
/*  690 */         LootTable.builder()
/*  691 */         .pool(LootPool.builder()
/*      */           
/*  693 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  694 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ARROW).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(4.0F, 8.0F))))));
/*      */ 
/*      */     
/*  697 */     lootTableBiConsumer.accept(LootTables.TRIAL_CHAMBERS_WATER_DISPENSER, 
/*      */         
/*  699 */         LootTable.builder()
/*  700 */         .pool(LootPool.builder()
/*      */           
/*  702 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  703 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.WATER_BUCKET).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))))));
/*      */ 
/*      */     
/*  706 */     lootTableBiConsumer.accept(LootTables.TRIAL_CHAMBERS_CHAMBER_DISPENSER, 
/*      */         
/*  708 */         LootTable.builder()
/*  709 */         .pool(LootPool.builder()
/*      */           
/*  711 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  712 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.WATER_BUCKET).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))).weight(4))
/*  713 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ARROW).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(4.0F, 8.0F))).weight(4))
/*  714 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SNOWBALL).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(4.0F, 8.0F))).weight(6))
/*  715 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.EGG).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(4.0F, 8.0F))).weight(2))
/*  716 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.FIRE_CHARGE).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(4.0F, 8.0F))).weight(6))
/*      */           
/*  718 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SPLASH_POTION).apply((LootFunction.Builder)SetPotionLootFunction.builder(Potions.SLOWNESS)).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 5.0F))).weight(1))
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  724 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SPLASH_POTION).apply((LootFunction.Builder)SetPotionLootFunction.builder(Potions.POISON)).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 5.0F))).weight(1))
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  730 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SPLASH_POTION).apply((LootFunction.Builder)SetPotionLootFunction.builder(Potions.WEAKNESS)).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 5.0F))).weight(1))
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  736 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LINGERING_POTION).apply((LootFunction.Builder)SetPotionLootFunction.builder(Potions.SLOWNESS)).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 5.0F))).weight(1))
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  742 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LINGERING_POTION).apply((LootFunction.Builder)SetPotionLootFunction.builder(Potions.POISON)).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 5.0F))).weight(1))
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  748 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LINGERING_POTION).apply((LootFunction.Builder)SetPotionLootFunction.builder(Potions.WEAKNESS)).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 5.0F))).weight(1))
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  754 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LINGERING_POTION).apply((LootFunction.Builder)SetPotionLootFunction.builder(Potions.HEALING)).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 5.0F))).weight(1))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  761 */     lootTableBiConsumer.accept(LootTables.TRIAL_CHAMBERS_CORRIDOR_POT, 
/*      */         
/*  763 */         LootTable.builder()
/*  764 */         .pool(LootPool.builder()
/*      */           
/*  766 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  767 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.EMERALD).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))).weight(125))
/*  768 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ARROW).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 8.0F))).weight(100))
/*  769 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_INGOT).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 2.0F))).weight(100))
/*  770 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.TRIAL_KEY).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))).weight(10))
/*  771 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.MUSIC_DISC_CREATOR_MUSIC_BOX).weight(5))
/*  772 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 2.0F))).weight(5))
/*  773 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.EMERALD_BLOCK).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))).weight(5))
/*  774 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND_BLOCK).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))).weight(1))));
/*      */ 
/*      */     
/*  777 */     lootTableBiConsumer.accept(LootTables.TRIAL_CHAMBERS_SUPPLY_CHEST, 
/*      */         
/*  779 */         LootTable.builder()
/*  780 */         .pool(LootPool.builder()
/*      */           
/*  782 */           .rolls((LootNumberProvider)UniformLootNumberProvider.create(3.0F, 5.0F))
/*  783 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ARROW).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(4.0F, 14.0F))).weight(2))
/*      */           
/*  785 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.TIPPED_ARROW).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(4.0F, 8.0F))).apply((LootFunction.Builder)SetPotionLootFunction.builder(Potions.POISON)).weight(1))
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  791 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.TIPPED_ARROW).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(4.0F, 8.0F))).apply((LootFunction.Builder)SetPotionLootFunction.builder(Potions.SLOWNESS)).weight(1))
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  796 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BAKED_POTATO).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 4.0F))).weight(2))
/*  797 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GLOW_BERRIES).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 10.0F))).weight(2))
/*  798 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ACACIA_PLANKS).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(3.0F, 6.0F))).weight(1))
/*  799 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.MOSS_BLOCK).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 5.0F))).weight(1))
/*  800 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BONE_MEAL).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 5.0F))).weight(1))
/*  801 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.TUFF).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(5.0F, 10.0F))).weight(1))
/*  802 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.TORCH).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(3.0F, 6.0F))).weight(1))
/*      */           
/*  804 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.POTION).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(2.0F))).apply((LootFunction.Builder)SetPotionLootFunction.builder(Potions.REGENERATION)))
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  809 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.POTION).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(2.0F))).apply((LootFunction.Builder)SetPotionLootFunction.builder(Potions.STRENGTH)))
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  814 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.STONE_PICKAXE).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))).apply((LootFunction.Builder)SetDamageLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.15F, 0.8F))).weight(2))
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  819 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.MILK_BUCKET).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))))));
/*      */ 
/*      */     
/*  822 */     lootTableBiConsumer.accept(LootTables.TRIAL_CHAMBERS_ENTRANCE_CHEST, 
/*      */         
/*  824 */         LootTable.builder()
/*  825 */         .pool(LootPool.builder()
/*      */           
/*  827 */           .rolls((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 3.0F))
/*  828 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.TRIAL_KEY).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))).weight(1))
/*  829 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.STICK).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 5.0F))).weight(5))
/*  830 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.WOODEN_AXE).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))).weight(10))
/*  831 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.HONEYCOMB).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 8.0F))).weight(10))
/*  832 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ARROW).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(5.0F, 10.0F))).weight(10))));
/*      */ 
/*      */     
/*  835 */     lootTableBiConsumer.accept(LootTables.TRIAL_CHAMBERS_INTERSECTION_CHEST, 
/*      */         
/*  837 */         LootTable.builder()
/*  838 */         .pool(LootPool.builder()
/*      */           
/*  840 */           .rolls((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))
/*  841 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND_BLOCK).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))).weight(1))
/*  842 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.EMERALD_BLOCK).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))).weight(5))
/*      */           
/*  844 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND_AXE).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))).apply((LootFunction.Builder)SetDamageLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.1F, 0.5F))).weight(5))
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  850 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND_PICKAXE).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))).apply((LootFunction.Builder)SetDamageLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.1F, 0.5F))).weight(5))
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  855 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 2.0F))).weight(10))
/*  856 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.CAKE).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 4.0F))).weight(20))
/*  857 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.AMETHYST_SHARD).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(8.0F, 20.0F))).weight(20))
/*  858 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_BLOCK).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 2.0F))).weight(20))));
/*      */ 
/*      */     
/*  861 */     lootTableBiConsumer.accept(LootTables.TRIAL_CHAMBERS_INTERSECTION_BARREL_CHEST, 
/*      */         
/*  863 */         LootTable.builder()
/*  864 */         .pool(LootPool.builder()
/*      */           
/*  866 */           .rolls((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))
/*      */           
/*  868 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND_AXE).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))).apply((LootFunction.Builder)SetDamageLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.4F, 0.9F))).apply((LootFunction.Builder)EnchantRandomlyLootFunction.builder(this.registries)).weight(1))
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  875 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND_PICKAXE).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))).apply((LootFunction.Builder)SetDamageLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.15F, 0.8F))).weight(1))
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  880 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))).weight(1))
/*      */           
/*  882 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.COMPASS).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))).apply((LootFunction.Builder)SetDamageLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.15F, 0.8F))).weight(1))
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  887 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BUCKET).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 2.0F))).weight(1))
/*      */           
/*  889 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_AXE).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))).apply((LootFunction.Builder)SetDamageLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.15F, 0.8F))).weight(4))
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  895 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_PICKAXE).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))).apply((LootFunction.Builder)SetDamageLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.15F, 0.8F))).weight(4))
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  900 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BAMBOO_PLANKS).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(5.0F, 15.0F))).weight(10))
/*  901 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BAKED_POTATO).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(6.0F, 10.0F))).weight(10))));
/*      */ 
/*      */     
/*  904 */     lootTableBiConsumer.accept(LootTables.TRIAL_CHAMBERS_CORRIDOR_CHEST, 
/*      */         
/*  906 */         LootTable.builder()
/*  907 */         .pool(LootPool.builder()
/*      */           
/*  909 */           .rolls((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))
/*      */           
/*  911 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_AXE).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))).apply((LootFunction.Builder)SetDamageLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.4F, 0.9F))).apply((LootFunction.Builder)EnchantRandomlyLootFunction.builder(this.registries)).weight(1))
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  917 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.HONEYCOMB).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 8.0F))).weight(1))
/*      */           
/*  919 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.STONE_AXE).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))).apply((LootFunction.Builder)SetDamageLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.15F, 0.8F))).weight(2))
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  925 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.STONE_PICKAXE).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))).apply((LootFunction.Builder)SetDamageLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.15F, 0.8F))).weight(2))
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  930 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ENDER_PEARL).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 2.0F))).weight(2))
/*  931 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BAMBOO_HANGING_SIGN).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 4.0F))).weight(2))
/*  932 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BAMBOO_PLANKS).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(3.0F, 6.0F))).weight(2))
/*  933 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SCAFFOLDING).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 10.0F))).weight(2))
/*  934 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.TORCH).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(3.0F, 6.0F))).weight(2))
/*  935 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.TUFF).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(8.0F, 20.0F))).weight(3))));
/*      */ 
/*      */     
/*  938 */     lootTableBiConsumer.accept(LootTables.TRIAL_CHAMBERS_REWARD_RARE_CHEST, 
/*      */         
/*  940 */         LootTable.builder()
/*  941 */         .pool(LootPool.builder()
/*      */           
/*  943 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  944 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.EMERALD).weight(3).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 4.0F))))
/*  945 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SHIELD).weight(3).apply((LootFunction.Builder)SetDamageLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.5F, 1.0F))))
/*  946 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BOW).weight(3).apply((LootFunction.Builder)EnchantWithLevelsLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(5.0F, 15.0F))))
/*      */           
/*  948 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.CROSSBOW).weight(2).apply((LootFunction.Builder)EnchantWithLevelsLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(5.0F, 20.0F))))
/*      */ 
/*      */           
/*  951 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_AXE).weight(2).apply((LootFunction.Builder)EnchantWithLevelsLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 10.0F))))
/*      */ 
/*      */           
/*  954 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_CHESTPLATE).weight(2).apply((LootFunction.Builder)EnchantWithLevelsLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 10.0F))))
/*      */ 
/*      */ 
/*      */           
/*  958 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_CARROT).weight(2).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 2.0F))))
/*      */ 
/*      */ 
/*      */           
/*  962 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BOOK).weight(2).apply((LootFunction.Builder)(new EnchantRandomlyLootFunction.Builder())
/*      */ 
/*      */               
/*  965 */               .options((RegistryEntryList)RegistryEntryList.of(new RegistryEntry[] {
/*  966 */                     (RegistryEntry)impl.getOrThrow(Enchantments.SHARPNESS), (RegistryEntry)impl
/*  967 */                     .getOrThrow(Enchantments.BANE_OF_ARTHROPODS), (RegistryEntry)impl
/*  968 */                     .getOrThrow(Enchantments.EFFICIENCY), (RegistryEntry)impl
/*  969 */                     .getOrThrow(Enchantments.FORTUNE), (RegistryEntry)impl
/*  970 */                     .getOrThrow(Enchantments.SILK_TOUCH), (RegistryEntry)impl
/*  971 */                     .getOrThrow(Enchantments.FEATHER_FALLING)
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */                   
/*  979 */                   })))).with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BOOK).weight(2).apply((LootFunction.Builder)(new EnchantRandomlyLootFunction.Builder())
/*      */ 
/*      */               
/*  982 */               .options((RegistryEntryList)RegistryEntryList.of(new RegistryEntry[] {
/*  983 */                     (RegistryEntry)impl.getOrThrow(Enchantments.RIPTIDE), (RegistryEntry)impl
/*  984 */                     .getOrThrow(Enchantments.LOYALTY), (RegistryEntry)impl
/*  985 */                     .getOrThrow(Enchantments.CHANNELING), (RegistryEntry)impl
/*  986 */                     .getOrThrow(Enchantments.IMPALING), (RegistryEntry)impl
/*  987 */                     .getOrThrow(Enchantments.MENDING)
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */                   
/*  993 */                   })))).with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND_CHESTPLATE).weight(1).apply((LootFunction.Builder)EnchantWithLevelsLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(5.0F, 15.0F))))
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  998 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND_AXE).weight(1).apply((LootFunction.Builder)EnchantWithLevelsLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(5.0F, 15.0F))))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1004 */     lootTableBiConsumer.accept(LootTables.TRIAL_CHAMBERS_REWARD_COMMON_CHEST, 
/*      */         
/* 1006 */         LootTable.builder()
/* 1007 */         .pool(LootPool.builder()
/*      */           
/* 1009 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 1010 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ARROW).weight(4).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 8.0F))))
/*      */           
/* 1012 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.TIPPED_ARROW).weight(4).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 8.0F))).apply((LootFunction.Builder)SetPotionLootFunction.builder(Potions.POISON)))
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1017 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.EMERALD).weight(4).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 4.0F))))
/* 1018 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.WIND_CHARGE).weight(3).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/* 1019 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_INGOT).weight(3).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 4.0F))))
/* 1020 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.HONEY_BOTTLE).weight(3).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 2.0F))))
/*      */           
/* 1022 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.OMINOUS_BOTTLE).weight(2).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))).apply((LootFunction.Builder)SetOminousBottleAmplifierLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))))
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1027 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.WIND_CHARGE).weight(1).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(4.0F, 12.0F))))
/* 1028 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND).weight(1).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 2.0F))))));
/*      */ 
/*      */     
/* 1031 */     lootTableBiConsumer.accept(LootTables.TRIAL_CHAMBERS_REWARD_UNIQUE_CHEST, 
/*      */         
/* 1033 */         LootTable.builder()
/* 1034 */         .pool(LootPool.builder()
/*      */           
/* 1036 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 1037 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_APPLE).weight(4))
/* 1038 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BOLT_ARMOR_TRIM_SMITHING_TEMPLATE).weight(3))
/* 1039 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GUSTER_BANNER_PATTERN).weight(2))
/* 1040 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.MUSIC_DISC_PRECIPICE).weight(2))
/* 1041 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.TRIDENT).weight(1))));
/*      */ 
/*      */     
/* 1044 */     lootTableBiConsumer.accept(LootTables.TRIAL_CHAMBERS_REWARD_CHEST, 
/*      */         
/* 1046 */         LootTable.builder()
/* 1047 */         .pool(LootPool.builder()
/*      */           
/* 1049 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 1050 */           .with((LootPoolEntry.Builder)LootTableEntry.builder(LootTables.TRIAL_CHAMBERS_REWARD_RARE_CHEST).weight(8))
/* 1051 */           .with((LootPoolEntry.Builder)LootTableEntry.builder(LootTables.TRIAL_CHAMBERS_REWARD_COMMON_CHEST).weight(2)))
/*      */         
/* 1053 */         .pool(LootPool.builder().rolls((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F)).with((LootPoolEntry.Builder)LootTableEntry.builder(LootTables.TRIAL_CHAMBERS_REWARD_COMMON_CHEST)))
/* 1054 */         .pool(LootPool.builder()
/*      */           
/* 1056 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 1057 */           .conditionally(RandomChanceLootCondition.builder(0.25F))
/* 1058 */           .with((LootPoolEntry.Builder)LootTableEntry.builder(LootTables.TRIAL_CHAMBERS_REWARD_UNIQUE_CHEST))));
/*      */ 
/*      */     
/* 1061 */     lootTableBiConsumer.accept(LootTables.TRIAL_CHAMBERS_REWARD_OMINOUS_RARE_CHEST, 
/*      */         
/* 1063 */         LootTable.builder()
/* 1064 */         .pool(LootPool.builder()
/*      */           
/* 1066 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 1067 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.EMERALD_BLOCK).weight(5))
/* 1068 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_BLOCK).weight(4))
/*      */           
/* 1070 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.CROSSBOW).weight(4).apply((LootFunction.Builder)EnchantWithLevelsLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(5.0F, 20.0F))))
/*      */           
/* 1072 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_APPLE).weight(3))
/*      */           
/* 1074 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND_AXE).weight(3).apply((LootFunction.Builder)EnchantWithLevelsLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(10.0F, 20.0F))))
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1079 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND_CHESTPLATE).weight(3).apply((LootFunction.Builder)EnchantWithLevelsLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(10.0F, 20.0F))))
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1086 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BOOK).weight(2).apply((LootFunction.Builder)(new EnchantRandomlyLootFunction.Builder())
/*      */ 
/*      */               
/* 1089 */               .options((RegistryEntryList)RegistryEntryList.of(new RegistryEntry[] {
/* 1090 */                     (RegistryEntry)impl.getOrThrow(Enchantments.KNOCKBACK), (RegistryEntry)impl
/* 1091 */                     .getOrThrow(Enchantments.PUNCH), (RegistryEntry)impl
/* 1092 */                     .getOrThrow(Enchantments.SMITE), (RegistryEntry)impl
/* 1093 */                     .getOrThrow(Enchantments.LOOTING), (RegistryEntry)impl
/* 1094 */                     .getOrThrow(Enchantments.MULTISHOT)
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */                   
/* 1102 */                   })))).with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BOOK).weight(2).apply((LootFunction.Builder)(new EnchantRandomlyLootFunction.Builder())
/* 1103 */               .options((RegistryEntryList)RegistryEntryList.of(new RegistryEntry[] { (RegistryEntry)impl.getOrThrow(Enchantments.BREACH), (RegistryEntry)impl.getOrThrow(Enchantments.DENSITY)
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */                   
/* 1109 */                   })))).with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BOOK).weight(2).apply((LootFunction.Builder)(new SetEnchantmentsLootFunction.Builder()).enchantment((RegistryEntry)impl.getOrThrow(Enchantments.WIND_BURST), (LootNumberProvider)ConstantLootNumberProvider.create(1.0F))))
/*      */           
/* 1111 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND_BLOCK).weight(1))));
/*      */ 
/*      */     
/* 1114 */     lootTableBiConsumer.accept(LootTables.TRIAL_CHAMBERS_REWARD_OMINOUS_COMMON_CHEST, 
/*      */         
/* 1116 */         LootTable.builder()
/* 1117 */         .pool(LootPool.builder()
/*      */           
/* 1119 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 1120 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.EMERALD).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(4.0F, 10.0F))))
/* 1121 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.WIND_CHARGE).weight(4).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(8.0F, 12.0F))))
/*      */           
/* 1123 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.TIPPED_ARROW).weight(3).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(4.0F, 12.0F))).apply((LootFunction.Builder)SetPotionLootFunction.builder(Potions.STRONG_SLOWNESS)))
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1128 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND).weight(2).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 3.0F))))
/*      */           
/* 1130 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.OMINOUS_BOTTLE).weight(1).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))).apply((LootFunction.Builder)SetOminousBottleAmplifierLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 4.0F))))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1137 */     lootTableBiConsumer.accept(LootTables.TRIAL_CHAMBERS_REWARD_OMINOUS_UNIQUE_CHEST, 
/*      */         
/* 1139 */         LootTable.builder()
/* 1140 */         .pool(LootPool.builder()
/*      */           
/* 1142 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 1143 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ENCHANTED_GOLDEN_APPLE).weight(3))
/* 1144 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.FLOW_ARMOR_TRIM_SMITHING_TEMPLATE).weight(3))
/* 1145 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.FLOW_BANNER_PATTERN).weight(2))
/* 1146 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.MUSIC_DISC_CREATOR).weight(1))
/* 1147 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.HEAVY_CORE).weight(1))));
/*      */ 
/*      */     
/* 1150 */     lootTableBiConsumer.accept(LootTables.TRIAL_CHAMBERS_REWARD_OMINOUS_CHEST, 
/*      */         
/* 1152 */         LootTable.builder()
/* 1153 */         .pool(LootPool.builder()
/*      */           
/* 1155 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 1156 */           .with((LootPoolEntry.Builder)LootTableEntry.builder(LootTables.TRIAL_CHAMBERS_REWARD_OMINOUS_RARE_CHEST).weight(8))
/* 1157 */           .with((LootPoolEntry.Builder)LootTableEntry.builder(LootTables.TRIAL_CHAMBERS_REWARD_OMINOUS_COMMON_CHEST).weight(2)))
/*      */         
/* 1159 */         .pool(LootPool.builder()
/* 1160 */           .rolls((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F)).with((LootPoolEntry.Builder)LootTableEntry.builder(LootTables.TRIAL_CHAMBERS_REWARD_OMINOUS_COMMON_CHEST)))
/*      */         
/* 1162 */         .pool(LootPool.builder()
/*      */           
/* 1164 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 1165 */           .conditionally(RandomChanceLootCondition.builder(0.75F))
/* 1166 */           .with((LootPoolEntry.Builder)LootTableEntry.builder(LootTables.TRIAL_CHAMBERS_REWARD_OMINOUS_UNIQUE_CHEST))));
/*      */ 
/*      */     
/* 1169 */     acceptTrialSpawnerTables(lootTableBiConsumer);
/*      */   } public VanillaChestLootTableGenerator(RegistryWrapper.WrapperLookup wrapperLookup) {
/*      */     this.registries = wrapperLookup;
/*      */   } public void acceptTrialSpawnerTables(BiConsumer<RegistryKey<LootTable>, LootTable.Builder> lootTableBiConsumer) {
/* 1173 */     RegistryWrapper.Impl<Enchantment> impl = this.registries.getOrThrow(RegistryKeys.ENCHANTMENT);
/* 1174 */     lootTableBiConsumer.accept(LootTables.TRIAL_CHAMBER_KEY_SPAWNER, 
/*      */         
/* 1176 */         LootTable.builder().pool(LootPool.builder().rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F)).with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.TRIAL_KEY))));
/*      */     
/* 1178 */     lootTableBiConsumer.accept(LootTables.TRIAL_CHAMBER_CONSUMABLES_SPAWNER, 
/*      */         
/* 1180 */         LootTable.builder()
/* 1181 */         .pool(LootPool.builder()
/*      */           
/* 1183 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 1184 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.COOKED_CHICKEN).weight(3).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))))
/* 1185 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BREAD).weight(3).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/* 1186 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BAKED_POTATO).weight(2).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/*      */           
/* 1188 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.POTION).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))).apply((LootFunction.Builder)SetPotionLootFunction.builder(Potions.REGENERATION)))
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1193 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.POTION).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))).apply((LootFunction.Builder)SetPotionLootFunction.builder(Potions.SWIFTNESS)))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1199 */     lootTableBiConsumer.accept(LootTables.OMINOUS_TRIAL_CHAMBER_KEY_SPAWNER, 
/*      */         
/* 1201 */         LootTable.builder().pool(LootPool.builder().rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F)).with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.OMINOUS_TRIAL_KEY))));
/*      */     
/* 1203 */     lootTableBiConsumer.accept(LootTables.OMINOUS_TRIAL_CHAMBER_CONSUMABLES_SPAWNER, 
/*      */         
/* 1205 */         LootTable.builder()
/* 1206 */         .pool(LootPool.builder()
/*      */           
/* 1208 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 1209 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.COOKED_BEEF).weight(3).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 2.0F))))
/* 1210 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BAKED_POTATO).weight(3).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 4.0F))))
/* 1211 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_CARROT).weight(2).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 2.0F))))
/*      */           
/* 1213 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.POTION).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))).apply((LootFunction.Builder)SetPotionLootFunction.builder(Potions.REGENERATION)))
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1218 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.POTION).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))).apply((LootFunction.Builder)SetPotionLootFunction.builder(Potions.STRENGTH)))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1224 */     lootTableBiConsumer.accept(LootTables.TRIAL_CHAMBER_ITEMS_TO_DROP_WHEN_OMINOUS_SPAWNER, 
/*      */         
/* 1226 */         LootTable.builder()
/* 1227 */         .pool(LootPool.builder()
/*      */           
/* 1229 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/* 1231 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LINGERING_POTION).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))).apply((LootFunction.Builder)SetPotionLootFunction.builder(Potions.WIND_CHARGED)))
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1236 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LINGERING_POTION).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))).apply((LootFunction.Builder)SetPotionLootFunction.builder(Potions.OOZING)))
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1241 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LINGERING_POTION).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))).apply((LootFunction.Builder)SetPotionLootFunction.builder(Potions.WEAVING)))
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1246 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LINGERING_POTION).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))).apply((LootFunction.Builder)SetPotionLootFunction.builder(Potions.INFESTED)))
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1251 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LINGERING_POTION).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))).apply((LootFunction.Builder)SetPotionLootFunction.builder(Potions.STRENGTH)))
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1256 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LINGERING_POTION).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))).apply((LootFunction.Builder)SetPotionLootFunction.builder(Potions.SWIFTNESS)))
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1261 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LINGERING_POTION).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))).apply((LootFunction.Builder)SetPotionLootFunction.builder(Potions.SLOW_FALLING))))
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1266 */         .pool(LootPool.builder()
/*      */           
/* 1268 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 1269 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ARROW).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))))
/*      */           
/* 1271 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ARROW).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))).apply((LootFunction.Builder)SetPotionLootFunction.builder(Potions.POISON)))
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1276 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ARROW).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))).apply((LootFunction.Builder)SetPotionLootFunction.builder(Potions.STRONG_SLOWNESS)))
/*      */ 
/*      */ 
/*      */           
/* 1280 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.FIRE_CHARGE).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/* 1281 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.WIND_CHARGE).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public LootTable.Builder createShipwreckSupplyChestTableBuilder() {
/* 1287 */     return LootTable.builder()
/* 1288 */       .pool(LootPool.builder()
/*      */         
/* 1290 */         .rolls((LootNumberProvider)UniformLootNumberProvider.create(3.0F, 10.0F))
/* 1291 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.PAPER).weight(8).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 12.0F))))
/* 1292 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.POTATO).weight(7).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 6.0F))))
/* 1293 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.MOSS_BLOCK).weight(7).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 4.0F))))
/* 1294 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.POISONOUS_POTATO).weight(7).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 6.0F))))
/* 1295 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.CARROT).weight(7).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(4.0F, 8.0F))))
/* 1296 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.WHEAT).weight(7).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(8.0F, 21.0F))))
/*      */ 
/*      */ 
/*      */         
/* 1300 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SUSPICIOUS_STEW).weight(10).apply((LootFunction.Builder)SetStewEffectLootFunction.builder()
/*      */             
/* 1302 */             .withEffect(StatusEffects.NIGHT_VISION, (LootNumberProvider)UniformLootNumberProvider.create(7.0F, 10.0F))
/* 1303 */             .withEffect(StatusEffects.JUMP_BOOST, (LootNumberProvider)UniformLootNumberProvider.create(7.0F, 10.0F))
/* 1304 */             .withEffect(StatusEffects.WEAKNESS, (LootNumberProvider)UniformLootNumberProvider.create(6.0F, 8.0F))
/* 1305 */             .withEffect(StatusEffects.BLINDNESS, (LootNumberProvider)UniformLootNumberProvider.create(5.0F, 7.0F))
/* 1306 */             .withEffect(StatusEffects.POISON, (LootNumberProvider)UniformLootNumberProvider.create(10.0F, 20.0F))
/* 1307 */             .withEffect(StatusEffects.SATURATION, (LootNumberProvider)UniformLootNumberProvider.create(7.0F, 10.0F))))
/*      */ 
/*      */         
/* 1310 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.COAL).weight(6).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 8.0F))))
/* 1311 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ROTTEN_FLESH).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(5.0F, 24.0F))))
/* 1312 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.PUMPKIN).weight(2).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/* 1313 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.BAMBOO).weight(2).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/* 1314 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GUNPOWDER).weight(3).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 5.0F))))
/* 1315 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.TNT).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 2.0F))))
/* 1316 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LEATHER_HELMET).weight(3).apply((LootFunction.Builder)EnchantRandomlyLootFunction.builder(this.registries)))
/* 1317 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LEATHER_CHESTPLATE).weight(3).apply((LootFunction.Builder)EnchantRandomlyLootFunction.builder(this.registries)))
/* 1318 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LEATHER_LEGGINGS).weight(3).apply((LootFunction.Builder)EnchantRandomlyLootFunction.builder(this.registries)))
/* 1319 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LEATHER_BOOTS).weight(3).apply((LootFunction.Builder)EnchantRandomlyLootFunction.builder(this.registries))))
/*      */       
/* 1321 */       .pool(LootPool.builder()
/*      */         
/* 1323 */         .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 1324 */         .with((LootPoolEntry.Builder)EmptyEntry.builder().weight(5))
/* 1325 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.COAST_ARMOR_TRIM_SMITHING_TEMPLATE).weight(1).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(2.0F)))));
/*      */   }
/*      */ 
/*      */   
/*      */   public LootTable.Builder createShipwreckMapChestTableBuilder() {
/* 1330 */     return LootTable.builder()
/* 1331 */       .pool(LootPool.builder()
/*      */         
/* 1333 */         .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */         
/* 1335 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.MAP).apply((LootFunction.Builder)ExplorationMapLootFunction.builder().withDestination(StructureTags.ON_TREASURE_MAPS).withDecoration(MapDecorationTypes.RED_X).withZoom((byte)1).withSkipExistingChunks(false)).apply((LootFunction.Builder)SetNameLootFunction.builder((Text)Text.translatable("filled_map.buried_treasure"), SetNameLootFunction.Target.ITEM_NAME))))
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1346 */       .pool(LootPool.builder()
/*      */         
/* 1348 */         .rolls((LootNumberProvider)ConstantLootNumberProvider.create(3.0F))
/* 1349 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.COMPASS))
/* 1350 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.MAP))
/* 1351 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.CLOCK))
/* 1352 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.PAPER).weight(20).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 10.0F))))
/* 1353 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.FEATHER).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 5.0F))))
/* 1354 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BOOK).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 5.0F)))))
/*      */       
/* 1356 */       .pool(LootPool.builder()
/*      */         
/* 1358 */         .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 1359 */         .with((LootPoolEntry.Builder)EmptyEntry.builder().weight(5))
/* 1360 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.COAST_ARMOR_TRIM_SMITHING_TEMPLATE).weight(1).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(2.0F)))));
/*      */   }
/*      */ 
/*      */   
/*      */   public LootTable.Builder createBastionHoglinStableChestTableBuilder() {
/* 1365 */     return LootTable.builder()
/* 1366 */       .pool(LootPool.builder()
/*      */         
/* 1368 */         .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */         
/* 1370 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND_SHOVEL).weight(15).apply((LootFunction.Builder)SetDamageLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.15F, 0.8F))).apply((LootFunction.Builder)EnchantRandomlyLootFunction.builder(this.registries)))
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1376 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND_PICKAXE).weight(12).apply((LootFunction.Builder)SetDamageLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.15F, 0.95F))).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))).apply((LootFunction.Builder)EnchantRandomlyLootFunction.builder(this.registries)))
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1382 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.NETHERITE_SCRAP).weight(8).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))))
/* 1383 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ANCIENT_DEBRIS).weight(12).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))))
/* 1384 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ANCIENT_DEBRIS).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(2.0F))))
/* 1385 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SADDLE).weight(12).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))))
/* 1386 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.GOLD_BLOCK).weight(16).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 4.0F))))
/* 1387 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_CARROT).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(8.0F, 17.0F))))
/* 1388 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_APPLE).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F)))))
/*      */       
/* 1390 */       .pool(LootPool.builder()
/*      */         
/* 1392 */         .rolls((LootNumberProvider)UniformLootNumberProvider.create(3.0F, 4.0F))
/*      */         
/* 1394 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_AXE).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))).apply((LootFunction.Builder)EnchantRandomlyLootFunction.builder(this.registries)))
/*      */ 
/*      */ 
/*      */         
/* 1398 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.CRYING_OBSIDIAN).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 5.0F))))
/* 1399 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.GLOWSTONE).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(3.0F, 6.0F))))
/* 1400 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.GILDED_BLACKSTONE).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 5.0F))))
/* 1401 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.SOUL_SAND).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 7.0F))))
/* 1402 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.CRIMSON_NYLIUM).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 7.0F))))
/* 1403 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLD_NUGGET).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 8.0F))))
/* 1404 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LEATHER).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/* 1405 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ARROW).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(5.0F, 17.0F))))
/* 1406 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.STRING).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(3.0F, 8.0F))))
/* 1407 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.PORKCHOP).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 5.0F))))
/* 1408 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.COOKED_PORKCHOP).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 5.0F))))
/* 1409 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.CRIMSON_FUNGUS).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 7.0F))))
/* 1410 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.CRIMSON_ROOTS).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 7.0F)))))
/*      */       
/* 1412 */       .pool(LootPool.builder()
/*      */         
/* 1414 */         .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 1415 */         .with((LootPoolEntry.Builder)EmptyEntry.builder().weight(11))
/* 1416 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SNOUT_ARMOR_TRIM_SMITHING_TEMPLATE).weight(1)))
/*      */       
/* 1418 */       .pool(LootPool.builder()
/*      */         
/* 1420 */         .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 1421 */         .with((LootPoolEntry.Builder)EmptyEntry.builder().weight(9))
/* 1422 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE).weight(1)));
/*      */   }
/*      */ 
/*      */   
/*      */   public LootTable.Builder createBastionBridgeChestTableBuilder() {
/* 1427 */     return LootTable.builder()
/* 1428 */       .pool(LootPool.builder()
/*      */         
/* 1430 */         .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 1431 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.LODESTONE).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F)))))
/*      */       
/* 1433 */       .pool(LootPool.builder()
/*      */         
/* 1435 */         .rolls((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 2.0F))
/*      */         
/* 1437 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.CROSSBOW).apply((LootFunction.Builder)SetDamageLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.1F, 0.5F))).apply((LootFunction.Builder)EnchantRandomlyLootFunction.builder(this.registries)))
/*      */ 
/*      */ 
/*      */         
/* 1441 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SPECTRAL_ARROW).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(10.0F, 28.0F))))
/* 1442 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.GILDED_BLACKSTONE).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(8.0F, 12.0F))))
/* 1443 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.CRYING_OBSIDIAN).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(3.0F, 8.0F))))
/* 1444 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.GOLD_BLOCK).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))))
/* 1445 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLD_INGOT).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(4.0F, 9.0F))))
/* 1446 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_INGOT).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(4.0F, 9.0F))))
/* 1447 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_SWORD).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))))
/*      */         
/* 1449 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_CHESTPLATE).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))).apply((LootFunction.Builder)EnchantRandomlyLootFunction.builder(this.registries)))
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1454 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_HELMET).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))).apply((LootFunction.Builder)EnchantRandomlyLootFunction.builder(this.registries)))
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1459 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_LEGGINGS).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))).apply((LootFunction.Builder)EnchantRandomlyLootFunction.builder(this.registries)))
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1464 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_BOOTS).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))).apply((LootFunction.Builder)EnchantRandomlyLootFunction.builder(this.registries)))
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1469 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_AXE).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))).apply((LootFunction.Builder)EnchantRandomlyLootFunction.builder(this.registries))))
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1474 */       .pool(LootPool.builder()
/*      */         
/* 1476 */         .rolls((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 4.0F))
/* 1477 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.STRING).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 6.0F))))
/* 1478 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LEATHER).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/* 1479 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ARROW).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(5.0F, 17.0F))))
/* 1480 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_NUGGET).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 6.0F))))
/* 1481 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLD_NUGGET).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 6.0F)))))
/*      */       
/* 1483 */       .pool(LootPool.builder()
/*      */         
/* 1485 */         .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 1486 */         .with((LootPoolEntry.Builder)EmptyEntry.builder().weight(11))
/* 1487 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SNOUT_ARMOR_TRIM_SMITHING_TEMPLATE).weight(1)))
/*      */       
/* 1489 */       .pool(LootPool.builder()
/*      */         
/* 1491 */         .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 1492 */         .with((LootPoolEntry.Builder)EmptyEntry.builder().weight(9))
/* 1493 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE).weight(1)));
/*      */   }
/*      */ 
/*      */   
/*      */   public LootTable.Builder createEndCityTreasureChestTableBuilder() {
/* 1498 */     return LootTable.builder()
/* 1499 */       .pool(LootPool.builder()
/*      */         
/* 1501 */         .rolls((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 6.0F))
/* 1502 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 7.0F))))
/* 1503 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_INGOT).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(4.0F, 8.0F))))
/* 1504 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLD_INGOT).weight(15).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 7.0F))))
/* 1505 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.EMERALD).weight(2).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 6.0F))))
/* 1506 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BEETROOT_SEEDS).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 10.0F))))
/* 1507 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SADDLE).weight(3))
/* 1508 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_HORSE_ARMOR))
/* 1509 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_HORSE_ARMOR))
/* 1510 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND_HORSE_ARMOR))
/*      */         
/* 1512 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND_SWORD).weight(3).apply((LootFunction.Builder)EnchantWithLevelsLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(20.0F, 39.0F))))
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1517 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND_BOOTS).weight(3).apply((LootFunction.Builder)EnchantWithLevelsLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(20.0F, 39.0F))))
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1522 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND_CHESTPLATE).weight(3).apply((LootFunction.Builder)EnchantWithLevelsLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(20.0F, 39.0F))))
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1527 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND_LEGGINGS).weight(3).apply((LootFunction.Builder)EnchantWithLevelsLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(20.0F, 39.0F))))
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1532 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND_HELMET).weight(3).apply((LootFunction.Builder)EnchantWithLevelsLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(20.0F, 39.0F))))
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1537 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND_PICKAXE).weight(3).apply((LootFunction.Builder)EnchantWithLevelsLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(20.0F, 39.0F))))
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1542 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND_SHOVEL).weight(3).apply((LootFunction.Builder)EnchantWithLevelsLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(20.0F, 39.0F))))
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1547 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_SWORD).weight(3).apply((LootFunction.Builder)EnchantWithLevelsLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(20.0F, 39.0F))))
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1552 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_BOOTS).weight(3).apply((LootFunction.Builder)EnchantWithLevelsLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(20.0F, 39.0F))))
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1557 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_CHESTPLATE).weight(3).apply((LootFunction.Builder)EnchantWithLevelsLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(20.0F, 39.0F))))
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1562 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_LEGGINGS).weight(3).apply((LootFunction.Builder)EnchantWithLevelsLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(20.0F, 39.0F))))
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1567 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_HELMET).weight(3).apply((LootFunction.Builder)EnchantWithLevelsLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(20.0F, 39.0F))))
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1572 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_PICKAXE).weight(3).apply((LootFunction.Builder)EnchantWithLevelsLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(20.0F, 39.0F))))
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1577 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_SHOVEL).weight(3).apply((LootFunction.Builder)EnchantWithLevelsLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(20.0F, 39.0F)))))
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1582 */       .pool(LootPool.builder()
/*      */         
/* 1584 */         .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 1585 */         .with((LootPoolEntry.Builder)EmptyEntry.builder().weight(14))
/* 1586 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SPIRE_ARMOR_TRIM_SMITHING_TEMPLATE).weight(1)));
/*      */   }
/*      */ 
/*      */   
/*      */   public LootTable.Builder createNetherBridgeChestTableBuilder() {
/* 1591 */     return LootTable.builder()
/* 1592 */       .pool(LootPool.builder()
/*      */         
/* 1594 */         .rolls((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 4.0F))
/* 1595 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/* 1596 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_INGOT).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 5.0F))))
/* 1597 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLD_INGOT).weight(15).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/* 1598 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_SWORD).weight(5))
/* 1599 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_CHESTPLATE).weight(5))
/* 1600 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.FLINT_AND_STEEL).weight(5))
/* 1601 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.NETHER_WART).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(3.0F, 7.0F))))
/* 1602 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SADDLE).weight(10))
/* 1603 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_HORSE_ARMOR).weight(8))
/* 1604 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_HORSE_ARMOR).weight(5))
/* 1605 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND_HORSE_ARMOR).weight(3))
/* 1606 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.OBSIDIAN).weight(2).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 4.0F)))))
/*      */       
/* 1608 */       .pool(LootPool.builder()
/*      */         
/* 1610 */         .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 1611 */         .with((LootPoolEntry.Builder)EmptyEntry.builder().weight(14))
/* 1612 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.RIB_ARMOR_TRIM_SMITHING_TEMPLATE).weight(1)));
/*      */   }
/*      */ 
/*      */   
/*      */   public LootTable.Builder createBastionTreasureChestTableBuilder() {
/* 1617 */     return LootTable.builder()
/* 1618 */       .pool(LootPool.builder()
/*      */         
/* 1620 */         .rolls((LootNumberProvider)ConstantLootNumberProvider.create(3.0F))
/* 1621 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.NETHERITE_INGOT).weight(15).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))))
/* 1622 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.ANCIENT_DEBRIS).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))))
/* 1623 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.NETHERITE_SCRAP).weight(8).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))))
/* 1624 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.ANCIENT_DEBRIS).weight(4).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(2.0F))))
/*      */         
/* 1626 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND_SWORD).weight(6).apply((LootFunction.Builder)SetDamageLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.8F, 1.0F))).apply((LootFunction.Builder)EnchantRandomlyLootFunction.builder(this.registries)))
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1632 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND_CHESTPLATE).weight(6).apply((LootFunction.Builder)SetDamageLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.8F, 1.0F))).apply((LootFunction.Builder)EnchantRandomlyLootFunction.builder(this.registries)))
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1638 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND_HELMET).weight(6).apply((LootFunction.Builder)SetDamageLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.8F, 1.0F))).apply((LootFunction.Builder)EnchantRandomlyLootFunction.builder(this.registries)))
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1644 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND_LEGGINGS).weight(6).apply((LootFunction.Builder)SetDamageLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.8F, 1.0F))).apply((LootFunction.Builder)EnchantRandomlyLootFunction.builder(this.registries)))
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1650 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND_BOOTS).weight(6).apply((LootFunction.Builder)SetDamageLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.8F, 1.0F))).apply((LootFunction.Builder)EnchantRandomlyLootFunction.builder(this.registries)))
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1655 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND_SWORD).weight(6))
/* 1656 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND_CHESTPLATE).weight(5))
/* 1657 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND_HELMET).weight(5))
/* 1658 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND_BOOTS).weight(5))
/* 1659 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND_LEGGINGS).weight(5))
/* 1660 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 6.0F))))
/* 1661 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ENCHANTED_GOLDEN_APPLE).weight(2).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F)))))
/*      */       
/* 1663 */       .pool(LootPool.builder()
/*      */         
/* 1665 */         .rolls((LootNumberProvider)UniformLootNumberProvider.create(3.0F, 4.0F))
/* 1666 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SPECTRAL_ARROW).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(12.0F, 25.0F))))
/* 1667 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.GOLD_BLOCK).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 5.0F))))
/* 1668 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.IRON_BLOCK).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 5.0F))))
/* 1669 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLD_INGOT).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(3.0F, 9.0F))))
/* 1670 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_INGOT).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(3.0F, 9.0F))))
/* 1671 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.CRYING_OBSIDIAN).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(3.0F, 5.0F))))
/* 1672 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.QUARTZ).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(8.0F, 23.0F))))
/* 1673 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.GILDED_BLACKSTONE).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(5.0F, 15.0F))))
/* 1674 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.MAGMA_CREAM).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(3.0F, 8.0F)))))
/*      */       
/* 1676 */       .pool(LootPool.builder()
/*      */         
/* 1678 */         .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 1679 */         .with((LootPoolEntry.Builder)EmptyEntry.builder().weight(11))
/* 1680 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SNOUT_ARMOR_TRIM_SMITHING_TEMPLATE).weight(1)))
/*      */       
/* 1682 */       .pool(LootPool.builder().rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F)).with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE).weight(1)));
/*      */   }
/*      */   
/*      */   public LootTable.Builder createBastionOtherChestTableBuilder() {
/* 1686 */     RegistryWrapper.Impl<Enchantment> impl = this.registries.getOrThrow(RegistryKeys.ENCHANTMENT);
/* 1687 */     return LootTable.builder()
/* 1688 */       .pool(LootPool.builder()
/*      */         
/* 1690 */         .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */         
/* 1692 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND_PICKAXE).weight(6).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))).apply((LootFunction.Builder)EnchantRandomlyLootFunction.builder(this.registries)))
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1697 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND_SHOVEL).weight(6).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))))
/*      */         
/* 1699 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.CROSSBOW).weight(6).apply((LootFunction.Builder)SetDamageLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.1F, 0.9F))).apply((LootFunction.Builder)EnchantRandomlyLootFunction.builder(this.registries)))
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1704 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ANCIENT_DEBRIS).weight(12).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))))
/* 1705 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.NETHERITE_SCRAP).weight(4).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))))
/* 1706 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SPECTRAL_ARROW).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(10.0F, 22.0F))))
/* 1707 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.PIGLIN_BANNER_PATTERN).weight(9).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))))
/* 1708 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.MUSIC_DISC_PIGSTEP).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))))
/* 1709 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_CARROT).weight(12).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(6.0F, 17.0F))))
/* 1710 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_APPLE).weight(9).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))))
/* 1711 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BOOK).weight(10).apply((LootFunction.Builder)(new EnchantRandomlyLootFunction.Builder()).option((RegistryEntry)impl.getOrThrow(Enchantments.SOUL_SPEED)))))
/*      */       
/* 1713 */       .pool(LootPool.builder()
/*      */         
/* 1715 */         .rolls((LootNumberProvider)ConstantLootNumberProvider.create(2.0F))
/*      */         
/* 1717 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_SWORD).weight(2).apply((LootFunction.Builder)SetDamageLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.1F, 0.9F))).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))).apply((LootFunction.Builder)EnchantRandomlyLootFunction.builder(this.registries)))
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1723 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.IRON_BLOCK).weight(2).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))))
/*      */         
/* 1725 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_BOOTS).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))).apply((LootFunction.Builder)(new EnchantRandomlyLootFunction.Builder()).option((RegistryEntry)impl.getOrThrow(Enchantments.SOUL_SPEED))))
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1730 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_AXE).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))).apply((LootFunction.Builder)EnchantRandomlyLootFunction.builder(this.registries)))
/*      */ 
/*      */ 
/*      */         
/* 1734 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.GOLD_BLOCK).weight(2).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))))
/* 1735 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.CROSSBOW).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))))
/* 1736 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLD_INGOT).weight(2).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 6.0F))))
/* 1737 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_INGOT).weight(2).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 6.0F))))
/* 1738 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_SWORD).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))))
/* 1739 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_CHESTPLATE).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))))
/* 1740 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_HELMET).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))))
/* 1741 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_LEGGINGS).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))))
/* 1742 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_BOOTS).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))))
/* 1743 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.CRYING_OBSIDIAN).weight(2).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 5.0F)))))
/*      */       
/* 1745 */       .pool(LootPool.builder()
/*      */         
/* 1747 */         .rolls((LootNumberProvider)UniformLootNumberProvider.create(3.0F, 4.0F))
/* 1748 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.GILDED_BLACKSTONE).weight(2).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 5.0F))))
/* 1749 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.CHAIN).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 10.0F))))
/* 1750 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.MAGMA_CREAM).weight(2).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 6.0F))))
/* 1751 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.BONE_BLOCK).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(3.0F, 6.0F))))
/* 1752 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_NUGGET).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 8.0F))))
/* 1753 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.OBSIDIAN).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(4.0F, 6.0F))))
/* 1754 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLD_NUGGET).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 8.0F))))
/* 1755 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.STRING).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(4.0F, 6.0F))))
/* 1756 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ARROW).weight(2).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(5.0F, 17.0F))))
/* 1757 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.COOKED_PORKCHOP).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F)))))
/*      */       
/* 1759 */       .pool(LootPool.builder()
/*      */         
/* 1761 */         .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 1762 */         .with((LootPoolEntry.Builder)EmptyEntry.builder().weight(11))
/* 1763 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SNOUT_ARMOR_TRIM_SMITHING_TEMPLATE).weight(1)))
/*      */       
/* 1765 */       .pool(LootPool.builder()
/*      */         
/* 1767 */         .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 1768 */         .with((LootPoolEntry.Builder)EmptyEntry.builder().weight(9))
/* 1769 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE).weight(1)));
/*      */   }
/*      */ 
/*      */   
/*      */   public LootTable.Builder createWoodlandMansionChestTableBuilder() {
/* 1774 */     return LootTable.builder()
/* 1775 */       .pool(LootPool.builder()
/*      */         
/* 1777 */         .rolls((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))
/* 1778 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LEAD).weight(20))
/* 1779 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_APPLE).weight(15))
/* 1780 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ENCHANTED_GOLDEN_APPLE).weight(2))
/* 1781 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.MUSIC_DISC_13).weight(15))
/* 1782 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.MUSIC_DISC_CAT).weight(15))
/* 1783 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.NAME_TAG).weight(20))
/* 1784 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.CHAINMAIL_CHESTPLATE).weight(10))
/* 1785 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND_HOE).weight(15))
/* 1786 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND_CHESTPLATE).weight(5))
/* 1787 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BOOK).weight(10).apply((LootFunction.Builder)EnchantRandomlyLootFunction.builder(this.registries))))
/*      */       
/* 1789 */       .pool(LootPool.builder()
/*      */         
/* 1791 */         .rolls((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 4.0F))
/* 1792 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_INGOT).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 4.0F))))
/* 1793 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLD_INGOT).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 4.0F))))
/* 1794 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BREAD).weight(20))
/* 1795 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.WHEAT).weight(20).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 4.0F))))
/* 1796 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BUCKET).weight(10))
/* 1797 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.REDSTONE).weight(15).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 4.0F))))
/* 1798 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.COAL).weight(15).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 4.0F))))
/* 1799 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.MELON_SEEDS).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 4.0F))))
/* 1800 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.PUMPKIN_SEEDS).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 4.0F))))
/* 1801 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BEETROOT_SEEDS).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 4.0F))))
/* 1802 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.RESIN_CLUMP).weight(50).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 4.0F)))))
/*      */       
/* 1804 */       .pool(LootPool.builder()
/*      */         
/* 1806 */         .rolls((LootNumberProvider)ConstantLootNumberProvider.create(3.0F))
/* 1807 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BONE).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 8.0F))))
/* 1808 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GUNPOWDER).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 8.0F))))
/* 1809 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ROTTEN_FLESH).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 8.0F))))
/* 1810 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.STRING).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 8.0F)))))
/*      */       
/* 1812 */       .pool(LootPool.builder()
/*      */         
/* 1814 */         .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 1815 */         .with((LootPoolEntry.Builder)EmptyEntry.builder().weight(1))
/* 1816 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.VEX_ARMOR_TRIM_SMITHING_TEMPLATE).weight(1)));
/*      */   }
/*      */ 
/*      */   
/*      */   public LootTable.Builder createStrongholdLibraryChestTableBuilder() {
/* 1821 */     return LootTable.builder()
/* 1822 */       .pool(LootPool.builder()
/*      */         
/* 1824 */         .rolls((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 10.0F))
/* 1825 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BOOK).weight(20).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/* 1826 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.PAPER).weight(20).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 7.0F))))
/* 1827 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.MAP))
/* 1828 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.COMPASS))
/* 1829 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BOOK).weight(10).apply((LootFunction.Builder)EnchantWithLevelsLootFunction.builder(this.registries, (LootNumberProvider)ConstantLootNumberProvider.create(30.0F)))))
/*      */       
/* 1831 */       .pool(LootPool.builder().rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F)).with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.EYE_ARMOR_TRIM_SMITHING_TEMPLATE).weight(1)));
/*      */   }
/*      */   
/*      */   public LootTable.Builder createStrongholdCorridorChestTableBuilder() {
/* 1835 */     return LootTable.builder()
/* 1836 */       .pool(LootPool.builder()
/*      */         
/* 1838 */         .rolls((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 3.0F))
/* 1839 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ENDER_PEARL).weight(10))
/* 1840 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND).weight(3).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/* 1841 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_INGOT).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 5.0F))))
/* 1842 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLD_INGOT).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/* 1843 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.REDSTONE).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(4.0F, 9.0F))))
/* 1844 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BREAD).weight(15).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/* 1845 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.APPLE).weight(15).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/* 1846 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_PICKAXE).weight(5))
/* 1847 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_SWORD).weight(5))
/* 1848 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_CHESTPLATE).weight(5))
/* 1849 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_HELMET).weight(5))
/* 1850 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_LEGGINGS).weight(5))
/* 1851 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_BOOTS).weight(5))
/* 1852 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_APPLE))
/* 1853 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LEATHER).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 5.0F))))
/* 1854 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_HORSE_ARMOR))
/* 1855 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_HORSE_ARMOR))
/* 1856 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND_HORSE_ARMOR))
/* 1857 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.MUSIC_DISC_OTHERSIDE))
/* 1858 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BOOK).apply((LootFunction.Builder)EnchantWithLevelsLootFunction.builder(this.registries, (LootNumberProvider)ConstantLootNumberProvider.create(30.0F)))))
/*      */       
/* 1860 */       .pool(LootPool.builder()
/*      */         
/* 1862 */         .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 1863 */         .with((LootPoolEntry.Builder)EmptyEntry.builder().weight(9))
/* 1864 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.EYE_ARMOR_TRIM_SMITHING_TEMPLATE).weight(1)));
/*      */   }
/*      */ 
/*      */   
/*      */   public LootTable.Builder createAncientCityChestTableBuilder() {
/* 1869 */     RegistryWrapper.Impl<Enchantment> impl = this.registries.getOrThrow(RegistryKeys.ENCHANTMENT);
/* 1870 */     return LootTable.builder()
/* 1871 */       .pool(LootPool.builder()
/*      */         
/* 1873 */         .rolls((LootNumberProvider)UniformLootNumberProvider.create(5.0F, 10.0F))
/* 1874 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ENCHANTED_GOLDEN_APPLE).weight(1).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 2.0F))))
/* 1875 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.MUSIC_DISC_OTHERSIDE).weight(1))
/* 1876 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.COMPASS).weight(2).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))))
/* 1877 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SCULK_CATALYST).weight(2).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 2.0F))))
/* 1878 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.NAME_TAG).weight(2))
/*      */         
/* 1880 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND_HOE).weight(2).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))).apply((LootFunction.Builder)SetDamageLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.8F, 1.0F))).apply((LootFunction.Builder)EnchantWithLevelsLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(30.0F, 50.0F))))
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1886 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LEAD).weight(2).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))))
/* 1887 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND_HORSE_ARMOR).weight(2).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))))
/* 1888 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LEATHER).weight(2).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 5.0F))))
/* 1889 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.MUSIC_DISC_13).weight(2))
/* 1890 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.MUSIC_DISC_CAT).weight(2))
/*      */         
/* 1892 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND_LEGGINGS).weight(2).apply((LootFunction.Builder)EnchantWithLevelsLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(30.0F, 50.0F))))
/*      */ 
/*      */ 
/*      */         
/* 1896 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BOOK).weight(3).apply((LootFunction.Builder)(new EnchantRandomlyLootFunction.Builder()).option((RegistryEntry)impl.getOrThrow(Enchantments.SWIFT_SNEAK))))
/* 1897 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SCULK).weight(3).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(4.0F, 10.0F))))
/* 1898 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SCULK_SENSOR).weight(3).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/* 1899 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.CANDLE).weight(3).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 4.0F))))
/* 1900 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.AMETHYST_SHARD).weight(3).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 15.0F))))
/* 1901 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.EXPERIENCE_BOTTLE).weight(3).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/* 1902 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GLOW_BERRIES).weight(3).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 15.0F))))
/*      */         
/* 1904 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_LEGGINGS).weight(3).apply((LootFunction.Builder)EnchantWithLevelsLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(20.0F, 39.0F))))
/*      */ 
/*      */ 
/*      */         
/* 1908 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ECHO_SHARD).weight(4).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/* 1909 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DISC_FRAGMENT_5).weight(4).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/*      */         
/* 1911 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.POTION).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))).apply((LootFunction.Builder)SetPotionLootFunction.builder(Potions.STRONG_REGENERATION)))
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1916 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BOOK).weight(5).apply((LootFunction.Builder)EnchantRandomlyLootFunction.builder(this.registries)))
/* 1917 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BOOK).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(3.0F, 10.0F))))
/* 1918 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BONE).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 15.0F))))
/* 1919 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SOUL_TORCH).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 15.0F))))
/* 1920 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.COAL).weight(7).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(6.0F, 15.0F)))))
/*      */       
/* 1922 */       .pool(LootPool.builder()
/*      */         
/* 1924 */         .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 1925 */         .with((LootPoolEntry.Builder)EmptyEntry.builder().weight(75))
/* 1926 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.WARD_ARMOR_TRIM_SMITHING_TEMPLATE).weight(4))
/* 1927 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SILENCE_ARMOR_TRIM_SMITHING_TEMPLATE).weight(1)));
/*      */   }
/*      */ 
/*      */   
/*      */   public LootTable.Builder createJungleTempleChestTableBuilder() {
/* 1932 */     return LootTable.builder()
/* 1933 */       .pool(LootPool.builder()
/*      */         
/* 1935 */         .rolls((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 6.0F))
/* 1936 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND).weight(3).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/* 1937 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_INGOT).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 5.0F))))
/* 1938 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLD_INGOT).weight(15).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 7.0F))))
/* 1939 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.BAMBOO).weight(15).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/* 1940 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.EMERALD).weight(2).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/* 1941 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BONE).weight(20).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(4.0F, 6.0F))))
/* 1942 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ROTTEN_FLESH).weight(16).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(3.0F, 7.0F))))
/* 1943 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LEATHER).weight(3).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 5.0F))))
/* 1944 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_HORSE_ARMOR))
/* 1945 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_HORSE_ARMOR))
/* 1946 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND_HORSE_ARMOR))
/* 1947 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BOOK).apply((LootFunction.Builder)EnchantWithLevelsLootFunction.builder(this.registries, (LootNumberProvider)ConstantLootNumberProvider.create(30.0F)))))
/*      */       
/* 1949 */       .pool(LootPool.builder()
/*      */         
/* 1951 */         .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 1952 */         .with((LootPoolEntry.Builder)EmptyEntry.builder().weight(2))
/* 1953 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.WILD_ARMOR_TRIM_SMITHING_TEMPLATE).weight(1).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(2.0F)))));
/*      */   }
/*      */ 
/*      */   
/*      */   public LootTable.Builder createShipwreckTreasureChestTableBuilder() {
/* 1958 */     return LootTable.builder()
/* 1959 */       .pool(LootPool.builder()
/*      */         
/* 1961 */         .rolls((LootNumberProvider)UniformLootNumberProvider.create(3.0F, 6.0F))
/* 1962 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_INGOT).weight(90).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 5.0F))))
/* 1963 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLD_INGOT).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 5.0F))))
/* 1964 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.EMERALD).weight(40).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 5.0F))))
/* 1965 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND).weight(5))
/* 1966 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.EXPERIENCE_BOTTLE).weight(5)))
/*      */       
/* 1968 */       .pool(LootPool.builder()
/*      */         
/* 1970 */         .rolls((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 5.0F))
/* 1971 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_NUGGET).weight(50).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 10.0F))))
/* 1972 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLD_NUGGET).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 10.0F))))
/* 1973 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LAPIS_LAZULI).weight(20).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 10.0F)))))
/*      */       
/* 1975 */       .pool(LootPool.builder()
/*      */         
/* 1977 */         .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 1978 */         .with((LootPoolEntry.Builder)EmptyEntry.builder().weight(5))
/* 1979 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.COAST_ARMOR_TRIM_SMITHING_TEMPLATE).weight(1).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(2.0F)))));
/*      */   }
/*      */ 
/*      */   
/*      */   public LootTable.Builder createPillagerOutpostChestTableBuilder() {
/* 1984 */     return LootTable.builder()
/* 1985 */       .pool(LootPool.builder().rolls((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F)).with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.CROSSBOW)))
/* 1986 */       .pool(LootPool.builder()
/*      */         
/* 1988 */         .rolls((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 3.0F))
/* 1989 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.WHEAT).weight(7).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(3.0F, 5.0F))))
/* 1990 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.POTATO).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 5.0F))))
/* 1991 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.CARROT).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(3.0F, 5.0F)))))
/*      */       
/* 1993 */       .pool(LootPool.builder()
/*      */         
/* 1995 */         .rolls((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))
/* 1996 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.DARK_OAK_LOG).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 3.0F)))))
/*      */       
/* 1998 */       .pool(LootPool.builder()
/*      */         
/* 2000 */         .rolls((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 3.0F))
/* 2001 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.EXPERIENCE_BOTTLE).weight(7))
/* 2002 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.STRING).weight(4).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 6.0F))))
/* 2003 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ARROW).weight(4).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 7.0F))))
/* 2004 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.TRIPWIRE_HOOK).weight(3).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/* 2005 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_INGOT).weight(3).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/* 2006 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BOOK).weight(1).apply((LootFunction.Builder)EnchantRandomlyLootFunction.builder(this.registries))))
/*      */       
/* 2008 */       .pool(LootPool.builder()
/*      */         
/* 2010 */         .rolls((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))
/* 2011 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOAT_HORN)).apply((LootFunction.Builder)SetInstrumentLootFunction.builder(InstrumentTags.REGULAR_GOAT_HORNS)))
/*      */ 
/*      */       
/* 2014 */       .pool(LootPool.builder()
/*      */         
/* 2016 */         .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 2017 */         .with((LootPoolEntry.Builder)EmptyEntry.builder().weight(3))
/* 2018 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SENTRY_ARMOR_TRIM_SMITHING_TEMPLATE).weight(1).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(2.0F)))));
/*      */   }
/*      */ 
/*      */   
/*      */   public LootTable.Builder createDesertPyramidChestTableBuilder() {
/* 2023 */     return LootTable.builder()
/* 2024 */       .pool(LootPool.builder()
/*      */         
/* 2026 */         .rolls((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 4.0F))
/* 2027 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND).weight(5).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/* 2028 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_INGOT).weight(15).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 5.0F))))
/* 2029 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLD_INGOT).weight(15).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 7.0F))))
/* 2030 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.EMERALD).weight(15).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/* 2031 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BONE).weight(25).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(4.0F, 6.0F))))
/* 2032 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SPIDER_EYE).weight(25).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))))
/* 2033 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ROTTEN_FLESH).weight(25).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(3.0F, 7.0F))))
/* 2034 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LEATHER).weight(20).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 5.0F))))
/* 2035 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_HORSE_ARMOR).weight(15))
/* 2036 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_HORSE_ARMOR).weight(10))
/* 2037 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND_HORSE_ARMOR).weight(5))
/* 2038 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BOOK).weight(20).apply((LootFunction.Builder)EnchantRandomlyLootFunction.builder(this.registries)))
/* 2039 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_APPLE).weight(20))
/* 2040 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ENCHANTED_GOLDEN_APPLE).weight(2))
/* 2041 */         .with((LootPoolEntry.Builder)EmptyEntry.builder().weight(15)))
/*      */       
/* 2043 */       .pool(LootPool.builder()
/*      */         
/* 2045 */         .rolls((LootNumberProvider)ConstantLootNumberProvider.create(4.0F))
/* 2046 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BONE).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 8.0F))))
/* 2047 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GUNPOWDER).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 8.0F))))
/* 2048 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ROTTEN_FLESH).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 8.0F))))
/* 2049 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.STRING).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 8.0F))))
/* 2050 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.SAND).weight(10).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 8.0F)))))
/*      */       
/* 2052 */       .pool(LootPool.builder()
/*      */         
/* 2054 */         .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 2055 */         .with((LootPoolEntry.Builder)EmptyEntry.builder().weight(6))
/* 2056 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DUNE_ARMOR_TRIM_SMITHING_TEMPLATE).weight(1).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(2.0F)))));
/*      */   }
/*      */   
/*      */   public final String toString() {
/*      */     // Byte code:
/*      */     //   0: aload_0
/*      */     //   1: <illegal opcode> toString : (Lnet/minecraft/data/loottable/vanilla/VanillaChestLootTableGenerator;)Ljava/lang/String;
/*      */     //   6: areturn
/*      */     // Local variable table:
/*      */     //   start	length	slot	name	descriptor
/*      */     //   0	7	0	this	Lnet/minecraft/data/loottable/vanilla/VanillaChestLootTableGenerator;
/*      */   }
/*      */   
/*      */   public final int hashCode() {
/*      */     // Byte code:
/*      */     //   0: aload_0
/*      */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/data/loottable/vanilla/VanillaChestLootTableGenerator;)I
/*      */     //   6: ireturn
/*      */     // Local variable table:
/*      */     //   start	length	slot	name	descriptor
/*      */     //   0	7	0	this	Lnet/minecraft/data/loottable/vanilla/VanillaChestLootTableGenerator;
/*      */   }
/*      */   
/*      */   public final boolean equals(Object object) {
/*      */     // Byte code:
/*      */     //   0: aload_0
/*      */     //   1: aload_1
/*      */     //   2: <illegal opcode> equals : (Lnet/minecraft/data/loottable/vanilla/VanillaChestLootTableGenerator;Ljava/lang/Object;)Z
/*      */     //   7: ireturn
/*      */     // Local variable table:
/*      */     //   start	length	slot	name	descriptor
/*      */     //   0	8	0	this	Lnet/minecraft/data/loottable/vanilla/VanillaChestLootTableGenerator;
/*      */     //   0	8	1	object	Ljava/lang/Object;
/*      */   }
/*      */   
/*      */   public RegistryWrapper.WrapperLookup registries() {
/*      */     return this.registries;
/*      */   }
/*      */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\loottable\vanilla\VanillaChestLootTableGenerator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
/*     */ package net.minecraft.data.loottable.vanilla;
/*     */ import java.util.function.BiConsumer;
/*     */ import net.minecraft.entity.effect.StatusEffects;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.loot.LootPool;
/*     */ import net.minecraft.loot.LootTable;
/*     */ import net.minecraft.loot.LootTables;
/*     */ import net.minecraft.loot.entry.ItemEntry;
/*     */ import net.minecraft.loot.entry.LootPoolEntry;
/*     */ import net.minecraft.loot.function.SetStewEffectLootFunction;
/*     */ import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
/*     */ import net.minecraft.loot.provider.number.LootNumberProvider;
/*     */ import net.minecraft.loot.provider.number.UniformLootNumberProvider;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ 
/*     */ public final class VanillaArchaeologyLootTableGenerator extends Record implements LootTableGenerator {
/*     */   public void accept(BiConsumer<RegistryKey<LootTable>, LootTable.Builder> lootTableBiConsumer) {
/*  20 */     lootTableBiConsumer.accept(LootTables.DESERT_WELL_ARCHAEOLOGY, 
/*     */         
/*  22 */         LootTable.builder()
/*  23 */         .pool(LootPool.builder()
/*     */           
/*  25 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  26 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ARMS_UP_POTTERY_SHERD).weight(2))
/*  27 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BREWER_POTTERY_SHERD).weight(2))
/*  28 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BRICK))
/*  29 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.EMERALD))
/*  30 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.STICK))
/*     */ 
/*     */           
/*  33 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SUSPICIOUS_STEW).apply((LootFunction.Builder)SetStewEffectLootFunction.builder()
/*     */               
/*  35 */               .withEffect(StatusEffects.NIGHT_VISION, (LootNumberProvider)UniformLootNumberProvider.create(7.0F, 10.0F))
/*  36 */               .withEffect(StatusEffects.JUMP_BOOST, (LootNumberProvider)UniformLootNumberProvider.create(7.0F, 10.0F))
/*  37 */               .withEffect(StatusEffects.WEAKNESS, (LootNumberProvider)UniformLootNumberProvider.create(6.0F, 8.0F))
/*  38 */               .withEffect(StatusEffects.BLINDNESS, (LootNumberProvider)UniformLootNumberProvider.create(5.0F, 7.0F))
/*  39 */               .withEffect(StatusEffects.POISON, (LootNumberProvider)UniformLootNumberProvider.create(10.0F, 20.0F))
/*  40 */               .withEffect(StatusEffects.SATURATION, (LootNumberProvider)UniformLootNumberProvider.create(7.0F, 10.0F))))));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  45 */     lootTableBiConsumer.accept(LootTables.DESERT_PYRAMID_ARCHAEOLOGY, 
/*     */         
/*  47 */         LootTable.builder()
/*  48 */         .pool(LootPool.builder()
/*     */           
/*  50 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  51 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ARCHER_POTTERY_SHERD))
/*  52 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.MINER_POTTERY_SHERD))
/*  53 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.PRIZE_POTTERY_SHERD))
/*  54 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SKULL_POTTERY_SHERD))
/*  55 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DIAMOND))
/*  56 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.TNT))
/*  57 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GUNPOWDER))
/*  58 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.EMERALD))));
/*     */ 
/*     */     
/*  61 */     lootTableBiConsumer.accept(LootTables.TRAIL_RUINS_COMMON_ARCHAEOLOGY, 
/*     */         
/*  63 */         LootTable.builder()
/*  64 */         .pool(LootPool.builder()
/*     */           
/*  66 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  67 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.EMERALD).weight(2))
/*  68 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.WHEAT).weight(2))
/*  69 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.WOODEN_HOE).weight(2))
/*  70 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.CLAY).weight(2))
/*  71 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BRICK).weight(2))
/*  72 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.YELLOW_DYE).weight(2))
/*  73 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BLUE_DYE).weight(2))
/*  74 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LIGHT_BLUE_DYE).weight(2))
/*  75 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.WHITE_DYE).weight(2))
/*  76 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ORANGE_DYE).weight(2))
/*  77 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.RED_CANDLE).weight(2))
/*  78 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GREEN_CANDLE).weight(2))
/*  79 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.PURPLE_CANDLE).weight(2))
/*  80 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BROWN_CANDLE).weight(2))
/*  81 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.MAGENTA_STAINED_GLASS_PANE))
/*  82 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.PINK_STAINED_GLASS_PANE))
/*  83 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BLUE_STAINED_GLASS_PANE))
/*  84 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LIGHT_BLUE_STAINED_GLASS_PANE))
/*  85 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.RED_STAINED_GLASS_PANE))
/*  86 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.YELLOW_STAINED_GLASS_PANE))
/*  87 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.PURPLE_STAINED_GLASS_PANE))
/*  88 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SPRUCE_HANGING_SIGN))
/*  89 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.OAK_HANGING_SIGN))
/*  90 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLD_NUGGET))
/*  91 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.COAL))
/*  92 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.WHEAT_SEEDS))
/*  93 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BEETROOT_SEEDS))
/*  94 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DEAD_BUSH))
/*  95 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.FLOWER_POT))
/*  96 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.STRING))
/*  97 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LEAD))));
/*     */ 
/*     */     
/* 100 */     lootTableBiConsumer.accept(LootTables.TRAIL_RUINS_RARE_ARCHAEOLOGY, 
/*     */         
/* 102 */         LootTable.builder()
/* 103 */         .pool(LootPool.builder()
/*     */           
/* 105 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 106 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BURN_POTTERY_SHERD))
/* 107 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.DANGER_POTTERY_SHERD))
/* 108 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.FRIEND_POTTERY_SHERD))
/* 109 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.HEART_POTTERY_SHERD))
/* 110 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.HEARTBREAK_POTTERY_SHERD))
/* 111 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.HOWL_POTTERY_SHERD))
/* 112 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SHEAF_POTTERY_SHERD))
/* 113 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.WAYFINDER_ARMOR_TRIM_SMITHING_TEMPLATE))
/* 114 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.RAISER_ARMOR_TRIM_SMITHING_TEMPLATE))
/* 115 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SHAPER_ARMOR_TRIM_SMITHING_TEMPLATE))
/* 116 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.HOST_ARMOR_TRIM_SMITHING_TEMPLATE))
/* 117 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.MUSIC_DISC_RELIC))));
/*     */ 
/*     */     
/* 120 */     lootTableBiConsumer.accept(LootTables.OCEAN_RUIN_WARM_ARCHAEOLOGY, 
/*     */         
/* 122 */         LootTable.builder()
/* 123 */         .pool(LootPool.builder()
/*     */           
/* 125 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 126 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ANGLER_POTTERY_SHERD))
/* 127 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SHELTER_POTTERY_SHERD))
/* 128 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SNORT_POTTERY_SHERD))
/* 129 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SNIFFER_EGG))
/* 130 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_AXE))
/* 131 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.EMERALD).weight(2))
/* 132 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.WHEAT).weight(2))
/* 133 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.WOODEN_HOE).weight(2))
/* 134 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.COAL).weight(2))
/* 135 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLD_NUGGET).weight(2))));
/*     */ 
/*     */     
/* 138 */     lootTableBiConsumer.accept(LootTables.OCEAN_RUIN_COLD_ARCHAEOLOGY, 
/*     */         
/* 140 */         LootTable.builder()
/* 141 */         .pool(LootPool.builder()
/*     */           
/* 143 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 144 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BLADE_POTTERY_SHERD))
/* 145 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.EXPLORER_POTTERY_SHERD))
/* 146 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.MOURNER_POTTERY_SHERD))
/* 147 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.PLENTY_POTTERY_SHERD))
/* 148 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_AXE))
/* 149 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.EMERALD).weight(2))
/* 150 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.WHEAT).weight(2))
/* 151 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.WOODEN_HOE).weight(2))
/* 152 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.COAL).weight(2))
/* 153 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLD_NUGGET).weight(2))));
/*     */   }
/*     */   
/*     */   private final RegistryWrapper.WrapperLookup registries;
/*     */   
/*     */   public VanillaArchaeologyLootTableGenerator(RegistryWrapper.WrapperLookup wrapperLookup) {
/*     */     this.registries = wrapperLookup;
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/data/loottable/vanilla/VanillaArchaeologyLootTableGenerator;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/data/loottable/vanilla/VanillaArchaeologyLootTableGenerator;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/data/loottable/vanilla/VanillaArchaeologyLootTableGenerator;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/data/loottable/vanilla/VanillaArchaeologyLootTableGenerator;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/data/loottable/vanilla/VanillaArchaeologyLootTableGenerator;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/data/loottable/vanilla/VanillaArchaeologyLootTableGenerator;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public RegistryWrapper.WrapperLookup registries() {
/*     */     return this.registries;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\loottable\vanilla\VanillaArchaeologyLootTableGenerator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
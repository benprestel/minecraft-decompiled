/*     */ package net.minecraft.data.loottable.vanilla;
/*     */ import java.util.function.BiConsumer;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.data.loottable.LootTableGenerator;
/*     */ import net.minecraft.entity.passive.ChickenVariants;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.loot.LootPool;
/*     */ import net.minecraft.loot.LootTable;
/*     */ import net.minecraft.loot.LootTables;
/*     */ import net.minecraft.loot.condition.EntityPropertiesLootCondition;
/*     */ import net.minecraft.loot.context.LootContext;
/*     */ import net.minecraft.loot.entry.EmptyEntry;
/*     */ import net.minecraft.loot.entry.ItemEntry;
/*     */ import net.minecraft.loot.entry.LootPoolEntry;
/*     */ import net.minecraft.loot.function.LootFunction;
/*     */ import net.minecraft.loot.function.SetCountLootFunction;
/*     */ import net.minecraft.loot.function.SetPotionLootFunction;
/*     */ import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
/*     */ import net.minecraft.loot.provider.number.LootNumberProvider;
/*     */ import net.minecraft.loot.provider.number.UniformLootNumberProvider;
/*     */ import net.minecraft.potion.Potions;
/*     */ import net.minecraft.predicate.component.ComponentMapPredicate;
/*     */ import net.minecraft.predicate.component.ComponentsPredicate;
/*     */ import net.minecraft.predicate.entity.EntityPredicate;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.LazyRegistryEntryReference;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ 
/*     */ public final class VanillaGiftLootTableGenerator extends Record implements LootTableGenerator {
/*     */   public void accept(BiConsumer<RegistryKey<LootTable>, LootTable.Builder> lootTableBiConsumer) {
/*  34 */     RegistryWrapper.Impl impl = this.registries.getOrThrow(RegistryKeys.CHICKEN_VARIANT);
/*  35 */     lootTableBiConsumer.accept(LootTables.CAT_MORNING_GIFT_GAMEPLAY, 
/*     */         
/*  37 */         LootTable.builder()
/*  38 */         .pool(LootPool.builder()
/*     */           
/*  40 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  41 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.RABBIT_HIDE).weight(10))
/*  42 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.RABBIT_FOOT).weight(10))
/*  43 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.CHICKEN).weight(10))
/*  44 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.FEATHER).weight(10))
/*  45 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ROTTEN_FLESH).weight(10))
/*  46 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.STRING).weight(10))
/*  47 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.PHANTOM_MEMBRANE).weight(2))));
/*     */ 
/*     */     
/*  50 */     lootTableBiConsumer.accept(LootTables.HERO_OF_THE_VILLAGE_ARMORER_GIFT_GAMEPLAY, 
/*     */         
/*  52 */         LootTable.builder()
/*  53 */         .pool(LootPool.builder()
/*     */           
/*  55 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  56 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.CHAINMAIL_HELMET))
/*  57 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.CHAINMAIL_CHESTPLATE))
/*  58 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.CHAINMAIL_LEGGINGS))
/*  59 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.CHAINMAIL_BOOTS))));
/*     */ 
/*     */     
/*  62 */     lootTableBiConsumer.accept(LootTables.HERO_OF_THE_VILLAGE_BUTCHER_GIFT_GAMEPLAY, 
/*     */         
/*  64 */         LootTable.builder()
/*  65 */         .pool(LootPool.builder()
/*     */           
/*  67 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  68 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.COOKED_RABBIT))
/*  69 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.COOKED_CHICKEN))
/*  70 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.COOKED_PORKCHOP))
/*  71 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.COOKED_BEEF))
/*  72 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.COOKED_MUTTON))));
/*     */ 
/*     */     
/*  75 */     lootTableBiConsumer.accept(LootTables.HERO_OF_THE_VILLAGE_CARTOGRAPHER_GIFT_GAMEPLAY, 
/*     */         
/*  77 */         LootTable.builder()
/*  78 */         .pool(LootPool.builder().rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F)).with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.MAP)).with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.PAPER))));
/*     */     
/*  80 */     lootTableBiConsumer.accept(LootTables.HERO_OF_THE_VILLAGE_CLERIC_GIFT_GAMEPLAY, 
/*     */         
/*  82 */         LootTable.builder()
/*  83 */         .pool(LootPool.builder().rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F)).with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.REDSTONE)).with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LAPIS_LAZULI))));
/*     */     
/*  85 */     lootTableBiConsumer.accept(LootTables.HERO_OF_THE_VILLAGE_FARMER_GIFT_GAMEPLAY, 
/*     */         
/*  87 */         LootTable.builder()
/*  88 */         .pool(LootPool.builder()
/*     */           
/*  90 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  91 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BREAD))
/*  92 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.PUMPKIN_PIE))
/*  93 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.COOKIE))));
/*     */ 
/*     */     
/*  96 */     lootTableBiConsumer.accept(LootTables.HERO_OF_THE_VILLAGE_FISHERMAN_GIFT_GAMEPLAY, 
/*     */         
/*  98 */         LootTable.builder()
/*  99 */         .pool(LootPool.builder().rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F)).with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.COD)).with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SALMON))));
/*     */     
/* 101 */     lootTableBiConsumer.accept(LootTables.HERO_OF_THE_VILLAGE_FLETCHER_GIFT_GAMEPLAY, 
/*     */         
/* 103 */         LootTable.builder()
/* 104 */         .pool(LootPool.builder()
/*     */           
/* 106 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 107 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ARROW).weight(26))
/*     */           
/* 109 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.TIPPED_ARROW).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))).apply((LootFunction.Builder)SetPotionLootFunction.builder(Potions.SWIFTNESS)))
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 114 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.TIPPED_ARROW).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))).apply((LootFunction.Builder)SetPotionLootFunction.builder(Potions.SLOWNESS)))
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 119 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.TIPPED_ARROW).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))).apply((LootFunction.Builder)SetPotionLootFunction.builder(Potions.STRENGTH)))
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 124 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.TIPPED_ARROW).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))).apply((LootFunction.Builder)SetPotionLootFunction.builder(Potions.HEALING)))
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 129 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.TIPPED_ARROW).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))).apply((LootFunction.Builder)SetPotionLootFunction.builder(Potions.HARMING)))
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 134 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.TIPPED_ARROW).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))).apply((LootFunction.Builder)SetPotionLootFunction.builder(Potions.LEAPING)))
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 139 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.TIPPED_ARROW).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))).apply((LootFunction.Builder)SetPotionLootFunction.builder(Potions.REGENERATION)))
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 144 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.TIPPED_ARROW).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))).apply((LootFunction.Builder)SetPotionLootFunction.builder(Potions.FIRE_RESISTANCE)))
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 149 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.TIPPED_ARROW).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))).apply((LootFunction.Builder)SetPotionLootFunction.builder(Potions.WATER_BREATHING)))
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 154 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.TIPPED_ARROW).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))).apply((LootFunction.Builder)SetPotionLootFunction.builder(Potions.INVISIBILITY)))
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 159 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.TIPPED_ARROW).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))).apply((LootFunction.Builder)SetPotionLootFunction.builder(Potions.NIGHT_VISION)))
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 164 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.TIPPED_ARROW).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))).apply((LootFunction.Builder)SetPotionLootFunction.builder(Potions.WEAKNESS)))
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 169 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.TIPPED_ARROW).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))).apply((LootFunction.Builder)SetPotionLootFunction.builder(Potions.POISON)))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 175 */     lootTableBiConsumer.accept(LootTables.HERO_OF_THE_VILLAGE_LEATHERWORKER_GIFT_GAMEPLAY, 
/*     */         
/* 177 */         LootTable.builder().pool(LootPool.builder().rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F)).with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LEATHER))));
/*     */     
/* 179 */     lootTableBiConsumer.accept(LootTables.HERO_OF_THE_VILLAGE_LIBRARIAN_GIFT_GAMEPLAY, 
/*     */         
/* 181 */         LootTable.builder().pool(LootPool.builder().rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F)).with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BOOK))));
/*     */     
/* 183 */     lootTableBiConsumer.accept(LootTables.HERO_OF_THE_VILLAGE_MASON_GIFT_GAMEPLAY, 
/*     */         
/* 185 */         LootTable.builder().pool(LootPool.builder().rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F)).with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.CLAY))));
/*     */     
/* 187 */     lootTableBiConsumer.accept(LootTables.HERO_OF_THE_VILLAGE_SHEPHERD_GIFT_GAMEPLAY, 
/*     */         
/* 189 */         LootTable.builder()
/* 190 */         .pool(LootPool.builder()
/*     */           
/* 192 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 193 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.WHITE_WOOL))
/* 194 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ORANGE_WOOL))
/* 195 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.MAGENTA_WOOL))
/* 196 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LIGHT_BLUE_WOOL))
/* 197 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.YELLOW_WOOL))
/* 198 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LIME_WOOL))
/* 199 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.PINK_WOOL))
/* 200 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GRAY_WOOL))
/* 201 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LIGHT_GRAY_WOOL))
/* 202 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.CYAN_WOOL))
/* 203 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.PURPLE_WOOL))
/* 204 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BLUE_WOOL))
/* 205 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BROWN_WOOL))
/* 206 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GREEN_WOOL))
/* 207 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.RED_WOOL))
/* 208 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BLACK_WOOL))));
/*     */ 
/*     */     
/* 211 */     lootTableBiConsumer.accept(LootTables.HERO_OF_THE_VILLAGE_TOOLSMITH_GIFT_GAMEPLAY, 
/*     */         
/* 213 */         LootTable.builder()
/* 214 */         .pool(LootPool.builder()
/*     */           
/* 216 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 217 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.STONE_PICKAXE))
/* 218 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.STONE_AXE))
/* 219 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.STONE_HOE))
/* 220 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.STONE_SHOVEL))));
/*     */ 
/*     */     
/* 223 */     lootTableBiConsumer.accept(LootTables.HERO_OF_THE_VILLAGE_WEAPONSMITH_GIFT_GAMEPLAY, 
/*     */         
/* 225 */         LootTable.builder()
/* 226 */         .pool(LootPool.builder()
/*     */           
/* 228 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 229 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.STONE_AXE))
/* 230 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLDEN_AXE))
/* 231 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_AXE))));
/*     */ 
/*     */     
/* 234 */     lootTableBiConsumer.accept(LootTables.HERO_OF_THE_VILLAGE_UNEMPLOYED_GIFT_GAMEPLAY, 
/*     */         
/* 236 */         LootTable.builder().pool(LootPool.builder().rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F)).with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.WHEAT_SEEDS))));
/*     */     
/* 238 */     lootTableBiConsumer.accept(LootTables.HERO_OF_THE_VILLAGE_BABY_GIFT_GAMEPLAY, 
/*     */         
/* 240 */         LootTable.builder().pool(LootPool.builder().rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F)).with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.POPPY))));
/*     */     
/* 242 */     lootTableBiConsumer.accept(LootTables.SNIFFER_DIGGING_GAMEPLAY, 
/*     */         
/* 244 */         LootTable.builder()
/* 245 */         .pool(LootPool.builder()
/*     */           
/* 247 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 248 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.TORCHFLOWER_SEEDS))
/* 249 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.PITCHER_POD))));
/*     */ 
/*     */     
/* 252 */     lootTableBiConsumer.accept(LootTables.PANDA_SNEEZE_GAMEPLAY, 
/*     */         
/* 254 */         LootTable.builder()
/* 255 */         .pool(LootPool.builder()
/*     */           
/* 257 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 258 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SLIME_BALL).weight(1))
/* 259 */           .with((LootPoolEntry.Builder)EmptyEntry.builder().weight(699))));
/*     */ 
/*     */     
/* 262 */     lootTableBiConsumer.accept(LootTables.CHICKEN_LAY_GAMEPLAY, 
/*     */         
/* 264 */         LootTable.builder()
/* 265 */         .pool(LootPool.builder()
/*     */           
/* 267 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*     */           
/* 269 */           .with((LootPoolEntry.Builder)AlternativeEntry.builder(new LootPoolEntry.Builder[] {
/* 270 */                 ItemEntry.builder((ItemConvertible)Items.EGG)
/*     */ 
/*     */ 
/*     */                 
/* 274 */                 .conditionally(EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().components(ComponentsPredicate.Builder.create().exact(ComponentMapPredicate.of(DataComponentTypes.CHICKEN_VARIANT, new LazyRegistryEntryReference((RegistryEntry)impl.getOrThrow(ChickenVariants.TEMPERATE)))).build()))), 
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
/* 286 */                 ItemEntry.builder((ItemConvertible)Items.BROWN_EGG)
/*     */ 
/*     */ 
/*     */                 
/* 290 */                 .conditionally(EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().components(ComponentsPredicate.Builder.create().exact(ComponentMapPredicate.of(DataComponentTypes.CHICKEN_VARIANT, new LazyRegistryEntryReference((RegistryEntry)impl.getOrThrow(ChickenVariants.WARM)))).build()))), 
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
/* 302 */                 ItemEntry.builder((ItemConvertible)Items.BLUE_EGG)
/*     */ 
/*     */ 
/*     */                 
/* 306 */                 .conditionally(EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().components(ComponentsPredicate.Builder.create().exact(ComponentMapPredicate.of(DataComponentTypes.CHICKEN_VARIANT, new LazyRegistryEntryReference((RegistryEntry)impl.getOrThrow(ChickenVariants.COLD)))).build())))
/*     */               }))));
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
/* 322 */     lootTableBiConsumer.accept(LootTables.ARMADILLO_SHED_GAMEPLAY, 
/*     */         
/* 324 */         LootTable.builder().pool(LootPool.builder().rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F)).with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ARMADILLO_SCUTE))));
/*     */   }
/*     */   
/*     */   private final RegistryWrapper.WrapperLookup registries;
/*     */   
/*     */   public VanillaGiftLootTableGenerator(RegistryWrapper.WrapperLookup wrapperLookup) {
/*     */     this.registries = wrapperLookup;
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/data/loottable/vanilla/VanillaGiftLootTableGenerator;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/data/loottable/vanilla/VanillaGiftLootTableGenerator;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/data/loottable/vanilla/VanillaGiftLootTableGenerator;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/data/loottable/vanilla/VanillaGiftLootTableGenerator;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/data/loottable/vanilla/VanillaGiftLootTableGenerator;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/data/loottable/vanilla/VanillaGiftLootTableGenerator;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public RegistryWrapper.WrapperLookup registries() {
/*     */     return this.registries;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\loottable\vanilla\VanillaGiftLootTableGenerator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
/*     */ package net.minecraft.data.loottable;
/*     */ 
/*     */ import java.util.HashMap;
/*     */ import java.util.HashSet;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import java.util.function.BiConsumer;
/*     */ import java.util.function.Function;
/*     */ import java.util.stream.IntStream;
/*     */ import net.fabricmc.fabric.api.datagen.v1.loot.FabricBlockLootTableGenerator;
/*     */ import net.minecraft.block.BeehiveBlock;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.CandleBlock;
/*     */ import net.minecraft.block.CaveVines;
/*     */ import net.minecraft.block.DoorBlock;
/*     */ import net.minecraft.block.FlowerPotBlock;
/*     */ import net.minecraft.block.MultifaceBlock;
/*     */ import net.minecraft.block.PaleMossCarpetBlock;
/*     */ import net.minecraft.block.Segmented;
/*     */ import net.minecraft.block.SlabBlock;
/*     */ import net.minecraft.block.StemBlock;
/*     */ import net.minecraft.block.TallPlantBlock;
/*     */ import net.minecraft.block.enums.DoubleBlockHalf;
/*     */ import net.minecraft.block.enums.SlabType;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.enchantment.Enchantment;
/*     */ import net.minecraft.enchantment.Enchantments;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.loot.LootPool;
/*     */ import net.minecraft.loot.LootTable;
/*     */ import net.minecraft.loot.condition.BlockStatePropertyLootCondition;
/*     */ import net.minecraft.loot.condition.LocationCheckLootCondition;
/*     */ import net.minecraft.loot.condition.LootCondition;
/*     */ import net.minecraft.loot.condition.LootConditionConsumingBuilder;
/*     */ import net.minecraft.loot.condition.MatchToolLootCondition;
/*     */ import net.minecraft.loot.condition.RandomChanceLootCondition;
/*     */ import net.minecraft.loot.condition.SurvivesExplosionLootCondition;
/*     */ import net.minecraft.loot.condition.TableBonusLootCondition;
/*     */ import net.minecraft.loot.entry.AlternativeEntry;
/*     */ import net.minecraft.loot.entry.ItemEntry;
/*     */ import net.minecraft.loot.entry.LeafEntry;
/*     */ import net.minecraft.loot.entry.LootPoolEntry;
/*     */ import net.minecraft.loot.function.ApplyBonusLootFunction;
/*     */ import net.minecraft.loot.function.CopyComponentsLootFunction;
/*     */ import net.minecraft.loot.function.CopyStateLootFunction;
/*     */ import net.minecraft.loot.function.ExplosionDecayLootFunction;
/*     */ import net.minecraft.loot.function.LimitCountLootFunction;
/*     */ import net.minecraft.loot.function.LootFunction;
/*     */ import net.minecraft.loot.function.LootFunctionConsumingBuilder;
/*     */ import net.minecraft.loot.function.SetCountLootFunction;
/*     */ import net.minecraft.loot.operator.BoundedIntUnaryOperator;
/*     */ import net.minecraft.loot.provider.number.BinomialLootNumberProvider;
/*     */ import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
/*     */ import net.minecraft.loot.provider.number.LootNumberProvider;
/*     */ import net.minecraft.loot.provider.number.UniformLootNumberProvider;
/*     */ import net.minecraft.predicate.BlockPredicate;
/*     */ import net.minecraft.predicate.NumberRange;
/*     */ import net.minecraft.predicate.StatePredicate;
/*     */ import net.minecraft.predicate.component.ComponentPredicate;
/*     */ import net.minecraft.predicate.component.ComponentPredicateTypes;
/*     */ import net.minecraft.predicate.component.ComponentsPredicate;
/*     */ import net.minecraft.predicate.entity.LocationPredicate;
/*     */ import net.minecraft.predicate.item.EnchantmentPredicate;
/*     */ import net.minecraft.predicate.item.EnchantmentsPredicate;
/*     */ import net.minecraft.predicate.item.ItemPredicate;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.resource.featuretoggle.FeatureSet;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ 
/*     */ public abstract class BlockLootTableGenerator implements LootTableGenerator, FabricBlockLootTableGenerator {
/*     */   protected final RegistryWrapper.WrapperLookup registries;
/*     */   protected final Set<Item> explosionImmuneItems;
/*     */   protected final FeatureSet requiredFeatures;
/*     */   
/*     */   public LootCondition.Builder createSilkTouchCondition() {
/*  89 */     return MatchToolLootCondition.builder(ItemPredicate.Builder.create().components(
/*  90 */           ComponentsPredicate.Builder.create().partial(ComponentPredicateTypes.ENCHANTMENTS, (ComponentPredicate)EnchantmentsPredicate.enchantments(List.of(new EnchantmentPredicate((RegistryEntry)this.registries.getOrThrow(RegistryKeys.ENCHANTMENT).getOrThrow(Enchantments.SILK_TOUCH), NumberRange.IntRange.atLeast(1))))).build()));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected final Map<RegistryKey<LootTable>, LootTable.Builder> lootTables;
/*     */ 
/*     */   
/*     */   protected static final float[] SAPLING_DROP_CHANCE = new float[] { 0.05F, 0.0625F, 0.083333336F, 0.1F };
/*     */ 
/*     */   
/*     */   private static final float[] LEAVES_STICK_DROP_CHANCE = new float[] { 0.02F, 0.022222223F, 0.025F, 0.033333335F, 0.1F };
/*     */ 
/*     */   
/*     */   public LootCondition.Builder createWithoutSilkTouchCondition() {
/* 105 */     return createSilkTouchCondition().invert();
/*     */   }
/*     */   
/*     */   public LootCondition.Builder createWithShearsCondition() {
/* 109 */     return MatchToolLootCondition.builder(ItemPredicate.Builder.create().items((RegistryEntryLookup)this.registries.getOrThrow(RegistryKeys.ITEM), new ItemConvertible[] { (ItemConvertible)Items.SHEARS }));
/*     */   }
/*     */   
/*     */   public final LootCondition.Builder createWithSilkTouchOrShearsCondition() {
/* 113 */     return (LootCondition.Builder)createWithShearsCondition().or(createSilkTouchCondition());
/*     */   }
/*     */   
/*     */   public final LootCondition.Builder createWithoutShearsOrSilkTouchCondition() {
/* 117 */     return createWithSilkTouchOrShearsCondition().invert();
/*     */   }
/*     */   
/*     */   protected BlockLootTableGenerator(Set<Item> explosionImmuneItems, FeatureSet requiredFeatures, RegistryWrapper.WrapperLookup registries) {
/* 121 */     this(explosionImmuneItems, requiredFeatures, new HashMap<>(), registries);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected BlockLootTableGenerator(Set<Item> explosionImmuneItems, FeatureSet requiredFeatures, Map<RegistryKey<LootTable>, LootTable.Builder> lootTables, RegistryWrapper.WrapperLookup registries) {
/* 130 */     this.explosionImmuneItems = explosionImmuneItems;
/* 131 */     this.requiredFeatures = requiredFeatures;
/* 132 */     this.lootTables = lootTables;
/* 133 */     this.registries = registries;
/*     */   }
/*     */   
/*     */   public <T extends LootFunctionConsumingBuilder<T>> T applyExplosionDecay(ItemConvertible drop, LootFunctionConsumingBuilder<T> builder) {
/* 137 */     return (T)(!this.explosionImmuneItems.contains(drop.asItem()) ? builder.apply((LootFunction.Builder)ExplosionDecayLootFunction.builder()) : builder.getThisFunctionConsumingBuilder());
/*     */   }
/*     */   
/*     */   public <T extends LootConditionConsumingBuilder<T>> T addSurvivesExplosionCondition(ItemConvertible drop, LootConditionConsumingBuilder<T> builder) {
/* 141 */     if (!this.explosionImmuneItems.contains(drop.asItem()))
/* 142 */       return (T)builder.conditionally(SurvivesExplosionLootCondition.builder()); 
/* 143 */     return (T)builder.getThisConditionConsumingBuilder();
/*     */   }
/*     */   
/*     */   public LootTable.Builder drops(ItemConvertible drop) {
/* 147 */     return LootTable.builder()
/* 148 */       .pool(addSurvivesExplosionCondition(drop, (LootConditionConsumingBuilder<LootPool.Builder>)LootPool.builder().rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F)).with((LootPoolEntry.Builder)ItemEntry.builder(drop))));
/*     */   }
/*     */   
/*     */   public static LootTable.Builder drops(Block drop, LootCondition.Builder conditionBuilder, LootPoolEntry.Builder<?> child) {
/* 152 */     return LootTable.builder()
/* 153 */       .pool(LootPool.builder().rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F)).with((LootPoolEntry.Builder)((LeafEntry.Builder)ItemEntry.builder((ItemConvertible)drop).conditionally(conditionBuilder)).alternatively(child)));
/*     */   }
/*     */   
/*     */   public LootTable.Builder dropsWithSilkTouch(Block block, LootPoolEntry.Builder<?> loot) {
/* 157 */     return drops(block, createSilkTouchCondition(), loot);
/*     */   }
/*     */   
/*     */   public LootTable.Builder dropsWithShears(Block block, LootPoolEntry.Builder<?> loot) {
/* 161 */     return drops(block, createWithShearsCondition(), loot);
/*     */   }
/*     */   
/*     */   public LootTable.Builder dropsWithSilkTouchOrShears(Block block, LootPoolEntry.Builder<?> loot) {
/* 165 */     return drops(block, createWithSilkTouchOrShearsCondition(), loot);
/*     */   }
/*     */   
/*     */   public LootTable.Builder drops(Block withSilkTouch, ItemConvertible withoutSilkTouch) {
/* 169 */     return dropsWithSilkTouch(withSilkTouch, addSurvivesExplosionCondition((ItemConvertible)withSilkTouch, (LootConditionConsumingBuilder<LootPoolEntry.Builder>)ItemEntry.builder(withoutSilkTouch)));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public LootTable.Builder drops(ItemConvertible drop, LootNumberProvider count) {
/* 175 */     return LootTable.builder()
/* 176 */       .pool(LootPool.builder()
/*     */         
/* 178 */         .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 179 */         .with(applyExplosionDecay(drop, (LootFunctionConsumingBuilder<LootPoolEntry.Builder>)ItemEntry.builder(drop).apply((LootFunction.Builder)SetCountLootFunction.builder(count)))));
/*     */   }
/*     */ 
/*     */   
/*     */   public LootTable.Builder drops(Block block, ItemConvertible drop, LootNumberProvider count) {
/* 184 */     return dropsWithSilkTouch(block, applyExplosionDecay((ItemConvertible)block, (LootFunctionConsumingBuilder<LootPoolEntry.Builder>)ItemEntry.builder(drop).apply((LootFunction.Builder)SetCountLootFunction.builder(count))));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public final LootTable.Builder dropsWithSilkTouch(ItemConvertible drop) {
/* 190 */     return LootTable.builder()
/* 191 */       .pool(LootPool.builder().conditionally(createSilkTouchCondition()).rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F)).with((LootPoolEntry.Builder)ItemEntry.builder(drop)));
/*     */   }
/*     */   
/*     */   public final LootTable.Builder pottedPlantDrops(ItemConvertible drop) {
/* 195 */     return LootTable.builder()
/*     */       
/* 197 */       .pool(addSurvivesExplosionCondition((ItemConvertible)Blocks.FLOWER_POT, (LootConditionConsumingBuilder<LootPool.Builder>)LootPool.builder()
/* 198 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F)).with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.FLOWER_POT))))
/*     */ 
/*     */       
/* 201 */       .pool(addSurvivesExplosionCondition(drop, (LootConditionConsumingBuilder<LootPool.Builder>)LootPool.builder().rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F)).with((LootPoolEntry.Builder)ItemEntry.builder(drop))));
/*     */   }
/*     */   
/*     */   public LootTable.Builder slabDrops(Block drop) {
/* 205 */     return LootTable.builder()
/* 206 */       .pool(LootPool.builder()
/*     */         
/* 208 */         .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*     */         
/* 210 */         .with(applyExplosionDecay((ItemConvertible)drop, (LootFunctionConsumingBuilder<LootPoolEntry.Builder>)ItemEntry.builder((ItemConvertible)drop)
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 215 */             .apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(2.0F)).conditionally((LootCondition.Builder)BlockStatePropertyLootCondition.builder(drop).properties(StatePredicate.Builder.create().exactMatch((Property)SlabBlock.TYPE, (Comparable)SlabType.DOUBLE)))))));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public <T extends Comparable<T> & net.minecraft.util.StringIdentifiable> LootTable.Builder dropsWithProperty(Block drop, Property<T> property, T value) {
/* 223 */     return LootTable.builder()
/*     */       
/* 225 */       .pool(addSurvivesExplosionCondition((ItemConvertible)drop, (LootConditionConsumingBuilder<LootPool.Builder>)LootPool.builder()
/*     */ 
/*     */           
/* 228 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 229 */           .with(ItemEntry.builder((ItemConvertible)drop)
/*     */             
/* 231 */             .conditionally((LootCondition.Builder)BlockStatePropertyLootCondition.builder(drop).properties(StatePredicate.Builder.create().exactMatch(property, (Comparable)value))))));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public LootTable.Builder nameableContainerDrops(Block drop) {
/* 238 */     return LootTable.builder()
/*     */       
/* 240 */       .pool(addSurvivesExplosionCondition((ItemConvertible)drop, (LootConditionConsumingBuilder<LootPool.Builder>)LootPool.builder()
/*     */ 
/*     */           
/* 243 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 244 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)drop)
/*     */             
/* 246 */             .apply((LootFunction.Builder)CopyComponentsLootFunction.builder(CopyComponentsLootFunction.Source.BLOCK_ENTITY).include(DataComponentTypes.CUSTOM_NAME)))));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public LootTable.Builder shulkerBoxDrops(Block drop) {
/* 253 */     return LootTable.builder()
/*     */       
/* 255 */       .pool(addSurvivesExplosionCondition((ItemConvertible)drop, (LootConditionConsumingBuilder<LootPool.Builder>)LootPool.builder()
/*     */ 
/*     */           
/* 258 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 259 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)drop)
/*     */             
/* 261 */             .apply((LootFunction.Builder)CopyComponentsLootFunction.builder(CopyComponentsLootFunction.Source.BLOCK_ENTITY)
/*     */               
/* 263 */               .include(DataComponentTypes.CUSTOM_NAME)
/* 264 */               .include(DataComponentTypes.CONTAINER)
/* 265 */               .include(DataComponentTypes.LOCK)
/* 266 */               .include(DataComponentTypes.CONTAINER_LOOT)))));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public LootTable.Builder copperOreDrops(Block drop) {
/* 274 */     RegistryWrapper.Impl<Enchantment> impl = this.registries.getOrThrow(RegistryKeys.ENCHANTMENT);
/* 275 */     return dropsWithSilkTouch(drop, 
/*     */         
/* 277 */         applyExplosionDecay((ItemConvertible)drop, (LootFunctionConsumingBuilder<LootPoolEntry.Builder>)ItemEntry.builder((ItemConvertible)Items.RAW_COPPER)
/*     */ 
/*     */           
/* 280 */           .apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 5.0F)))
/* 281 */           .apply((LootFunction.Builder)ApplyBonusLootFunction.oreDrops((RegistryEntry)impl.getOrThrow(Enchantments.FORTUNE)))));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public LootTable.Builder lapisOreDrops(Block drop) {
/* 287 */     RegistryWrapper.Impl<Enchantment> impl = this.registries.getOrThrow(RegistryKeys.ENCHANTMENT);
/* 288 */     return dropsWithSilkTouch(drop, 
/*     */         
/* 290 */         applyExplosionDecay((ItemConvertible)drop, (LootFunctionConsumingBuilder<LootPoolEntry.Builder>)ItemEntry.builder((ItemConvertible)Items.LAPIS_LAZULI)
/*     */ 
/*     */           
/* 293 */           .apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(4.0F, 9.0F)))
/* 294 */           .apply((LootFunction.Builder)ApplyBonusLootFunction.oreDrops((RegistryEntry)impl.getOrThrow(Enchantments.FORTUNE)))));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public LootTable.Builder redstoneOreDrops(Block drop) {
/* 300 */     RegistryWrapper.Impl<Enchantment> impl = this.registries.getOrThrow(RegistryKeys.ENCHANTMENT);
/* 301 */     return dropsWithSilkTouch(drop, 
/*     */         
/* 303 */         applyExplosionDecay((ItemConvertible)drop, (LootFunctionConsumingBuilder<LootPoolEntry.Builder>)ItemEntry.builder((ItemConvertible)Items.REDSTONE)
/*     */ 
/*     */           
/* 306 */           .apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(4.0F, 5.0F)))
/* 307 */           .apply((LootFunction.Builder)ApplyBonusLootFunction.uniformBonusCount((RegistryEntry)impl.getOrThrow(Enchantments.FORTUNE)))));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public LootTable.Builder bannerDrops(Block drop) {
/* 313 */     return LootTable.builder()
/*     */       
/* 315 */       .pool(addSurvivesExplosionCondition((ItemConvertible)drop, (LootConditionConsumingBuilder<LootPool.Builder>)LootPool.builder()
/*     */ 
/*     */           
/* 318 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 319 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)drop)
/*     */             
/* 321 */             .apply((LootFunction.Builder)CopyComponentsLootFunction.builder(CopyComponentsLootFunction.Source.BLOCK_ENTITY)
/*     */               
/* 323 */               .include(DataComponentTypes.CUSTOM_NAME)
/* 324 */               .include(DataComponentTypes.ITEM_NAME)
/* 325 */               .include(DataComponentTypes.TOOLTIP_DISPLAY)
/* 326 */               .include(DataComponentTypes.BANNER_PATTERNS)
/* 327 */               .include(DataComponentTypes.RARITY)))));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public LootTable.Builder beeNestDrops(Block drop) {
/* 335 */     return LootTable.builder()
/* 336 */       .pool(LootPool.builder()
/*     */         
/* 338 */         .conditionally(createSilkTouchCondition())
/* 339 */         .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 340 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)drop)
/*     */           
/* 342 */           .apply((LootFunction.Builder)CopyComponentsLootFunction.builder(CopyComponentsLootFunction.Source.BLOCK_ENTITY).include(DataComponentTypes.BEES))
/* 343 */           .apply((LootFunction.Builder)CopyStateLootFunction.builder(drop).addProperty((Property)BeehiveBlock.HONEY_LEVEL))));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public LootTable.Builder beehiveDrops(Block drop) {
/* 349 */     return LootTable.builder()
/* 350 */       .pool(LootPool.builder()
/*     */         
/* 352 */         .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 353 */         .with((LootPoolEntry.Builder)((LeafEntry.Builder)ItemEntry.builder((ItemConvertible)drop)
/*     */           
/* 355 */           .conditionally(createSilkTouchCondition()))
/* 356 */           .apply((LootFunction.Builder)CopyComponentsLootFunction.builder(CopyComponentsLootFunction.Source.BLOCK_ENTITY).include(DataComponentTypes.BEES))
/* 357 */           .apply((LootFunction.Builder)CopyStateLootFunction.builder(drop).addProperty((Property)BeehiveBlock.HONEY_LEVEL))
/* 358 */           .alternatively((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)drop))));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public LootTable.Builder glowBerryDrops(Block drop) {
/* 364 */     return LootTable.builder()
/* 365 */       .pool(LootPool.builder()
/*     */         
/* 367 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GLOW_BERRIES))
/* 368 */         .conditionally((LootCondition.Builder)BlockStatePropertyLootCondition.builder(drop).properties(StatePredicate.Builder.create().exactMatch((Property)CaveVines.BERRIES, true))));
/*     */   }
/*     */ 
/*     */   
/*     */   public LootTable.Builder oreDrops(Block withSilkTouch, Item withoutSilkTouch) {
/* 373 */     RegistryWrapper.Impl<Enchantment> impl = this.registries.getOrThrow(RegistryKeys.ENCHANTMENT);
/* 374 */     return dropsWithSilkTouch(withSilkTouch, 
/*     */         
/* 376 */         applyExplosionDecay((ItemConvertible)withSilkTouch, (LootFunctionConsumingBuilder<LootPoolEntry.Builder>)ItemEntry.builder((ItemConvertible)withoutSilkTouch)
/* 377 */           .apply((LootFunction.Builder)ApplyBonusLootFunction.oreDrops((RegistryEntry)impl.getOrThrow(Enchantments.FORTUNE)))));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public LootTable.Builder mushroomBlockDrops(Block withSilkTouch, ItemConvertible withoutSilkTouch) {
/* 385 */     return dropsWithSilkTouch(withSilkTouch, applyExplosionDecay((ItemConvertible)withSilkTouch, (LootFunctionConsumingBuilder<LootPoolEntry.Builder>)ItemEntry.builder(withoutSilkTouch)
/*     */ 
/*     */           
/* 388 */           .apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(-6.0F, 2.0F)))
/* 389 */           .apply((LootFunction.Builder)LimitCountLootFunction.builder(BoundedIntUnaryOperator.createMin(0)))));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public LootTable.Builder shortPlantDrops(Block withShears) {
/* 395 */     RegistryWrapper.Impl<Enchantment> impl = this.registries.getOrThrow(RegistryKeys.ENCHANTMENT);
/*     */ 
/*     */     
/* 398 */     return dropsWithShears(withShears, applyExplosionDecay((ItemConvertible)withShears, (LootFunctionConsumingBuilder<LootPoolEntry.Builder>)((LeafEntry.Builder)ItemEntry.builder((ItemConvertible)Items.WHEAT_SEEDS)
/*     */ 
/*     */           
/* 401 */           .conditionally(RandomChanceLootCondition.builder(0.125F)))
/* 402 */           .apply((LootFunction.Builder)ApplyBonusLootFunction.uniformBonusCount((RegistryEntry)impl.getOrThrow(Enchantments.FORTUNE), 2))));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public LootTable.Builder cropStemDrops(Block stem, Item drop) {
/* 408 */     return LootTable.builder()
/*     */       
/* 410 */       .pool(applyExplosionDecay((ItemConvertible)stem, (LootFunctionConsumingBuilder<LootPool.Builder>)LootPool.builder()
/*     */ 
/*     */           
/* 413 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 414 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)drop)
/*     */ 
/*     */ 
/*     */             
/* 418 */             .apply(StemBlock.AGE.getValues(), age -> SetCountLootFunction.builder((LootNumberProvider)BinomialLootNumberProvider.create(3, (age.intValue() + 1) / 15.0F)).conditionally((LootCondition.Builder)BlockStatePropertyLootCondition.builder(block).properties(StatePredicate.Builder.create().exactMatch((Property)StemBlock.AGE, age.intValue())))))));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public LootTable.Builder attachedCropStemDrops(Block stem, Item drop) {
/* 427 */     return LootTable.builder()
/*     */       
/* 429 */       .pool(applyExplosionDecay((ItemConvertible)stem, (LootFunctionConsumingBuilder<LootPool.Builder>)LootPool.builder()
/*     */ 
/*     */           
/* 432 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 433 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)drop).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)BinomialLootNumberProvider.create(3, 0.53333336F))))));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public LootTable.Builder dropsWithShears(ItemConvertible item) {
/* 439 */     return LootTable.builder()
/* 440 */       .pool(LootPool.builder().rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F)).conditionally(createWithShearsCondition()).with((LootPoolEntry.Builder)ItemEntry.builder(item)));
/*     */   }
/*     */   
/*     */   public LootTable.Builder dropsWithSilkTouchOrShears(ItemConvertible item) {
/* 444 */     return LootTable.builder()
/* 445 */       .pool(LootPool.builder()
/* 446 */         .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F)).conditionally(createWithSilkTouchOrShearsCondition()).with((LootPoolEntry.Builder)ItemEntry.builder(item)));
/*     */   }
/*     */ 
/*     */   
/*     */   public LootTable.Builder multifaceGrowthDrops(Block drop, LootCondition.Builder condition) {
/* 451 */     return LootTable.builder()
/* 452 */       .pool(LootPool.builder()
/*     */ 
/*     */         
/* 455 */         .with(applyExplosionDecay((ItemConvertible)drop, 
/*     */             
/* 457 */             (LootFunctionConsumingBuilder<LootPoolEntry.Builder>)((LeafEntry.Builder)((LeafEntry.Builder)ItemEntry.builder((ItemConvertible)drop)
/* 458 */             .conditionally(condition))
/*     */ 
/*     */             
/* 461 */             .apply((Object[])Direction.values(), direction -> SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F), true).conditionally((LootCondition.Builder)BlockStatePropertyLootCondition.builder(block).properties(StatePredicate.Builder.create().exactMatch((Property)MultifaceBlock.getProperty(direction), true)))))
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 466 */             .apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(-1.0F), true)))));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public LootTable.Builder multifaceGrowthDrops(Block drop) {
/* 473 */     return LootTable.builder()
/* 474 */       .pool(LootPool.builder()
/*     */ 
/*     */         
/* 477 */         .with(applyExplosionDecay((ItemConvertible)drop, 
/*     */             
/* 479 */             (LootFunctionConsumingBuilder<LootPoolEntry.Builder>)((LeafEntry.Builder)ItemEntry.builder((ItemConvertible)drop)
/*     */ 
/*     */             
/* 482 */             .apply((Object[])Direction.values(), direction -> SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F), true).conditionally((LootCondition.Builder)BlockStatePropertyLootCondition.builder(block).properties(StatePredicate.Builder.create().exactMatch((Property)MultifaceBlock.getProperty(direction), true)))))
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 487 */             .apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(-1.0F), true)))));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public LootTable.Builder paleMossCarpetDrops(Block block) {
/* 494 */     return LootTable.builder()
/* 495 */       .pool(LootPool.builder()
/*     */ 
/*     */         
/* 498 */         .with(applyExplosionDecay((ItemConvertible)block, 
/*     */             
/* 500 */             (LootFunctionConsumingBuilder<LootPoolEntry.Builder>)ItemEntry.builder((ItemConvertible)block)
/* 501 */             .conditionally((LootCondition.Builder)BlockStatePropertyLootCondition.builder(block).properties(StatePredicate.Builder.create().exactMatch((Property)PaleMossCarpetBlock.BOTTOM, true))))));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public LootTable.Builder leavesDrops(Block leaves, Block sapling, float... saplingChance) {
/* 508 */     RegistryWrapper.Impl<Enchantment> impl = this.registries.getOrThrow(RegistryKeys.ENCHANTMENT);
/* 509 */     return dropsWithSilkTouchOrShears(leaves, ((LeafEntry.Builder)
/*     */         
/* 511 */         addSurvivesExplosionCondition((ItemConvertible)leaves, (LootConditionConsumingBuilder<LeafEntry.Builder>)ItemEntry.builder((ItemConvertible)sapling)))
/* 512 */         .conditionally(TableBonusLootCondition.builder((RegistryEntry)impl.getOrThrow(Enchantments.FORTUNE), saplingChance)))
/*     */       
/* 514 */       .pool(LootPool.builder()
/*     */         
/* 516 */         .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 517 */         .conditionally(createWithoutShearsOrSilkTouchCondition())
/* 518 */         .with(((LeafEntry.Builder)applyExplosionDecay((ItemConvertible)leaves, (LootFunctionConsumingBuilder<LeafEntry.Builder>)ItemEntry.builder((ItemConvertible)Items.STICK).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 2.0F)))))
/*     */ 
/*     */ 
/*     */           
/* 522 */           .conditionally(TableBonusLootCondition.builder((RegistryEntry)impl.getOrThrow(Enchantments.FORTUNE), LEAVES_STICK_DROP_CHANCE))));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public LootTable.Builder oakLeavesDrops(Block leaves, Block sapling, float... saplingChance) {
/* 528 */     RegistryWrapper.Impl<Enchantment> impl = this.registries.getOrThrow(RegistryKeys.ENCHANTMENT);
/* 529 */     return leavesDrops(leaves, sapling, saplingChance)
/* 530 */       .pool(LootPool.builder()
/*     */         
/* 532 */         .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 533 */         .conditionally(createWithoutShearsOrSilkTouchCondition())
/* 534 */         .with(((LeafEntry.Builder)addSurvivesExplosionCondition((ItemConvertible)leaves, (LootConditionConsumingBuilder<LeafEntry.Builder>)ItemEntry.builder((ItemConvertible)Items.APPLE)))
/*     */           
/* 536 */           .conditionally(TableBonusLootCondition.builder((RegistryEntry)impl.getOrThrow(Enchantments.FORTUNE), new float[] { 0.005F, 0.0055555557F, 0.00625F, 0.008333334F, 0.025F }))));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public LootTable.Builder mangroveLeavesDrops(Block leaves) {
/* 542 */     RegistryWrapper.Impl<Enchantment> impl = this.registries.getOrThrow(RegistryKeys.ENCHANTMENT);
/* 543 */     return dropsWithSilkTouchOrShears(leaves, ((LeafEntry.Builder)
/*     */ 
/*     */         
/* 546 */         applyExplosionDecay((ItemConvertible)Blocks.MANGROVE_LEAVES, (LootFunctionConsumingBuilder<LeafEntry.Builder>)ItemEntry.builder((ItemConvertible)Items.STICK).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 2.0F)))))
/*     */         
/* 548 */         .conditionally(TableBonusLootCondition.builder((RegistryEntry)impl.getOrThrow(Enchantments.FORTUNE), LEAVES_STICK_DROP_CHANCE)));
/*     */   }
/*     */ 
/*     */   
/*     */   public LootTable.Builder cropDrops(Block crop, Item product, Item seeds, LootCondition.Builder condition) {
/* 553 */     RegistryWrapper.Impl<Enchantment> impl = this.registries.getOrThrow(RegistryKeys.ENCHANTMENT);
/* 554 */     return applyExplosionDecay((ItemConvertible)crop, (LootFunctionConsumingBuilder<LootTable.Builder>)LootTable.builder()
/*     */ 
/*     */         
/* 557 */         .pool(LootPool.builder().with((LootPoolEntry.Builder)((LeafEntry.Builder)ItemEntry.builder((ItemConvertible)product).conditionally(condition)).alternatively((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)seeds))))
/* 558 */         .pool(LootPool.builder()
/*     */           
/* 560 */           .conditionally(condition)
/* 561 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)seeds).apply((LootFunction.Builder)ApplyBonusLootFunction.binomialWithBonusCount((RegistryEntry)impl.getOrThrow(Enchantments.FORTUNE), 0.5714286F, 3)))));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public LootTable.Builder seagrassDrops(Block seagrass) {
/* 568 */     return LootTable.builder().pool(LootPool.builder()
/*     */         
/* 570 */         .conditionally(createWithShearsCondition())
/* 571 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)seagrass).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(2.0F)))));
/*     */   }
/*     */ 
/*     */   
/*     */   public LootTable.Builder tallPlantDrops(Block tallPlant, Block shortPlant) {
/* 576 */     RegistryWrapper.Impl<Block> impl = this.registries.getOrThrow(RegistryKeys.BLOCK);
/*     */ 
/*     */ 
/*     */     
/* 580 */     AlternativeEntry.Builder builder = ((LeafEntry.Builder)ItemEntry.builder((ItemConvertible)shortPlant).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(2.0F))).conditionally(createWithShearsCondition())).alternatively(((LeafEntry.Builder)addSurvivesExplosionCondition((ItemConvertible)tallPlant, (LootConditionConsumingBuilder<LeafEntry.Builder>)ItemEntry.builder((ItemConvertible)Items.WHEAT_SEEDS)))
/*     */         
/* 582 */         .conditionally(RandomChanceLootCondition.builder(0.125F)));
/*     */     
/* 584 */     return LootTable.builder()
/* 585 */       .pool(
/* 586 */         LootPool.builder()
/* 587 */         .with((LootPoolEntry.Builder)builder)
/*     */         
/* 589 */         .conditionally((LootCondition.Builder)BlockStatePropertyLootCondition.builder(tallPlant).properties(StatePredicate.Builder.create().exactMatch((Property)TallPlantBlock.HALF, (Comparable)DoubleBlockHalf.LOWER)))
/*     */ 
/*     */ 
/*     */         
/* 593 */         .conditionally(LocationCheckLootCondition.builder(LocationPredicate.Builder.create().block(BlockPredicate.Builder.create().blocks((RegistryEntryLookup)impl, new Block[] { tallPlant }).state(StatePredicate.Builder.create().exactMatch((Property)TallPlantBlock.HALF, (Comparable)DoubleBlockHalf.UPPER))), new BlockPos(0, 1, 0))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 601 */       .pool(
/* 602 */         LootPool.builder()
/* 603 */         .with((LootPoolEntry.Builder)builder)
/*     */         
/* 605 */         .conditionally((LootCondition.Builder)BlockStatePropertyLootCondition.builder(tallPlant).properties(StatePredicate.Builder.create().exactMatch((Property)TallPlantBlock.HALF, (Comparable)DoubleBlockHalf.UPPER)))
/*     */ 
/*     */ 
/*     */         
/* 609 */         .conditionally(LocationCheckLootCondition.builder(LocationPredicate.Builder.create().block(BlockPredicate.Builder.create().blocks((RegistryEntryLookup)impl, new Block[] { tallPlant }).state(StatePredicate.Builder.create().exactMatch((Property)TallPlantBlock.HALF, (Comparable)DoubleBlockHalf.LOWER))), new BlockPos(0, -1, 0))));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public LootTable.Builder candleDrops(Block candle) {
/* 620 */     return LootTable.builder()
/* 621 */       .pool(LootPool.builder()
/*     */         
/* 623 */         .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*     */         
/* 625 */         .with(applyExplosionDecay((ItemConvertible)candle, ItemEntry.builder((ItemConvertible)candle)
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 630 */             .apply(List.of(Integer.valueOf(2), Integer.valueOf(3), Integer.valueOf(4)), candles -> SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(candles.intValue())).conditionally((LootCondition.Builder)BlockStatePropertyLootCondition.builder(block).properties(StatePredicate.Builder.create().exactMatch((Property)CandleBlock.CANDLES, candles.intValue())))))));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public LootTable.Builder segmentedDrops(Block segmented) {
/* 639 */     if (segmented instanceof Segmented) { Segmented segmented2 = (Segmented)segmented;
/* 640 */       return LootTable.builder()
/* 641 */         .pool(LootPool.builder()
/*     */           
/* 643 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*     */           
/* 645 */           .with(applyExplosionDecay((ItemConvertible)segmented, ItemEntry.builder((ItemConvertible)segmented)
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 650 */               .apply(IntStream.rangeClosed(1, 4).boxed().toList(), count -> SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(count.intValue())).conditionally((LootCondition.Builder)BlockStatePropertyLootCondition.builder(block).properties(StatePredicate.Builder.create().exactMatch((Property)segmented.getAmountProperty(), count.intValue()))))))); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 658 */     return dropsNothing();
/*     */   }
/*     */   
/*     */   public static LootTable.Builder candleCakeDrops(Block candleCake) {
/* 662 */     return LootTable.builder().pool(LootPool.builder().rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F)).with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)candleCake)));
/*     */   }
/*     */   
/*     */   public static LootTable.Builder dropsNothing() {
/* 666 */     return LootTable.builder();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void accept(BiConsumer<RegistryKey<LootTable>, LootTable.Builder> lootTableBiConsumer) {
/* 673 */     generate();
/* 674 */     Set<RegistryKey<LootTable>> set = new HashSet<>();
/*     */     
/* 676 */     for (Iterator<Block> iterator = Registries.BLOCK.iterator(); iterator.hasNext(); ) { Block block = iterator.next();
/* 677 */       if (!block.isEnabled(this.requiredFeatures))
/* 678 */         continue;  block.getLootTableKey().ifPresent(lootTableKey -> {
/*     */             if (set.add(lootTableKey)) {
/*     */               LootTable.Builder builder = this.lootTables.remove(lootTableKey);
/*     */               
/*     */               if (builder == null) {
/*     */                 throw new IllegalStateException(String.format(Locale.ROOT, "Missing loottable '%s' for '%s'", new Object[] { lootTableKey.getValue(), Registries.BLOCK.getId(block) }));
/*     */               }
/*     */               
/*     */               biConsumer.accept(lootTableKey, builder);
/*     */             } 
/*     */           }); }
/*     */ 
/*     */     
/* 691 */     if (!this.lootTables.isEmpty()) {
/* 692 */       throw new IllegalStateException("Created block loot tables for non-blocks: " + String.valueOf(this.lootTables.keySet()));
/*     */     }
/*     */   }
/*     */   
/*     */   public void addVinePlantDrop(Block vine, Block vinePlant) {
/* 697 */     RegistryWrapper.Impl<Enchantment> impl = this.registries.getOrThrow(RegistryKeys.ENCHANTMENT);
/* 698 */     LootTable.Builder builder = dropsWithSilkTouchOrShears(vine, 
/* 699 */         ItemEntry.builder((ItemConvertible)vine).conditionally(TableBonusLootCondition.builder((RegistryEntry)impl.getOrThrow(Enchantments.FORTUNE), new float[] { 0.33F, 0.55F, 0.77F, 1.0F })));
/*     */     
/* 701 */     addDrop(vine, builder);
/* 702 */     addDrop(vinePlant, builder);
/*     */   }
/*     */   
/*     */   public LootTable.Builder doorDrops(Block block) {
/* 706 */     return dropsWithProperty(block, (Property<DoubleBlockHalf>)DoorBlock.HALF, DoubleBlockHalf.LOWER);
/*     */   }
/*     */   
/*     */   public void addPottedPlantDrops(Block block) {
/* 710 */     addDrop(block, flowerPot -> pottedPlantDrops((ItemConvertible)((FlowerPotBlock)flowerPot).getContent()));
/*     */   }
/*     */   
/*     */   public void addDropWithSilkTouch(Block block, Block drop) {
/* 714 */     addDrop(block, dropsWithSilkTouch((ItemConvertible)drop));
/*     */   }
/*     */   
/*     */   public void addDrop(Block block, ItemConvertible drop) {
/* 718 */     addDrop(block, drops(drop));
/*     */   }
/*     */   
/*     */   public void addDropWithSilkTouch(Block block) {
/* 722 */     addDropWithSilkTouch(block, block);
/*     */   }
/*     */   
/*     */   public void addDrop(Block block) {
/* 726 */     addDrop(block, (ItemConvertible)block);
/*     */   }
/*     */   
/*     */   public void addDrop(Block block, Function<Block, LootTable.Builder> lootTableFunction) {
/* 730 */     addDrop(block, lootTableFunction.apply(block));
/*     */   }
/*     */ 
/*     */   
/*     */   public void addDrop(Block block, LootTable.Builder lootTable) {
/* 735 */     this.lootTables.put((RegistryKey<LootTable>)block.getLootTableKey().orElseThrow(() -> new IllegalStateException("Block " + String.valueOf(block) + " does not have loot table")), lootTable);
/*     */   }
/*     */   
/*     */   public abstract void generate();
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\loottable\BlockLootTableGenerator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
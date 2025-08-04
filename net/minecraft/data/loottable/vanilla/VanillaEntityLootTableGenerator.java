/*      */ package net.minecraft.data.loottable.vanilla;
/*      */ import net.minecraft.block.Blocks;
/*      */ import net.minecraft.data.loottable.LootTableData;
/*      */ import net.minecraft.entity.EntityType;
/*      */ import net.minecraft.entity.passive.FrogVariants;
/*      */ import net.minecraft.item.ItemConvertible;
/*      */ import net.minecraft.item.Items;
/*      */ import net.minecraft.loot.LootPool;
/*      */ import net.minecraft.loot.LootTable;
/*      */ import net.minecraft.loot.LootTables;
/*      */ import net.minecraft.loot.condition.DamageSourcePropertiesLootCondition;
/*      */ import net.minecraft.loot.condition.EntityPropertiesLootCondition;
/*      */ import net.minecraft.loot.condition.KilledByPlayerLootCondition;
/*      */ import net.minecraft.loot.condition.LootCondition;
/*      */ import net.minecraft.loot.condition.RandomChanceLootCondition;
/*      */ import net.minecraft.loot.condition.RandomChanceWithEnchantedBonusLootCondition;
/*      */ import net.minecraft.loot.context.LootContext;
/*      */ import net.minecraft.loot.entry.EmptyEntry;
/*      */ import net.minecraft.loot.entry.ItemEntry;
/*      */ import net.minecraft.loot.entry.LootPoolEntry;
/*      */ import net.minecraft.loot.entry.LootTableEntry;
/*      */ import net.minecraft.loot.entry.TagEntry;
/*      */ import net.minecraft.loot.function.EnchantedCountIncreaseLootFunction;
/*      */ import net.minecraft.loot.function.FurnaceSmeltLootFunction;
/*      */ import net.minecraft.loot.function.LootFunction;
/*      */ import net.minecraft.loot.function.SetCountLootFunction;
/*      */ import net.minecraft.loot.function.SetPotionLootFunction;
/*      */ import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
/*      */ import net.minecraft.loot.provider.number.LootNumberProvider;
/*      */ import net.minecraft.loot.provider.number.UniformLootNumberProvider;
/*      */ import net.minecraft.potion.Potions;
/*      */ import net.minecraft.predicate.NumberRange;
/*      */ import net.minecraft.predicate.TagPredicate;
/*      */ import net.minecraft.predicate.entity.DamageSourcePredicate;
/*      */ import net.minecraft.predicate.entity.EntityPredicate;
/*      */ import net.minecraft.predicate.entity.EntitySubPredicate;
/*      */ import net.minecraft.predicate.entity.SlimePredicate;
/*      */ import net.minecraft.registry.RegistryEntryLookup;
/*      */ import net.minecraft.registry.RegistryKey;
/*      */ import net.minecraft.registry.RegistryKeys;
/*      */ import net.minecraft.registry.RegistryWrapper;
/*      */ import net.minecraft.registry.tag.DamageTypeTags;
/*      */ import net.minecraft.registry.tag.EntityTypeTags;
/*      */ import net.minecraft.resource.featuretoggle.FeatureFlags;
/*      */ import net.minecraft.util.DyeColor;
/*      */ 
/*      */ public class VanillaEntityLootTableGenerator extends EntityLootTableGenerator {
/*      */   public VanillaEntityLootTableGenerator(RegistryWrapper.WrapperLookup registries) {
/*   49 */     super(FeatureFlags.FEATURE_MANAGER.getFeatureSet(), registries);
/*      */   }
/*      */ 
/*      */   
/*      */   public void generate() {
/*   54 */     RegistryWrapper.Impl impl1 = this.registries.getOrThrow(RegistryKeys.ENTITY_TYPE);
/*   55 */     RegistryWrapper.Impl impl2 = this.registries.getOrThrow(RegistryKeys.FROG_VARIANT);
/*   56 */     register(EntityType.ALLAY, LootTable.builder());
/*   57 */     register(EntityType.ARMADILLO, LootTable.builder());
/*   58 */     register(EntityType.ARMOR_STAND, LootTable.builder());
/*   59 */     register(EntityType.AXOLOTL, LootTable.builder());
/*   60 */     register(EntityType.BAT, LootTable.builder());
/*   61 */     register(EntityType.BEE, LootTable.builder());
/*   62 */     register(EntityType.BLAZE, 
/*      */         
/*   64 */         LootTable.builder()
/*   65 */         .pool(LootPool.builder()
/*      */           
/*   67 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/*   69 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BLAZE_ROD).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))))
/*      */ 
/*      */ 
/*      */           
/*   73 */           .conditionally(KilledByPlayerLootCondition.builder())));
/*      */ 
/*      */     
/*   76 */     register(EntityType.BOGGED, 
/*      */         
/*   78 */         LootTable.builder()
/*   79 */         .pool(LootPool.builder()
/*      */           
/*   81 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/*   83 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ARROW).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 2.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F)))))
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*   88 */         .pool(LootPool.builder()
/*      */           
/*   90 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/*   92 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BONE).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 2.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F)))))
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*   97 */         .pool(LootPool.builder()
/*      */           
/*   99 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/*  101 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.TIPPED_ARROW).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F)).withLimit(1)).apply((LootFunction.Builder)SetPotionLootFunction.builder(Potions.POISON)))
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  106 */           .conditionally(KilledByPlayerLootCondition.builder())));
/*      */ 
/*      */     
/*  109 */     register(EntityType.CAT, 
/*      */         
/*  111 */         LootTable.builder()
/*  112 */         .pool(LootPool.builder()
/*      */           
/*  114 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  115 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.STRING).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 2.0F))))));
/*      */ 
/*      */     
/*  118 */     register(EntityType.CAMEL, LootTable.builder());
/*  119 */     register(EntityType.CAVE_SPIDER, 
/*      */         
/*  121 */         LootTable.builder()
/*  122 */         .pool(LootPool.builder()
/*      */           
/*  124 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/*  126 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.STRING).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 2.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F)))))
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  131 */         .pool(LootPool.builder()
/*      */           
/*  133 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/*  135 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SPIDER_EYE).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(-1.0F, 1.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))))
/*      */ 
/*      */ 
/*      */           
/*  139 */           .conditionally(KilledByPlayerLootCondition.builder())));
/*      */ 
/*      */     
/*  142 */     register(EntityType.CHICKEN, 
/*      */         
/*  144 */         LootTable.builder()
/*  145 */         .pool(LootPool.builder()
/*      */           
/*  147 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/*  149 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.FEATHER).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 2.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F)))))
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  154 */         .pool(LootPool.builder()
/*      */           
/*  156 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/*  158 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.CHICKEN).apply((LootFunction.Builder)FurnaceSmeltLootFunction.builder().conditionally((LootCondition.Builder)createSmeltLootCondition())).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  164 */     register(EntityType.COD, 
/*      */         
/*  166 */         LootTable.builder()
/*  167 */         .pool(LootPool.builder()
/*      */           
/*  169 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  170 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.COD).apply((LootFunction.Builder)FurnaceSmeltLootFunction.builder().conditionally((LootCondition.Builder)createSmeltLootCondition()))))
/*      */         
/*  172 */         .pool(LootPool.builder()
/*      */           
/*  174 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  175 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BONE_MEAL))
/*  176 */           .conditionally(RandomChanceLootCondition.builder(0.05F))));
/*      */ 
/*      */     
/*  179 */     register(EntityType.COW, 
/*      */         
/*  181 */         LootTable.builder()
/*  182 */         .pool(LootPool.builder()
/*      */           
/*  184 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/*  186 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LEATHER).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 2.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F)))))
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  191 */         .pool(LootPool.builder()
/*      */           
/*  193 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/*  195 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BEEF).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))).apply((LootFunction.Builder)FurnaceSmeltLootFunction.builder().conditionally((LootCondition.Builder)createSmeltLootCondition())).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  202 */     register(EntityType.CREEPER, 
/*      */         
/*  204 */         LootTable.builder()
/*  205 */         .pool(LootPool.builder()
/*      */           
/*  207 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/*  209 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GUNPOWDER).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 2.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F)))))
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  214 */         .pool(LootPool.builder()
/*      */           
/*  216 */           .with((LootPoolEntry.Builder)TagEntry.expandBuilder(ItemTags.CREEPER_DROP_MUSIC_DISCS))
/*      */ 
/*      */           
/*  219 */           .conditionally(EntityPropertiesLootCondition.builder(LootContext.EntityTarget.ATTACKER, EntityPredicate.Builder.create().type((RegistryEntryLookup)impl1, EntityTypeTags.SKELETONS)))));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  224 */     register(EntityType.DOLPHIN, 
/*      */         
/*  226 */         LootTable.builder()
/*  227 */         .pool(LootPool.builder()
/*      */           
/*  229 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/*  231 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.COD).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))).apply((LootFunction.Builder)FurnaceSmeltLootFunction.builder().conditionally((LootCondition.Builder)createSmeltLootCondition())))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  238 */     register(EntityType.DONKEY, 
/*      */         
/*  240 */         LootTable.builder()
/*  241 */         .pool(LootPool.builder()
/*      */           
/*  243 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/*  245 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LEATHER).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 2.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  251 */     register(EntityType.DROWNED, 
/*      */         
/*  253 */         LootTable.builder()
/*  254 */         .pool(LootPool.builder()
/*      */           
/*  256 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/*  258 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ROTTEN_FLESH).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 2.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F)))))
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  263 */         .pool(LootPool.builder()
/*      */           
/*  265 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  266 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.COPPER_INGOT))
/*  267 */           .conditionally(KilledByPlayerLootCondition.builder())
/*  268 */           .conditionally(RandomChanceWithEnchantedBonusLootCondition.builder(this.registries, 0.11F, 0.02F))));
/*      */ 
/*      */     
/*  271 */     register(EntityType.ELDER_GUARDIAN, createElderGuardianTableBuilder());
/*  272 */     register(EntityType.ENDER_DRAGON, LootTable.builder());
/*  273 */     register(EntityType.ENDERMAN, 
/*      */         
/*  275 */         LootTable.builder()
/*  276 */         .pool(LootPool.builder()
/*      */           
/*  278 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/*  280 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ENDER_PEARL).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  286 */     register(EntityType.ENDERMITE, LootTable.builder());
/*  287 */     register(EntityType.EVOKER, 
/*      */         
/*  289 */         LootTable.builder()
/*  290 */         .pool(LootPool.builder().rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F)).with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.TOTEM_OF_UNDYING)))
/*  291 */         .pool(LootPool.builder()
/*      */           
/*  293 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/*  295 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.EMERALD).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))))
/*      */ 
/*      */ 
/*      */           
/*  299 */           .conditionally(KilledByPlayerLootCondition.builder())));
/*      */ 
/*      */     
/*  302 */     register(EntityType.BREEZE, 
/*      */         
/*  304 */         LootTable.builder()
/*  305 */         .pool(LootPool.builder()
/*      */           
/*  307 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/*  309 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BREEZE_ROD).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 2.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(1.0F, 2.0F))))
/*      */ 
/*      */ 
/*      */           
/*  313 */           .conditionally(KilledByPlayerLootCondition.builder())));
/*      */ 
/*      */     
/*  316 */     register(EntityType.FOX, LootTable.builder());
/*  317 */     register(EntityType.FROG, LootTable.builder());
/*  318 */     register(EntityType.GHAST, 
/*      */         
/*  320 */         LootTable.builder()
/*  321 */         .pool(LootPool.builder()
/*      */           
/*  323 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/*  325 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GHAST_TEAR).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F)))))
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  330 */         .pool(LootPool.builder()
/*      */           
/*  332 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/*  334 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GUNPOWDER).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 2.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F)))))
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  339 */         .pool(LootPool.builder()
/*      */           
/*  341 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  342 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.MUSIC_DISC_TEARS)).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F)))
/*      */ 
/*      */ 
/*      */           
/*  346 */           .conditionally(DamageSourcePropertiesLootCondition.builder(DamageSourcePredicate.Builder.create().tag(TagPredicate.expected(DamageTypeTags.IS_PROJECTILE)).directEntity(EntityPredicate.Builder.create().type((RegistryEntryLookup)impl1, EntityType.FIREBALL))))
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  351 */           .conditionally(KilledByPlayerLootCondition.builder())));
/*      */ 
/*      */     
/*  354 */     register(EntityType.HAPPY_GHAST, LootTable.builder());
/*  355 */     register(EntityType.GIANT, LootTable.builder());
/*  356 */     register(EntityType.GLOW_SQUID, 
/*      */         
/*  358 */         LootTable.builder()
/*  359 */         .pool(LootPool.builder()
/*      */           
/*  361 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/*  363 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GLOW_INK_SAC).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  369 */     register(EntityType.GOAT, LootTable.builder());
/*  370 */     register(EntityType.GUARDIAN, 
/*      */         
/*  372 */         LootTable.builder()
/*  373 */         .pool(LootPool.builder()
/*      */           
/*  375 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/*  377 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.PRISMARINE_SHARD).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 2.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F)))))
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  382 */         .pool(LootPool.builder()
/*      */           
/*  384 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/*  386 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.COD).weight(2).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))).apply((LootFunction.Builder)FurnaceSmeltLootFunction.builder().conditionally((LootCondition.Builder)createSmeltLootCondition())))
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  392 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.PRISMARINE_CRYSTALS).weight(2).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))))
/*      */ 
/*      */ 
/*      */           
/*  396 */           .with((LootPoolEntry.Builder)EmptyEntry.builder()))
/*      */         
/*  398 */         .pool(LootPool.builder()
/*      */           
/*  400 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  401 */           .with((LootPoolEntry.Builder)LootTableEntry.builder(LootTables.FISHING_FISH_GAMEPLAY).apply((LootFunction.Builder)FurnaceSmeltLootFunction.builder().conditionally((LootCondition.Builder)createSmeltLootCondition())))
/*  402 */           .conditionally(KilledByPlayerLootCondition.builder())
/*  403 */           .conditionally(RandomChanceWithEnchantedBonusLootCondition.builder(this.registries, 0.025F, 0.01F))));
/*      */ 
/*      */     
/*  406 */     register(EntityType.HORSE, 
/*      */         
/*  408 */         LootTable.builder()
/*  409 */         .pool(LootPool.builder()
/*      */           
/*  411 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/*  413 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LEATHER).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 2.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  419 */     register(EntityType.HUSK, 
/*      */         
/*  421 */         LootTable.builder()
/*  422 */         .pool(LootPool.builder()
/*      */           
/*  424 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/*  426 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ROTTEN_FLESH).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 2.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F)))))
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  431 */         .pool(LootPool.builder()
/*      */           
/*  433 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  434 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_INGOT))
/*  435 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.CARROT))
/*  436 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.POTATO).apply((LootFunction.Builder)FurnaceSmeltLootFunction.builder().conditionally((LootCondition.Builder)createSmeltLootCondition())))
/*  437 */           .conditionally(KilledByPlayerLootCondition.builder())
/*  438 */           .conditionally(RandomChanceWithEnchantedBonusLootCondition.builder(this.registries, 0.025F, 0.01F))));
/*      */ 
/*      */     
/*  441 */     register(EntityType.RAVAGER, 
/*      */         
/*  443 */         LootTable.builder()
/*  444 */         .pool(LootPool.builder()
/*      */           
/*  446 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  447 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SADDLE).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))))));
/*      */ 
/*      */     
/*  450 */     register(EntityType.ILLUSIONER, LootTable.builder());
/*  451 */     register(EntityType.IRON_GOLEM, 
/*      */         
/*  453 */         LootTable.builder()
/*  454 */         .pool(LootPool.builder()
/*      */           
/*  456 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  457 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.POPPY).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 2.0F)))))
/*      */         
/*  459 */         .pool(LootPool.builder()
/*      */           
/*  461 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  462 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_INGOT).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(3.0F, 5.0F))))));
/*      */ 
/*      */     
/*  465 */     register(EntityType.LLAMA, 
/*      */         
/*  467 */         LootTable.builder()
/*  468 */         .pool(LootPool.builder()
/*      */           
/*  470 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/*  472 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LEATHER).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 2.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  478 */     register(EntityType.MAGMA_CUBE, 
/*      */         
/*  480 */         LootTable.builder()
/*  481 */         .pool(LootPool.builder()
/*      */           
/*  483 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  484 */           .with(((LeafEntry.Builder)ItemEntry.builder((ItemConvertible)Items.MAGMA_CREAM).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(-2.0F, 1.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F)))
/*      */ 
/*      */ 
/*      */             
/*  488 */             .conditionally(killedByFrog((RegistryEntryLookup)impl1).invert()))
/*      */ 
/*      */             
/*  491 */             .conditionally(EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().typeSpecific((EntitySubPredicate)SlimePredicate.of(NumberRange.IntRange.atLeast(2))))))
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  496 */           .with(ItemEntry.builder((ItemConvertible)Items.PEARLESCENT_FROGLIGHT).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))).conditionally(killedByFrog((RegistryEntryLookup)impl1, (RegistryEntryLookup)impl2, FrogVariants.WARM)))
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  501 */           .with(ItemEntry.builder((ItemConvertible)Items.VERDANT_FROGLIGHT).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))).conditionally(killedByFrog((RegistryEntryLookup)impl1, (RegistryEntryLookup)impl2, FrogVariants.COLD)))
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  506 */           .with(ItemEntry.builder((ItemConvertible)Items.OCHRE_FROGLIGHT).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))).conditionally(killedByFrog((RegistryEntryLookup)impl1, (RegistryEntryLookup)impl2, FrogVariants.TEMPERATE)))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  512 */     register(EntityType.MULE, 
/*      */         
/*  514 */         LootTable.builder()
/*  515 */         .pool(LootPool.builder()
/*      */           
/*  517 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/*  519 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LEATHER).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 2.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  525 */     register(EntityType.MOOSHROOM, 
/*      */         
/*  527 */         LootTable.builder()
/*  528 */         .pool(LootPool.builder()
/*      */           
/*  530 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/*  532 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LEATHER).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 2.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F)))))
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  537 */         .pool(LootPool.builder()
/*      */           
/*  539 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/*  541 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BEEF).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))).apply((LootFunction.Builder)FurnaceSmeltLootFunction.builder().conditionally((LootCondition.Builder)createSmeltLootCondition())).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  548 */     register(EntityType.OCELOT, LootTable.builder());
/*  549 */     register(EntityType.PANDA, 
/*      */         
/*  551 */         LootTable.builder()
/*  552 */         .pool(LootPool.builder()
/*      */           
/*  554 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  555 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.BAMBOO).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))))));
/*      */ 
/*      */     
/*  558 */     register(EntityType.PARROT, 
/*      */         
/*  560 */         LootTable.builder()
/*  561 */         .pool(LootPool.builder()
/*      */           
/*  563 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/*  565 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.FEATHER).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 2.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  571 */     register(EntityType.PHANTOM, 
/*      */         
/*  573 */         LootTable.builder()
/*  574 */         .pool(LootPool.builder()
/*      */           
/*  576 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/*  578 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.PHANTOM_MEMBRANE).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))))
/*      */ 
/*      */ 
/*      */           
/*  582 */           .conditionally(KilledByPlayerLootCondition.builder())));
/*      */ 
/*      */     
/*  585 */     register(EntityType.PIG, 
/*      */         
/*  587 */         LootTable.builder()
/*  588 */         .pool(LootPool.builder()
/*      */           
/*  590 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/*  592 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.PORKCHOP).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))).apply((LootFunction.Builder)FurnaceSmeltLootFunction.builder().conditionally((LootCondition.Builder)createSmeltLootCondition())).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  599 */     register(EntityType.PILLAGER, 
/*      */         
/*  601 */         LootTable.builder()
/*  602 */         .pool(LootPool.builder()
/*      */           
/*  604 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/*  606 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.OMINOUS_BOTTLE).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))).apply((LootFunction.Builder)SetOminousBottleAmplifierLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 4.0F))))
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  611 */           .conditionally(EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().typeSpecific((EntitySubPredicate)RaiderPredicate.CAPTAIN_WITHOUT_RAID)))));
/*      */ 
/*      */ 
/*      */     
/*  615 */     register(EntityType.PLAYER, LootTable.builder());
/*  616 */     register(EntityType.POLAR_BEAR, 
/*      */         
/*  618 */         LootTable.builder()
/*  619 */         .pool(LootPool.builder()
/*      */           
/*  621 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/*  623 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.COD).apply((LootFunction.Builder)FurnaceSmeltLootFunction.builder().conditionally((LootCondition.Builder)createSmeltLootCondition())).weight(3).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 2.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))))
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  630 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SALMON).apply((LootFunction.Builder)FurnaceSmeltLootFunction.builder().conditionally((LootCondition.Builder)createSmeltLootCondition())).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 2.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  637 */     register(EntityType.PUFFERFISH, 
/*      */         
/*  639 */         LootTable.builder()
/*  640 */         .pool(LootPool.builder()
/*      */           
/*  642 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  643 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.PUFFERFISH).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F)))))
/*      */         
/*  645 */         .pool(LootPool.builder()
/*      */           
/*  647 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  648 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BONE_MEAL))
/*  649 */           .conditionally(RandomChanceLootCondition.builder(0.05F))));
/*      */ 
/*      */     
/*  652 */     register(EntityType.RABBIT, 
/*      */         
/*  654 */         LootTable.builder()
/*  655 */         .pool(LootPool.builder()
/*      */           
/*  657 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/*  659 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.RABBIT_HIDE).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F)))))
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  664 */         .pool(LootPool.builder()
/*      */           
/*  666 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/*  668 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.RABBIT).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))).apply((LootFunction.Builder)FurnaceSmeltLootFunction.builder().conditionally((LootCondition.Builder)createSmeltLootCondition())).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F)))))
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  674 */         .pool(LootPool.builder()
/*      */           
/*  676 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  677 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.RABBIT_FOOT))
/*  678 */           .conditionally(KilledByPlayerLootCondition.builder())
/*  679 */           .conditionally(RandomChanceWithEnchantedBonusLootCondition.builder(this.registries, 0.1F, 0.03F))));
/*      */ 
/*      */     
/*  682 */     register(EntityType.SALMON, 
/*      */         
/*  684 */         LootTable.builder()
/*  685 */         .pool(LootPool.builder()
/*      */           
/*  687 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  688 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SALMON).apply((LootFunction.Builder)FurnaceSmeltLootFunction.builder().conditionally((LootCondition.Builder)createSmeltLootCondition()))))
/*      */         
/*  690 */         .pool(LootPool.builder()
/*      */           
/*  692 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  693 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BONE_MEAL))
/*  694 */           .conditionally(RandomChanceLootCondition.builder(0.05F))));
/*      */ 
/*      */     
/*  697 */     register(EntityType.SHEEP, 
/*      */         
/*  699 */         LootTable.builder()
/*  700 */         .pool(LootPool.builder()
/*      */           
/*  702 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/*  704 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.MUTTON).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 2.0F))).apply((LootFunction.Builder)FurnaceSmeltLootFunction.builder().conditionally((LootCondition.Builder)createSmeltLootCondition())).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F)))))
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  710 */         .pool(createForSheep(LootTables.SHEEP_DROPS_FROM_DYE_COLOR)));
/*      */     
/*  712 */     LootTableData.WOOL_FROM_DYE_COLOR.forEach((color, wool) -> register(EntityType.SHEEP, (RegistryKey)LootTables.SHEEP_DROPS_FROM_DYE_COLOR.get(color), LootTable.builder().pool(LootPool.builder().with((LootPoolEntry.Builder)ItemEntry.builder(wool)))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  720 */     register(EntityType.SHULKER, 
/*      */         
/*  722 */         LootTable.builder()
/*  723 */         .pool(LootPool.builder()
/*      */           
/*  725 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  726 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SHULKER_SHELL))
/*  727 */           .conditionally(RandomChanceWithEnchantedBonusLootCondition.builder(this.registries, 0.5F, 0.0625F))));
/*      */ 
/*      */     
/*  730 */     register(EntityType.SILVERFISH, LootTable.builder());
/*  731 */     register(EntityType.SKELETON, 
/*      */         
/*  733 */         LootTable.builder()
/*  734 */         .pool(LootPool.builder()
/*      */           
/*  736 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/*  738 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ARROW).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 2.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F)))))
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  743 */         .pool(LootPool.builder()
/*      */           
/*  745 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/*  747 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BONE).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 2.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  753 */     register(EntityType.SKELETON_HORSE, 
/*      */         
/*  755 */         LootTable.builder()
/*  756 */         .pool(LootPool.builder()
/*      */           
/*  758 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/*  760 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BONE).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 2.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  766 */     register(EntityType.SLIME, 
/*      */         
/*  768 */         LootTable.builder()
/*  769 */         .pool(LootPool.builder()
/*      */           
/*  771 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/*  773 */           .with(ItemEntry.builder((ItemConvertible)Items.SLIME_BALL).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 2.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))).conditionally(killedByFrog((RegistryEntryLookup)impl1).invert()))
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  779 */           .with(ItemEntry.builder((ItemConvertible)Items.SLIME_BALL).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))).conditionally(killedByFrog((RegistryEntryLookup)impl1)))
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  785 */           .conditionally(EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().typeSpecific((EntitySubPredicate)SlimePredicate.of(NumberRange.IntRange.exactly(1)))))));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  790 */     register(EntityType.SNIFFER, LootTable.builder());
/*  791 */     register(EntityType.SNOW_GOLEM, 
/*      */         
/*  793 */         LootTable.builder()
/*  794 */         .pool(LootPool.builder()
/*      */           
/*  796 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  797 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SNOWBALL).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 15.0F))))));
/*      */ 
/*      */     
/*  800 */     register(EntityType.SPIDER, 
/*      */         
/*  802 */         LootTable.builder()
/*  803 */         .pool(LootPool.builder()
/*      */           
/*  805 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/*  807 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.STRING).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 2.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F)))))
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  812 */         .pool(LootPool.builder()
/*      */           
/*  814 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/*  816 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SPIDER_EYE).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(-1.0F, 1.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))))
/*      */ 
/*      */ 
/*      */           
/*  820 */           .conditionally(KilledByPlayerLootCondition.builder())));
/*      */ 
/*      */     
/*  823 */     register(EntityType.SQUID, 
/*      */         
/*  825 */         LootTable.builder()
/*  826 */         .pool(LootPool.builder()
/*      */           
/*  828 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/*  830 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.INK_SAC).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  836 */     register(EntityType.STRAY, 
/*      */         
/*  838 */         LootTable.builder()
/*  839 */         .pool(LootPool.builder()
/*      */           
/*  841 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/*  843 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ARROW).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 2.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F)))))
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  848 */         .pool(LootPool.builder()
/*      */           
/*  850 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/*  852 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BONE).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 2.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F)))))
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  857 */         .pool(LootPool.builder()
/*      */           
/*  859 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/*  861 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.TIPPED_ARROW).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F)).withLimit(1)).apply((LootFunction.Builder)SetPotionLootFunction.builder(Potions.SLOWNESS)))
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  866 */           .conditionally(KilledByPlayerLootCondition.builder())));
/*      */ 
/*      */     
/*  869 */     register(EntityType.STRIDER, 
/*      */         
/*  871 */         LootTable.builder()
/*  872 */         .pool(LootPool.builder()
/*      */           
/*  874 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/*  876 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.STRING).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 5.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  882 */     register(EntityType.TADPOLE, LootTable.builder());
/*  883 */     register(EntityType.TRADER_LLAMA, 
/*      */         
/*  885 */         LootTable.builder()
/*  886 */         .pool(LootPool.builder()
/*      */           
/*  888 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/*  890 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LEATHER).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 2.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  896 */     register(EntityType.TROPICAL_FISH, 
/*      */         
/*  898 */         LootTable.builder()
/*  899 */         .pool(LootPool.builder()
/*      */           
/*  901 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  902 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.TROPICAL_FISH).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)ConstantLootNumberProvider.create(1.0F)))))
/*      */         
/*  904 */         .pool(LootPool.builder()
/*      */           
/*  906 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  907 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BONE_MEAL))
/*  908 */           .conditionally(RandomChanceLootCondition.builder(0.05F))));
/*      */ 
/*      */     
/*  911 */     register(EntityType.TURTLE, 
/*      */         
/*  913 */         LootTable.builder()
/*  914 */         .pool(LootPool.builder()
/*      */           
/*  916 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/*  918 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.SEAGRASS).weight(3).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 2.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F)))))
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  924 */         .pool(LootPool.builder()
/*      */           
/*  926 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*  927 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BOWL))
/*      */           
/*  929 */           .conditionally(DamageSourcePropertiesLootCondition.builder(DamageSourcePredicate.Builder.create().tag(TagPredicate.expected(DamageTypeTags.IS_LIGHTNING))))));
/*      */ 
/*      */ 
/*      */     
/*  933 */     register(EntityType.VEX, LootTable.builder());
/*  934 */     register(EntityType.VILLAGER, LootTable.builder());
/*  935 */     register(EntityType.WARDEN, 
/*  936 */         LootTable.builder().pool(LootPool.builder().rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F)).with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SCULK_CATALYST))));
/*      */     
/*  938 */     register(EntityType.WANDERING_TRADER, LootTable.builder());
/*  939 */     register(EntityType.VINDICATOR, 
/*      */         
/*  941 */         LootTable.builder()
/*  942 */         .pool(LootPool.builder()
/*      */           
/*  944 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/*  946 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.EMERALD).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))))
/*      */ 
/*      */ 
/*      */           
/*  950 */           .conditionally(KilledByPlayerLootCondition.builder())));
/*      */ 
/*      */     
/*  953 */     register(EntityType.WITCH, 
/*      */         
/*  955 */         LootTable.builder()
/*  956 */         .pool(LootPool.builder()
/*      */           
/*  958 */           .rolls((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))
/*      */           
/*  960 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GLOWSTONE_DUST).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 2.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))))
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  965 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SUGAR).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 2.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))))
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  970 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.SPIDER_EYE).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 2.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))))
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  975 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GLASS_BOTTLE).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 2.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))))
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  980 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GUNPOWDER).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 2.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))))
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  985 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.STICK).weight(2).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 2.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F)))))
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  991 */         .pool(LootPool.builder()
/*      */           
/*  993 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/*  995 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.REDSTONE).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(4.0F, 8.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1001 */     register(EntityType.WITHER, LootTable.builder());
/* 1002 */     register(EntityType.WITHER_SKELETON, 
/*      */         
/* 1004 */         LootTable.builder()
/* 1005 */         .pool(LootPool.builder()
/*      */           
/* 1007 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/* 1009 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.COAL).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(-1.0F, 1.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F)))))
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1014 */         .pool(LootPool.builder()
/*      */           
/* 1016 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/* 1018 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.BONE).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 2.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F)))))
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1023 */         .pool(LootPool.builder()
/*      */           
/* 1025 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 1026 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.WITHER_SKELETON_SKULL))
/* 1027 */           .conditionally(KilledByPlayerLootCondition.builder())
/* 1028 */           .conditionally(RandomChanceWithEnchantedBonusLootCondition.builder(this.registries, 0.025F, 0.01F))));
/*      */ 
/*      */     
/* 1031 */     register(EntityType.WOLF, LootTable.builder());
/* 1032 */     register(EntityType.ZOGLIN, 
/*      */         
/* 1034 */         LootTable.builder()
/* 1035 */         .pool(LootPool.builder()
/*      */           
/* 1037 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/* 1039 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ROTTEN_FLESH).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(1.0F, 3.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1045 */     register(EntityType.CREAKING, LootTable.builder());
/* 1046 */     register(EntityType.ZOMBIE, 
/*      */         
/* 1048 */         LootTable.builder()
/* 1049 */         .pool(LootPool.builder()
/*      */           
/* 1051 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/* 1053 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ROTTEN_FLESH).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 2.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F)))))
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1058 */         .pool(LootPool.builder()
/*      */           
/* 1060 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 1061 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_INGOT))
/* 1062 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.CARROT))
/* 1063 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.POTATO).apply((LootFunction.Builder)FurnaceSmeltLootFunction.builder().conditionally((LootCondition.Builder)createSmeltLootCondition())))
/* 1064 */           .conditionally(KilledByPlayerLootCondition.builder())
/* 1065 */           .conditionally(RandomChanceWithEnchantedBonusLootCondition.builder(this.registries, 0.025F, 0.01F)))
/*      */         
/* 1067 */         .pool(LootPool.builder()
/*      */           
/* 1069 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.MUSIC_DISC_LAVA_CHICKEN))
/* 1070 */           .conditionally(KilledByPlayerLootCondition.builder())
/*      */           
/* 1072 */           .conditionally(EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create()
/*      */ 
/*      */               
/* 1075 */               .flags(EntityFlagsPredicate.Builder.create().isBaby(Boolean.valueOf(true)))
/* 1076 */               .vehicle(EntityPredicate.Builder.create().type((RegistryEntryLookup)impl1, EntityType.CHICKEN))))));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1081 */     register(EntityType.ZOMBIE_HORSE, 
/*      */         
/* 1083 */         LootTable.builder()
/* 1084 */         .pool(LootPool.builder()
/*      */           
/* 1086 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/* 1088 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ROTTEN_FLESH).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 2.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1094 */     register(EntityType.ZOMBIFIED_PIGLIN, 
/*      */         
/* 1096 */         LootTable.builder()
/* 1097 */         .pool(LootPool.builder()
/*      */           
/* 1099 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/* 1101 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ROTTEN_FLESH).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F)))))
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1106 */         .pool(LootPool.builder()
/*      */           
/* 1108 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/* 1110 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLD_NUGGET).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F)))))
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1115 */         .pool(LootPool.builder()
/*      */           
/* 1117 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 1118 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.GOLD_INGOT))
/* 1119 */           .conditionally(KilledByPlayerLootCondition.builder())
/* 1120 */           .conditionally(RandomChanceWithEnchantedBonusLootCondition.builder(this.registries, 0.025F, 0.01F))));
/*      */ 
/*      */     
/* 1123 */     register(EntityType.HOGLIN, 
/*      */         
/* 1125 */         LootTable.builder()
/* 1126 */         .pool(LootPool.builder()
/*      */           
/* 1128 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/* 1130 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.PORKCHOP).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(2.0F, 4.0F))).apply((LootFunction.Builder)FurnaceSmeltLootFunction.builder().conditionally((LootCondition.Builder)createSmeltLootCondition())).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F)))))
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1136 */         .pool(LootPool.builder()
/*      */           
/* 1138 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/* 1140 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.LEATHER).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1146 */     register(EntityType.PIGLIN, LootTable.builder());
/* 1147 */     register(EntityType.PIGLIN_BRUTE, LootTable.builder());
/* 1148 */     register(EntityType.ZOMBIE_VILLAGER, 
/*      */         
/* 1150 */         LootTable.builder()
/* 1151 */         .pool(LootPool.builder()
/*      */           
/* 1153 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */           
/* 1155 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.ROTTEN_FLESH).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 2.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F)))))
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1160 */         .pool(LootPool.builder()
/*      */           
/* 1162 */           .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 1163 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.IRON_INGOT))
/* 1164 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.CARROT))
/* 1165 */           .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.POTATO).apply((LootFunction.Builder)FurnaceSmeltLootFunction.builder().conditionally((LootCondition.Builder)createSmeltLootCondition())))
/* 1166 */           .conditionally(KilledByPlayerLootCondition.builder())
/* 1167 */           .conditionally(RandomChanceWithEnchantedBonusLootCondition.builder(this.registries, 0.025F, 0.01F))));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public LootTable.Builder createElderGuardianTableBuilder() {
/* 1173 */     return LootTable.builder()
/* 1174 */       .pool(LootPool.builder()
/*      */         
/* 1176 */         .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */         
/* 1178 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.PRISMARINE_SHARD).apply((LootFunction.Builder)SetCountLootFunction.builder((LootNumberProvider)UniformLootNumberProvider.create(0.0F, 2.0F))).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F)))))
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1183 */       .pool(LootPool.builder()
/*      */         
/* 1185 */         .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/*      */         
/* 1187 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.COD).weight(3).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))).apply((LootFunction.Builder)FurnaceSmeltLootFunction.builder().conditionally((LootCondition.Builder)createSmeltLootCondition())))
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1193 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.PRISMARINE_CRYSTALS).weight(2).apply((LootFunction.Builder)EnchantedCountIncreaseLootFunction.builder(this.registries, (LootNumberProvider)UniformLootNumberProvider.create(0.0F, 1.0F))))
/*      */ 
/*      */ 
/*      */         
/* 1197 */         .with((LootPoolEntry.Builder)EmptyEntry.builder()))
/*      */       
/* 1199 */       .pool(LootPool.builder()
/*      */         
/* 1201 */         .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 1202 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Blocks.WET_SPONGE))
/* 1203 */         .conditionally(KilledByPlayerLootCondition.builder()))
/*      */       
/* 1205 */       .pool(LootPool.builder()
/*      */         
/* 1207 */         .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 1208 */         .with((LootPoolEntry.Builder)LootTableEntry.builder(LootTables.FISHING_FISH_GAMEPLAY).apply((LootFunction.Builder)FurnaceSmeltLootFunction.builder().conditionally((LootCondition.Builder)createSmeltLootCondition())))
/* 1209 */         .conditionally(KilledByPlayerLootCondition.builder())
/* 1210 */         .conditionally(RandomChanceWithEnchantedBonusLootCondition.builder(this.registries, 0.025F, 0.01F)))
/*      */       
/* 1212 */       .pool(LootPool.builder()
/*      */         
/* 1214 */         .rolls((LootNumberProvider)ConstantLootNumberProvider.create(1.0F))
/* 1215 */         .with((LootPoolEntry.Builder)EmptyEntry.builder().weight(4))
/* 1216 */         .with((LootPoolEntry.Builder)ItemEntry.builder((ItemConvertible)Items.TIDE_ARMOR_TRIM_SMITHING_TEMPLATE).weight(1)));
/*      */   }
/*      */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\loottable\vanilla\VanillaEntityLootTableGenerator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
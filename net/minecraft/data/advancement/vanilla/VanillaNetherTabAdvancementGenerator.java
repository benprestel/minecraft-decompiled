/*     */ package net.minecraft.data.advancement.vanilla;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Consumer;
/*     */ import net.minecraft.advancement.Advancement;
/*     */ import net.minecraft.advancement.AdvancementEntry;
/*     */ import net.minecraft.advancement.AdvancementFrame;
/*     */ import net.minecraft.advancement.AdvancementRequirements;
/*     */ import net.minecraft.advancement.AdvancementRewards;
/*     */ import net.minecraft.advancement.criterion.BrewedPotionCriterion;
/*     */ import net.minecraft.advancement.criterion.ChangedDimensionCriterion;
/*     */ import net.minecraft.advancement.criterion.ConstructBeaconCriterion;
/*     */ import net.minecraft.advancement.criterion.EffectsChangedCriterion;
/*     */ import net.minecraft.advancement.criterion.InventoryChangedCriterion;
/*     */ import net.minecraft.advancement.criterion.ItemCriterion;
/*     */ import net.minecraft.advancement.criterion.ItemDurabilityChangedCriterion;
/*     */ import net.minecraft.advancement.criterion.OnKilledCriterion;
/*     */ import net.minecraft.advancement.criterion.PlayerGeneratesContainerLootCriterion;
/*     */ import net.minecraft.advancement.criterion.PlayerInteractedWithEntityCriterion;
/*     */ import net.minecraft.advancement.criterion.SummonedEntityCriterion;
/*     */ import net.minecraft.advancement.criterion.ThrownItemPickedUpByEntityCriterion;
/*     */ import net.minecraft.advancement.criterion.TickCriterion;
/*     */ import net.minecraft.advancement.criterion.TravelCriterion;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.RespawnAnchorBlock;
/*     */ import net.minecraft.data.advancement.AdvancementTabGenerator;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.effect.StatusEffects;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.loot.LootTables;
/*     */ import net.minecraft.loot.condition.EntityPropertiesLootCondition;
/*     */ import net.minecraft.loot.condition.LootCondition;
/*     */ import net.minecraft.loot.context.LootContext;
/*     */ import net.minecraft.predicate.BlockPredicate;
/*     */ import net.minecraft.predicate.NumberRange;
/*     */ import net.minecraft.predicate.StatePredicate;
/*     */ import net.minecraft.predicate.TagPredicate;
/*     */ import net.minecraft.predicate.entity.DamageSourcePredicate;
/*     */ import net.minecraft.predicate.entity.DistancePredicate;
/*     */ import net.minecraft.predicate.entity.EntityEffectPredicate;
/*     */ import net.minecraft.predicate.entity.EntityEquipmentPredicate;
/*     */ import net.minecraft.predicate.entity.EntityFlagsPredicate;
/*     */ import net.minecraft.predicate.entity.EntityPredicate;
/*     */ import net.minecraft.predicate.entity.LocationPredicate;
/*     */ import net.minecraft.predicate.entity.LootContextPredicate;
/*     */ import net.minecraft.predicate.item.ItemPredicate;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.DamageTypeTags;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.biome.source.MultiNoiseBiomeSourceParameterList;
/*     */ import net.minecraft.world.gen.structure.StructureKeys;
/*     */ 
/*     */ public class VanillaNetherTabAdvancementGenerator implements AdvancementTabGenerator {
/*     */   public void accept(RegistryWrapper.WrapperLookup registries, Consumer<AdvancementEntry> exporter) {
/*  63 */     RegistryWrapper.Impl impl1 = registries.getOrThrow(RegistryKeys.ENTITY_TYPE);
/*  64 */     RegistryWrapper.Impl impl2 = registries.getOrThrow(RegistryKeys.ITEM);
/*  65 */     RegistryWrapper.Impl impl3 = registries.getOrThrow(RegistryKeys.BLOCK);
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
/*  78 */     AdvancementEntry advancementEntry = Advancement.Builder.create().display((ItemConvertible)Blocks.RED_NETHER_BRICKS, (Text)Text.translatable("advancements.nether.root.title"), (Text)Text.translatable("advancements.nether.root.description"), Identifier.ofVanilla("gui/advancements/backgrounds/nether"), AdvancementFrame.TASK, false, false, false).criterion("entered_nether", ChangedDimensionCriterion.Conditions.to(World.NETHER)).build(exporter, "nether/root");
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 101 */     AdvancementEntry advancementEntry2 = Advancement.Builder.create().parent(advancementEntry).display((ItemConvertible)Items.FIRE_CHARGE, (Text)Text.translatable("advancements.nether.return_to_sender.title"), (Text)Text.translatable("advancements.nether.return_to_sender.description"), null, AdvancementFrame.CHALLENGE, true, true, false).rewards(AdvancementRewards.Builder.experience(50)).criterion("killed_ghast", OnKilledCriterion.Conditions.createPlayerKilledEntity(EntityPredicate.Builder.create().type((RegistryEntryLookup)impl1, EntityType.GHAST), DamageSourcePredicate.Builder.create().tag(TagPredicate.expected(DamageTypeTags.IS_PROJECTILE)).directEntity(EntityPredicate.Builder.create().type((RegistryEntryLookup)impl1, EntityType.FIREBALL)))).build(exporter, "nether/return_to_sender");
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
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 120 */     AdvancementEntry advancementEntry3 = Advancement.Builder.create().parent(advancementEntry).display((ItemConvertible)Blocks.NETHER_BRICKS, (Text)Text.translatable("advancements.nether.find_fortress.title"), (Text)Text.translatable("advancements.nether.find_fortress.description"), null, AdvancementFrame.TASK, true, true, false).criterion("fortress", TickCriterion.Conditions.createLocation(LocationPredicate.Builder.createStructure((RegistryEntry)registries.getOrThrow(RegistryKeys.STRUCTURE).getOrThrow(StructureKeys.FORTRESS)))).build(exporter, "nether/find_fortress");
/* 121 */     Advancement.Builder.create()
/* 122 */       .parent(advancementEntry)
/*     */ 
/*     */       
/* 125 */       .display((ItemConvertible)Items.MAP, (Text)Text.translatable("advancements.nether.fast_travel.title"), (Text)Text.translatable("advancements.nether.fast_travel.description"), null, AdvancementFrame.CHALLENGE, true, true, false)
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 133 */       .rewards(AdvancementRewards.Builder.experience(100))
/* 134 */       .criterion("travelled", TravelCriterion.Conditions.netherTravel(DistancePredicate.horizontal(NumberRange.DoubleRange.atLeast(7000.0D))))
/* 135 */       .build(exporter, "nether/fast_travel");
/* 136 */     Advancement.Builder.create()
/* 137 */       .parent(advancementEntry2)
/*     */ 
/*     */       
/* 140 */       .display((ItemConvertible)Items.GHAST_TEAR, (Text)Text.translatable("advancements.nether.uneasy_alliance.title"), (Text)Text.translatable("advancements.nether.uneasy_alliance.description"), null, AdvancementFrame.CHALLENGE, true, true, false)
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 148 */       .rewards(AdvancementRewards.Builder.experience(100))
/*     */ 
/*     */ 
/*     */       
/* 152 */       .criterion("killed_ghast", OnKilledCriterion.Conditions.createPlayerKilledEntity(EntityPredicate.Builder.create().type((RegistryEntryLookup)impl1, EntityType.GHAST).location(LocationPredicate.Builder.createDimension(World.OVERWORLD))))
/*     */ 
/*     */       
/* 155 */       .build(exporter, "nether/uneasy_alliance");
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
/* 169 */     AdvancementEntry advancementEntry4 = Advancement.Builder.create().parent(advancementEntry3).display((ItemConvertible)Blocks.WITHER_SKELETON_SKULL, (Text)Text.translatable("advancements.nether.get_wither_skull.title"), (Text)Text.translatable("advancements.nether.get_wither_skull.description"), null, AdvancementFrame.TASK, true, true, false).criterion("wither_skull", InventoryChangedCriterion.Conditions.items(new ItemConvertible[] { (ItemConvertible)Blocks.WITHER_SKELETON_SKULL })).build(exporter, "nether/get_wither_skull");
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
/* 183 */     AdvancementEntry advancementEntry5 = Advancement.Builder.create().parent(advancementEntry4).display((ItemConvertible)Items.NETHER_STAR, (Text)Text.translatable("advancements.nether.summon_wither.title"), (Text)Text.translatable("advancements.nether.summon_wither.description"), null, AdvancementFrame.TASK, true, true, false).criterion("summoned", SummonedEntityCriterion.Conditions.create(EntityPredicate.Builder.create().type((RegistryEntryLookup)impl1, EntityType.WITHER))).build(exporter, "nether/summon_wither");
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
/* 197 */     AdvancementEntry advancementEntry6 = Advancement.Builder.create().parent(advancementEntry3).display((ItemConvertible)Items.BLAZE_ROD, (Text)Text.translatable("advancements.nether.obtain_blaze_rod.title"), (Text)Text.translatable("advancements.nether.obtain_blaze_rod.description"), null, AdvancementFrame.TASK, true, true, false).criterion("blaze_rod", InventoryChangedCriterion.Conditions.items(new ItemConvertible[] { (ItemConvertible)Items.BLAZE_ROD })).build(exporter, "nether/obtain_blaze_rod");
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
/* 211 */     AdvancementEntry advancementEntry7 = Advancement.Builder.create().parent(advancementEntry5).display((ItemConvertible)Blocks.BEACON, (Text)Text.translatable("advancements.nether.create_beacon.title"), (Text)Text.translatable("advancements.nether.create_beacon.description"), null, AdvancementFrame.TASK, true, true, false).criterion("beacon", ConstructBeaconCriterion.Conditions.level(NumberRange.IntRange.atLeast(1))).build(exporter, "nether/create_beacon");
/* 212 */     Advancement.Builder.create()
/* 213 */       .parent(advancementEntry7)
/*     */ 
/*     */       
/* 216 */       .display((ItemConvertible)Blocks.BEACON, (Text)Text.translatable("advancements.nether.create_full_beacon.title"), (Text)Text.translatable("advancements.nether.create_full_beacon.description"), null, AdvancementFrame.GOAL, true, true, false)
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 224 */       .criterion("beacon", ConstructBeaconCriterion.Conditions.level(NumberRange.IntRange.exactly(4)))
/* 225 */       .build(exporter, "nether/create_full_beacon");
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
/* 239 */     AdvancementEntry advancementEntry8 = Advancement.Builder.create().parent(advancementEntry6).display((ItemConvertible)Items.POTION, (Text)Text.translatable("advancements.nether.brew_potion.title"), (Text)Text.translatable("advancements.nether.brew_potion.description"), null, AdvancementFrame.TASK, true, true, false).criterion("potion", BrewedPotionCriterion.Conditions.any()).build(exporter, "nether/brew_potion");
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 276 */     AdvancementEntry advancementEntry9 = Advancement.Builder.create().parent(advancementEntry8).display((ItemConvertible)Items.MILK_BUCKET, (Text)Text.translatable("advancements.nether.all_potions.title"), (Text)Text.translatable("advancements.nether.all_potions.description"), null, AdvancementFrame.CHALLENGE, true, true, false).rewards(AdvancementRewards.Builder.experience(100)).criterion("all_effects", EffectsChangedCriterion.Conditions.create(EntityEffectPredicate.Builder.create().addEffect(StatusEffects.SPEED).addEffect(StatusEffects.SLOWNESS).addEffect(StatusEffects.STRENGTH).addEffect(StatusEffects.JUMP_BOOST).addEffect(StatusEffects.REGENERATION).addEffect(StatusEffects.FIRE_RESISTANCE).addEffect(StatusEffects.WATER_BREATHING).addEffect(StatusEffects.INVISIBILITY).addEffect(StatusEffects.NIGHT_VISION).addEffect(StatusEffects.WEAKNESS).addEffect(StatusEffects.POISON).addEffect(StatusEffects.SLOW_FALLING).addEffect(StatusEffects.RESISTANCE).addEffect(StatusEffects.OOZING).addEffect(StatusEffects.INFESTED).addEffect(StatusEffects.WIND_CHARGED).addEffect(StatusEffects.WEAVING))).build(exporter, "nether/all_potions");
/* 277 */     Advancement.Builder.create()
/* 278 */       .parent(advancementEntry9)
/*     */ 
/*     */       
/* 281 */       .display((ItemConvertible)Items.BUCKET, (Text)Text.translatable("advancements.nether.all_effects.title"), (Text)Text.translatable("advancements.nether.all_effects.description"), null, AdvancementFrame.CHALLENGE, true, true, true)
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 289 */       .rewards(AdvancementRewards.Builder.experience(1000))
/*     */ 
/*     */ 
/*     */       
/* 293 */       .criterion("all_effects", EffectsChangedCriterion.Conditions.create(EntityEffectPredicate.Builder.create().addEffect(StatusEffects.SPEED).addEffect(StatusEffects.SLOWNESS).addEffect(StatusEffects.STRENGTH).addEffect(StatusEffects.JUMP_BOOST).addEffect(StatusEffects.REGENERATION).addEffect(StatusEffects.FIRE_RESISTANCE).addEffect(StatusEffects.WATER_BREATHING).addEffect(StatusEffects.INVISIBILITY).addEffect(StatusEffects.NIGHT_VISION).addEffect(StatusEffects.WEAKNESS).addEffect(StatusEffects.POISON).addEffect(StatusEffects.WITHER).addEffect(StatusEffects.HASTE).addEffect(StatusEffects.MINING_FATIGUE).addEffect(StatusEffects.LEVITATION).addEffect(StatusEffects.GLOWING).addEffect(StatusEffects.ABSORPTION).addEffect(StatusEffects.HUNGER).addEffect(StatusEffects.NAUSEA).addEffect(StatusEffects.RESISTANCE).addEffect(StatusEffects.SLOW_FALLING).addEffect(StatusEffects.CONDUIT_POWER).addEffect(StatusEffects.DOLPHINS_GRACE).addEffect(StatusEffects.BLINDNESS).addEffect(StatusEffects.BAD_OMEN).addEffect(StatusEffects.HERO_OF_THE_VILLAGE).addEffect(StatusEffects.DARKNESS).addEffect(StatusEffects.OOZING).addEffect(StatusEffects.INFESTED).addEffect(StatusEffects.WIND_CHARGED).addEffect(StatusEffects.WEAVING).addEffect(StatusEffects.TRIAL_OMEN).addEffect(StatusEffects.RAID_OMEN)))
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 329 */       .build(exporter, "nether/all_effects");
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
/* 343 */     AdvancementEntry advancementEntry10 = Advancement.Builder.create().parent(advancementEntry).display((ItemConvertible)Items.ANCIENT_DEBRIS, (Text)Text.translatable("advancements.nether.obtain_ancient_debris.title"), (Text)Text.translatable("advancements.nether.obtain_ancient_debris.description"), null, AdvancementFrame.TASK, true, true, false).criterion("ancient_debris", InventoryChangedCriterion.Conditions.items(new ItemConvertible[] { (ItemConvertible)Items.ANCIENT_DEBRIS })).build(exporter, "nether/obtain_ancient_debris");
/* 344 */     Advancement.Builder.create()
/* 345 */       .parent(advancementEntry10)
/*     */ 
/*     */       
/* 348 */       .display((ItemConvertible)Items.NETHERITE_CHESTPLATE, (Text)Text.translatable("advancements.nether.netherite_armor.title"), (Text)Text.translatable("advancements.nether.netherite_armor.description"), null, AdvancementFrame.CHALLENGE, true, true, false)
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 356 */       .rewards(AdvancementRewards.Builder.experience(100))
/*     */ 
/*     */       
/* 359 */       .criterion("netherite_armor", InventoryChangedCriterion.Conditions.items(new ItemConvertible[] { (ItemConvertible)Items.NETHERITE_HELMET, (ItemConvertible)Items.NETHERITE_CHESTPLATE, (ItemConvertible)Items.NETHERITE_LEGGINGS, (ItemConvertible)Items.NETHERITE_BOOTS
/*     */           
/* 361 */           })).build(exporter, "nether/netherite_armor");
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
/* 375 */     AdvancementEntry advancementEntry11 = Advancement.Builder.create().parent(advancementEntry).display((ItemConvertible)Items.CRYING_OBSIDIAN, (Text)Text.translatable("advancements.nether.obtain_crying_obsidian.title"), (Text)Text.translatable("advancements.nether.obtain_crying_obsidian.description"), null, AdvancementFrame.TASK, true, true, false).criterion("crying_obsidian", InventoryChangedCriterion.Conditions.items(new ItemConvertible[] { (ItemConvertible)Items.CRYING_OBSIDIAN })).build(exporter, "nether/obtain_crying_obsidian");
/* 376 */     Advancement.Builder.create()
/* 377 */       .parent(advancementEntry11)
/*     */ 
/*     */       
/* 380 */       .display((ItemConvertible)Items.RESPAWN_ANCHOR, (Text)Text.translatable("advancements.nether.charge_respawn_anchor.title"), (Text)Text.translatable("advancements.nether.charge_respawn_anchor.description"), null, AdvancementFrame.TASK, true, true, false)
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
/* 391 */       .criterion("charge_respawn_anchor", ItemCriterion.Conditions.createItemUsedOnBlock(LocationPredicate.Builder.create().block(BlockPredicate.Builder.create().blocks((RegistryEntryLookup)impl3, new Block[] { Blocks.RESPAWN_ANCHOR }).state(StatePredicate.Builder.create().exactMatch((Property)RespawnAnchorBlock.CHARGES, 4))), ItemPredicate.Builder.create().items((RegistryEntryLookup)impl2, new ItemConvertible[] { (ItemConvertible)Blocks.GLOWSTONE
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 400 */             }))).build(exporter, "nether/charge_respawn_anchor");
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
/* 425 */     AdvancementEntry advancementEntry12 = Advancement.Builder.create().parent(advancementEntry).display((ItemConvertible)Items.WARPED_FUNGUS_ON_A_STICK, (Text)Text.translatable("advancements.nether.ride_strider.title"), (Text)Text.translatable("advancements.nether.ride_strider.description"), null, AdvancementFrame.TASK, true, true, false).criterion("used_warped_fungus_on_a_stick", ItemDurabilityChangedCriterion.Conditions.create(Optional.of(EntityPredicate.contextPredicateFromEntityPredicate(EntityPredicate.Builder.create().vehicle(EntityPredicate.Builder.create().type((RegistryEntryLookup)impl1, EntityType.STRIDER)))), Optional.of(ItemPredicate.Builder.create().items((RegistryEntryLookup)impl2, new ItemConvertible[] { (ItemConvertible)Items.WARPED_FUNGUS_ON_A_STICK }).build()), NumberRange.IntRange.ANY)).build(exporter, "nether/ride_strider");
/* 426 */     Advancement.Builder.create()
/* 427 */       .parent(advancementEntry12)
/*     */ 
/*     */       
/* 430 */       .display((ItemConvertible)Items.WARPED_FUNGUS_ON_A_STICK, (Text)Text.translatable("advancements.nether.ride_strider_in_overworld_lava.title"), (Text)Text.translatable("advancements.nether.ride_strider_in_overworld_lava.description"), null, AdvancementFrame.TASK, true, true, false)
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 440 */       .criterion("ride_entity_distance", TravelCriterion.Conditions.rideEntityInLava(
/* 441 */           EntityPredicate.Builder.create().location(LocationPredicate.Builder.createDimension(World.OVERWORLD)).vehicle(EntityPredicate.Builder.create().type((RegistryEntryLookup)impl1, EntityType.STRIDER)), 
/*     */ 
/*     */           
/* 444 */           DistancePredicate.horizontal(NumberRange.DoubleRange.atLeast(50.0D))))
/*     */ 
/*     */       
/* 447 */       .build(exporter, "nether/ride_strider_in_overworld_lava");
/*     */     
/* 449 */     VanillaAdventureTabAdvancementGenerator.requireListedBiomesVisited(Advancement.Builder.create(), registries, MultiNoiseBiomeSourceParameterList.Preset.NETHER.biomeStream().toList())
/*     */       
/* 451 */       .parent(advancementEntry12)
/*     */ 
/*     */       
/* 454 */       .display((ItemConvertible)Items.NETHERITE_BOOTS, (Text)Text.translatable("advancements.nether.explore_nether.title"), (Text)Text.translatable("advancements.nether.explore_nether.description"), null, AdvancementFrame.CHALLENGE, true, true, false)
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 462 */       .rewards(AdvancementRewards.Builder.experience(500))
/* 463 */       .build(exporter, "nether/explore_nether");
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
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 482 */     AdvancementEntry advancementEntry13 = Advancement.Builder.create().parent(advancementEntry).display((ItemConvertible)Items.POLISHED_BLACKSTONE_BRICKS, (Text)Text.translatable("advancements.nether.find_bastion.title"), (Text)Text.translatable("advancements.nether.find_bastion.description"), null, AdvancementFrame.TASK, true, true, false).criterion("bastion", TickCriterion.Conditions.createLocation(LocationPredicate.Builder.createStructure((RegistryEntry)registries.getOrThrow(RegistryKeys.STRUCTURE).getOrThrow(StructureKeys.BASTION_REMNANT)))).build(exporter, "nether/find_bastion");
/* 483 */     Advancement.Builder.create()
/* 484 */       .parent(advancementEntry13)
/*     */ 
/*     */       
/* 487 */       .display((ItemConvertible)Blocks.CHEST, (Text)Text.translatable("advancements.nether.loot_bastion.title"), (Text)Text.translatable("advancements.nether.loot_bastion.description"), null, AdvancementFrame.TASK, true, true, false)
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 495 */       .criteriaMerger(AdvancementRequirements.CriterionMerger.OR)
/* 496 */       .criterion("loot_bastion_other", PlayerGeneratesContainerLootCriterion.Conditions.create(LootTables.BASTION_OTHER_CHEST))
/* 497 */       .criterion("loot_bastion_treasure", PlayerGeneratesContainerLootCriterion.Conditions.create(LootTables.BASTION_TREASURE_CHEST))
/* 498 */       .criterion("loot_bastion_hoglin_stable", PlayerGeneratesContainerLootCriterion.Conditions.create(LootTables.BASTION_HOGLIN_STABLE_CHEST))
/* 499 */       .criterion("loot_bastion_bridge", PlayerGeneratesContainerLootCriterion.Conditions.create(LootTables.BASTION_BRIDGE_CHEST))
/* 500 */       .build(exporter, "nether/loot_bastion");
/* 501 */     LootContextPredicate lootContextPredicate = LootContextPredicate.create(new LootCondition[] {
/*     */ 
/*     */           
/* 504 */           EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().equipment(EntityEquipmentPredicate.Builder.create().head(ItemPredicate.Builder.create().tag((RegistryEntryLookup)impl2, ItemTags.PIGLIN_SAFE_ARMOR)))).invert().build(), 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 511 */           EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().equipment(EntityEquipmentPredicate.Builder.create().chest(ItemPredicate.Builder.create().tag((RegistryEntryLookup)impl2, ItemTags.PIGLIN_SAFE_ARMOR)))).invert().build(), 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 518 */           EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().equipment(EntityEquipmentPredicate.Builder.create().legs(ItemPredicate.Builder.create().tag((RegistryEntryLookup)impl2, ItemTags.PIGLIN_SAFE_ARMOR)))).invert().build(), 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 525 */           EntityPropertiesLootCondition.builder(LootContext.EntityTarget.THIS, EntityPredicate.Builder.create().equipment(EntityEquipmentPredicate.Builder.create().feet(ItemPredicate.Builder.create().tag((RegistryEntryLookup)impl2, ItemTags.PIGLIN_SAFE_ARMOR)))).invert().build()
/*     */         });
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 531 */     Advancement.Builder.create()
/* 532 */       .parent(advancementEntry)
/* 533 */       .criteriaMerger(AdvancementRequirements.CriterionMerger.OR)
/*     */ 
/*     */       
/* 536 */       .display((ItemConvertible)Items.GOLD_INGOT, (Text)Text.translatable("advancements.nether.distract_piglin.title"), (Text)Text.translatable("advancements.nether.distract_piglin.description"), null, AdvancementFrame.TASK, true, true, false)
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 546 */       .criterion("distract_piglin", ThrownItemPickedUpByEntityCriterion.Conditions.createThrownItemPickedUpByEntity(lootContextPredicate, 
/*     */           
/* 548 */           Optional.of(ItemPredicate.Builder.create().tag((RegistryEntryLookup)impl2, ItemTags.PIGLIN_LOVED).build()), 
/*     */ 
/*     */           
/* 551 */           Optional.of(EntityPredicate.contextPredicateFromEntityPredicate(EntityPredicate.Builder.create().type((RegistryEntryLookup)impl1, EntityType.PIGLIN).flags(EntityFlagsPredicate.Builder.create().isBaby(Boolean.valueOf(false)))))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 558 */       .criterion("distract_piglin_directly", PlayerInteractedWithEntityCriterion.Conditions.create(
/* 559 */           Optional.of(lootContextPredicate), 
/* 560 */           ItemPredicate.Builder.create().items((RegistryEntryLookup)impl2, new ItemConvertible[] { (ItemConvertible)PiglinBrain.BARTERING_ITEM
/*     */ 
/*     */             
/* 563 */             }), Optional.of(EntityPredicate.contextPredicateFromEntityPredicate(EntityPredicate.Builder.create().type((RegistryEntryLookup)impl1, EntityType.PIGLIN).flags(EntityFlagsPredicate.Builder.create().isBaby(Boolean.valueOf(false)))))))
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 568 */       .build(exporter, "nether/distract_piglin");
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\advancement\vanilla\VanillaNetherTabAdvancementGenerator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
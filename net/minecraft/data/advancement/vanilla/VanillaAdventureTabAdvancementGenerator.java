/*      */ package net.minecraft.data.advancement.vanilla;
/*      */ 
/*      */ import com.google.common.collect.Sets;
/*      */ import com.mojang.datafixers.util.Pair;
/*      */ import com.mojang.logging.LogUtils;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Arrays;
/*      */ import java.util.Collection;
/*      */ import java.util.List;
/*      */ import java.util.Map;
/*      */ import java.util.Objects;
/*      */ import java.util.Optional;
/*      */ import java.util.Set;
/*      */ import java.util.function.Consumer;
/*      */ import java.util.function.Predicate;
/*      */ import java.util.stream.Collectors;
/*      */ import java.util.stream.Stream;
/*      */ import net.minecraft.advancement.Advancement;
/*      */ import net.minecraft.advancement.AdvancementCriterion;
/*      */ import net.minecraft.advancement.AdvancementEntry;
/*      */ import net.minecraft.advancement.AdvancementFrame;
/*      */ import net.minecraft.advancement.AdvancementRequirements;
/*      */ import net.minecraft.advancement.AdvancementRewards;
/*      */ import net.minecraft.advancement.criterion.ChanneledLightningCriterion;
/*      */ import net.minecraft.advancement.criterion.FallAfterExplosionCriterion;
/*      */ import net.minecraft.advancement.criterion.InventoryChangedCriterion;
/*      */ import net.minecraft.advancement.criterion.ItemCriterion;
/*      */ import net.minecraft.advancement.criterion.KilledByArrowCriterion;
/*      */ import net.minecraft.advancement.criterion.LightningStrikeCriterion;
/*      */ import net.minecraft.advancement.criterion.OnKilledCriterion;
/*      */ import net.minecraft.advancement.criterion.PlayerGeneratesContainerLootCriterion;
/*      */ import net.minecraft.advancement.criterion.PlayerHurtEntityCriterion;
/*      */ import net.minecraft.advancement.criterion.PlayerInteractedWithEntityCriterion;
/*      */ import net.minecraft.advancement.criterion.RecipeCraftedCriterion;
/*      */ import net.minecraft.advancement.criterion.ShotCrossbowCriterion;
/*      */ import net.minecraft.advancement.criterion.SlideDownBlockCriterion;
/*      */ import net.minecraft.advancement.criterion.SummonedEntityCriterion;
/*      */ import net.minecraft.advancement.criterion.TargetHitCriterion;
/*      */ import net.minecraft.advancement.criterion.TickCriterion;
/*      */ import net.minecraft.advancement.criterion.TravelCriterion;
/*      */ import net.minecraft.advancement.criterion.UsedTotemCriterion;
/*      */ import net.minecraft.advancement.criterion.UsingItemCriterion;
/*      */ import net.minecraft.advancement.criterion.VillagerTradeCriterion;
/*      */ import net.minecraft.block.Block;
/*      */ import net.minecraft.block.Blocks;
/*      */ import net.minecraft.block.BulbBlock;
/*      */ import net.minecraft.block.ComparatorBlock;
/*      */ import net.minecraft.block.CreakingHeartBlock;
/*      */ import net.minecraft.block.VaultBlock;
/*      */ import net.minecraft.block.entity.BannerPattern;
/*      */ import net.minecraft.block.entity.DecoratedPotBlockEntity;
/*      */ import net.minecraft.block.entity.Sherds;
/*      */ import net.minecraft.block.enums.CreakingHeartState;
/*      */ import net.minecraft.data.advancement.AdvancementTabGenerator;
/*      */ import net.minecraft.data.recipe.VanillaRecipeGenerator;
/*      */ import net.minecraft.entity.EntityType;
/*      */ import net.minecraft.entity.SpawnGroup;
/*      */ import net.minecraft.item.Item;
/*      */ import net.minecraft.item.ItemConvertible;
/*      */ import net.minecraft.item.ItemStack;
/*      */ import net.minecraft.item.Items;
/*      */ import net.minecraft.loot.LootTables;
/*      */ import net.minecraft.loot.condition.AllOfLootCondition;
/*      */ import net.minecraft.loot.condition.AnyOfLootCondition;
/*      */ import net.minecraft.loot.condition.BlockStatePropertyLootCondition;
/*      */ import net.minecraft.loot.condition.LocationCheckLootCondition;
/*      */ import net.minecraft.loot.condition.LootCondition;
/*      */ import net.minecraft.predicate.BlockPredicate;
/*      */ import net.minecraft.predicate.DamagePredicate;
/*      */ import net.minecraft.predicate.NumberRange;
/*      */ import net.minecraft.predicate.StatePredicate;
/*      */ import net.minecraft.predicate.TagPredicate;
/*      */ import net.minecraft.predicate.component.ComponentPredicate;
/*      */ import net.minecraft.predicate.component.ComponentPredicateTypes;
/*      */ import net.minecraft.predicate.component.ComponentsPredicate;
/*      */ import net.minecraft.predicate.entity.DamageSourcePredicate;
/*      */ import net.minecraft.predicate.entity.DistancePredicate;
/*      */ import net.minecraft.predicate.entity.EntityEquipmentPredicate;
/*      */ import net.minecraft.predicate.entity.EntityPredicate;
/*      */ import net.minecraft.predicate.entity.EntitySubPredicate;
/*      */ import net.minecraft.predicate.entity.LightningBoltPredicate;
/*      */ import net.minecraft.predicate.entity.LocationPredicate;
/*      */ import net.minecraft.predicate.entity.PlayerPredicate;
/*      */ import net.minecraft.predicate.item.ItemPredicate;
/*      */ import net.minecraft.predicate.item.JukeboxPlayablePredicate;
/*      */ import net.minecraft.registry.Registries;
/*      */ import net.minecraft.registry.RegistryEntryLookup;
/*      */ import net.minecraft.registry.RegistryKey;
/*      */ import net.minecraft.registry.RegistryKeys;
/*      */ import net.minecraft.registry.RegistryWrapper;
/*      */ import net.minecraft.registry.entry.RegistryEntry;
/*      */ import net.minecraft.registry.entry.RegistryEntryList;
/*      */ import net.minecraft.registry.tag.BlockTags;
/*      */ import net.minecraft.registry.tag.DamageTypeTags;
/*      */ import net.minecraft.registry.tag.EntityTypeTags;
/*      */ import net.minecraft.registry.tag.ItemTags;
/*      */ import net.minecraft.registry.tag.TagKey;
/*      */ import net.minecraft.state.property.Properties;
/*      */ import net.minecraft.state.property.Property;
/*      */ import net.minecraft.text.Text;
/*      */ import net.minecraft.util.Identifier;
/*      */ import net.minecraft.util.math.BlockPos;
/*      */ import net.minecraft.util.math.Direction;
/*      */ import net.minecraft.util.math.Vec3i;
/*      */ import net.minecraft.village.raid.Raid;
/*      */ import net.minecraft.world.biome.Biome;
/*      */ import net.minecraft.world.biome.BiomeKeys;
/*      */ import net.minecraft.world.biome.source.MultiNoiseBiomeSourceParameterList;
/*      */ import net.minecraft.world.gen.structure.StructureKeys;
/*      */ import org.slf4j.Logger;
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class VanillaAdventureTabAdvancementGenerator
/*      */   implements AdvancementTabGenerator
/*      */ {
/*      */   private static final Logger LOGGER = LogUtils.getLogger();
/*      */   private static final int OVERWORLD_HEIGHT = 384;
/*      */   private static final int OVERWORLD_MAX_Y = 320;
/*      */   private static final int OVERWORLD_MIN_Y = -64;
/*      */   private static final int OVERWORLD_BEDROCK_LAYER_HEIGHT = 5;
/*      */   private static final Map<SpawnGroup, Set<EntityType<?>>> EXCEPTIONS = Map.of(SpawnGroup.MONSTER, Set.of(EntityType.GIANT, EntityType.ILLUSIONER, EntityType.WARDEN));
/*      */   private static final List<EntityType<?>> MONSTERS = Arrays.asList((EntityType<?>[])new EntityType[] { 
/*      */         EntityType.BLAZE, EntityType.BOGGED, EntityType.BREEZE, EntityType.CAVE_SPIDER, EntityType.CREAKING, EntityType.CREEPER, EntityType.DROWNED, EntityType.ELDER_GUARDIAN, EntityType.ENDER_DRAGON, EntityType.ENDERMAN, 
/*      */         EntityType.ENDERMITE, EntityType.EVOKER, EntityType.GHAST, EntityType.GUARDIAN, EntityType.HOGLIN, EntityType.HUSK, EntityType.MAGMA_CUBE, EntityType.PHANTOM, EntityType.PIGLIN, EntityType.PIGLIN_BRUTE, 
/*      */         EntityType.PILLAGER, EntityType.RAVAGER, EntityType.SHULKER, EntityType.SILVERFISH, EntityType.SKELETON, EntityType.SLIME, EntityType.SPIDER, EntityType.STRAY, EntityType.VEX, EntityType.VINDICATOR, 
/*      */         EntityType.WITCH, EntityType.WITHER_SKELETON, EntityType.WITHER, EntityType.ZOGLIN, EntityType.ZOMBIE_VILLAGER, EntityType.ZOMBIE, EntityType.ZOMBIFIED_PIGLIN });
/*      */   
/*      */   private static AdvancementCriterion<LightningStrikeCriterion.Conditions> createLightningStrike(NumberRange.IntRange range, Optional<EntityPredicate> entity) {
/*  157 */     return LightningStrikeCriterion.Conditions.create(
/*  158 */         Optional.of(EntityPredicate.Builder.create()
/*      */           
/*  160 */           .distance(DistancePredicate.absolute(NumberRange.DoubleRange.atMost(30.0D)))
/*  161 */           .typeSpecific((EntitySubPredicate)LightningBoltPredicate.of(range))
/*  162 */           .build()), entity);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static AdvancementCriterion<UsingItemCriterion.Conditions> createLookingAtEntityUsing(EntityPredicate.Builder lookingAt, ItemPredicate.Builder using) {
/*  169 */     return UsingItemCriterion.Conditions.create(
/*  170 */         EntityPredicate.Builder.create().typeSpecific((EntitySubPredicate)PlayerPredicate.Builder.create().lookingAt(lookingAt).build()), using);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void accept(RegistryWrapper.WrapperLookup registries, Consumer<AdvancementEntry> exporter) {
/*  176 */     RegistryWrapper.Impl impl1 = registries.getOrThrow(RegistryKeys.ENTITY_TYPE);
/*  177 */     RegistryWrapper.Impl impl2 = registries.getOrThrow(RegistryKeys.ITEM);
/*  178 */     RegistryWrapper.Impl impl3 = registries.getOrThrow(RegistryKeys.BLOCK);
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
/*      */ 
/*      */     
/*  193 */     AdvancementEntry advancementEntry = Advancement.Builder.create().display((ItemConvertible)Items.MAP, (Text)Text.translatable("advancements.adventure.root.title"), (Text)Text.translatable("advancements.adventure.root.description"), Identifier.ofVanilla("gui/advancements/backgrounds/adventure"), AdvancementFrame.TASK, false, false, false).criteriaMerger(AdvancementRequirements.CriterionMerger.OR).criterion("killed_something", OnKilledCriterion.Conditions.createPlayerKilledEntity()).criterion("killed_by_something", OnKilledCriterion.Conditions.createEntityKilledPlayer()).build(exporter, "adventure/root");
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
/*      */     
/*  207 */     AdvancementEntry advancementEntry2 = Advancement.Builder.create().parent(advancementEntry).display((ItemConvertible)Blocks.RED_BED, (Text)Text.translatable("advancements.adventure.sleep_in_bed.title"), (Text)Text.translatable("advancements.adventure.sleep_in_bed.description"), null, AdvancementFrame.TASK, true, true, false).criterion("slept_in_bed", TickCriterion.Conditions.createSleptInBed()).build(exporter, "adventure/sleep_in_bed");
/*  208 */     buildAdventuringTime(registries, exporter, advancementEntry2, MultiNoiseBiomeSourceParameterList.Preset.OVERWORLD);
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
/*      */     
/*  222 */     AdvancementEntry advancementEntry3 = Advancement.Builder.create().parent(advancementEntry).display((ItemConvertible)Items.EMERALD, (Text)Text.translatable("advancements.adventure.trade.title"), (Text)Text.translatable("advancements.adventure.trade.description"), null, AdvancementFrame.TASK, true, true, false).criterion("traded", VillagerTradeCriterion.Conditions.any()).build(exporter, "adventure/trade");
/*  223 */     Advancement.Builder.create()
/*  224 */       .parent(advancementEntry3)
/*      */ 
/*      */       
/*  227 */       .display((ItemConvertible)Items.EMERALD, (Text)Text.translatable("advancements.adventure.trade_at_world_height.title"), (Text)Text.translatable("advancements.adventure.trade_at_world_height.description"), null, AdvancementFrame.TASK, true, true, false)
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
/*  238 */       .criterion("trade_at_world_height", VillagerTradeCriterion.Conditions.create(EntityPredicate.Builder.create().location(LocationPredicate.Builder.createY(NumberRange.DoubleRange.atLeast(319.0D)))))
/*      */ 
/*      */       
/*  241 */       .build(exporter, "adventure/trade_at_world_height");
/*      */     
/*  243 */     AdvancementEntry advancementEntry4 = createKillMobAdvancements(advancementEntry, exporter, (RegistryEntryLookup<EntityType<?>>)impl1, validateKillAllMobsTypeList(MONSTERS, (RegistryWrapper<EntityType<?>>)impl1));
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
/*  268 */     AdvancementEntry advancementEntry5 = Advancement.Builder.create().parent(advancementEntry4).display((ItemConvertible)Items.BOW, (Text)Text.translatable("advancements.adventure.shoot_arrow.title"), (Text)Text.translatable("advancements.adventure.shoot_arrow.description"), null, AdvancementFrame.TASK, true, true, false).criterion("shot_arrow", PlayerHurtEntityCriterion.Conditions.create(DamagePredicate.Builder.create().type(DamageSourcePredicate.Builder.create().tag(TagPredicate.expected(DamageTypeTags.IS_PROJECTILE)).directEntity(EntityPredicate.Builder.create().type((RegistryEntryLookup)impl1, EntityTypeTags.ARROWS))))).build(exporter, "adventure/shoot_arrow");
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
/*  292 */     AdvancementEntry advancementEntry6 = Advancement.Builder.create().parent(advancementEntry4).display((ItemConvertible)Items.TRIDENT, (Text)Text.translatable("advancements.adventure.throw_trident.title"), (Text)Text.translatable("advancements.adventure.throw_trident.description"), null, AdvancementFrame.TASK, true, true, false).criterion("shot_trident", PlayerHurtEntityCriterion.Conditions.create(DamagePredicate.Builder.create().type(DamageSourcePredicate.Builder.create().tag(TagPredicate.expected(DamageTypeTags.IS_PROJECTILE)).directEntity(EntityPredicate.Builder.create().type((RegistryEntryLookup)impl1, EntityType.TRIDENT))))).build(exporter, "adventure/throw_trident");
/*  293 */     Advancement.Builder.create()
/*  294 */       .parent(advancementEntry6)
/*      */ 
/*      */       
/*  297 */       .display((ItemConvertible)Items.TRIDENT, (Text)Text.translatable("advancements.adventure.very_very_frightening.title"), (Text)Text.translatable("advancements.adventure.very_very_frightening.description"), null, AdvancementFrame.TASK, true, true, false)
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  305 */       .criterion("struck_villager", ChanneledLightningCriterion.Conditions.create(new EntityPredicate.Builder[] { EntityPredicate.Builder.create().type((RegistryEntryLookup)impl1, EntityType.VILLAGER)
/*  306 */           })).build(exporter, "adventure/very_very_frightening");
/*  307 */     Advancement.Builder.create()
/*  308 */       .parent(advancementEntry3)
/*      */ 
/*      */       
/*  311 */       .display((ItemConvertible)Blocks.CARVED_PUMPKIN, (Text)Text.translatable("advancements.adventure.summon_iron_golem.title"), (Text)Text.translatable("advancements.adventure.summon_iron_golem.description"), null, AdvancementFrame.GOAL, true, true, false)
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  319 */       .criterion("summoned_golem", SummonedEntityCriterion.Conditions.create(EntityPredicate.Builder.create().type((RegistryEntryLookup)impl1, EntityType.IRON_GOLEM)))
/*  320 */       .build(exporter, "adventure/summon_iron_golem");
/*  321 */     Advancement.Builder.create()
/*  322 */       .parent(advancementEntry5)
/*      */ 
/*      */       
/*  325 */       .display((ItemConvertible)Items.ARROW, (Text)Text.translatable("advancements.adventure.sniper_duel.title"), (Text)Text.translatable("advancements.adventure.sniper_duel.description"), null, AdvancementFrame.CHALLENGE, true, true, false)
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  333 */       .rewards(AdvancementRewards.Builder.experience(50))
/*      */ 
/*      */ 
/*      */       
/*  337 */       .criterion("killed_skeleton", OnKilledCriterion.Conditions.createPlayerKilledEntity(EntityPredicate.Builder.create().type((RegistryEntryLookup)impl1, EntityType.SKELETON).distance(DistancePredicate.horizontal(NumberRange.DoubleRange.atLeast(50.0D))), DamageSourcePredicate.Builder.create().tag(TagPredicate.expected(DamageTypeTags.IS_PROJECTILE))))
/*      */ 
/*      */ 
/*      */       
/*  341 */       .build(exporter, "adventure/sniper_duel");
/*  342 */     Advancement.Builder.create()
/*  343 */       .parent(advancementEntry4)
/*      */ 
/*      */       
/*  346 */       .display((ItemConvertible)Items.TOTEM_OF_UNDYING, (Text)Text.translatable("advancements.adventure.totem_of_undying.title"), (Text)Text.translatable("advancements.adventure.totem_of_undying.description"), null, AdvancementFrame.GOAL, true, true, false)
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  354 */       .criterion("used_totem", UsedTotemCriterion.Conditions.create((RegistryEntryLookup)impl2, (ItemConvertible)Items.TOTEM_OF_UNDYING))
/*  355 */       .build(exporter, "adventure/totem_of_undying");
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
/*      */     
/*  369 */     AdvancementEntry advancementEntry7 = Advancement.Builder.create().parent(advancementEntry).display((ItemConvertible)Items.CROSSBOW, (Text)Text.translatable("advancements.adventure.ol_betsy.title"), (Text)Text.translatable("advancements.adventure.ol_betsy.description"), null, AdvancementFrame.TASK, true, true, false).criterion("shot_crossbow", ShotCrossbowCriterion.Conditions.create((RegistryEntryLookup)impl2, (ItemConvertible)Items.CROSSBOW)).build(exporter, "adventure/ol_betsy");
/*  370 */     Advancement.Builder.create()
/*  371 */       .parent(advancementEntry7)
/*      */ 
/*      */       
/*  374 */       .display((ItemConvertible)Items.CROSSBOW, (Text)Text.translatable("advancements.adventure.whos_the_pillager_now.title"), (Text)Text.translatable("advancements.adventure.whos_the_pillager_now.description"), null, AdvancementFrame.TASK, true, true, false)
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  384 */       .criterion("kill_pillager", KilledByArrowCriterion.Conditions.createCrossbow((RegistryEntryLookup)impl2, new EntityPredicate.Builder[] { EntityPredicate.Builder.create().type((RegistryEntryLookup)impl1, EntityType.PILLAGER)
/*      */           
/*  386 */           })).build(exporter, "adventure/whos_the_pillager_now");
/*  387 */     Advancement.Builder.create()
/*  388 */       .parent(advancementEntry7)
/*      */ 
/*      */       
/*  391 */       .display((ItemConvertible)Items.CROSSBOW, (Text)Text.translatable("advancements.adventure.two_birds_one_arrow.title"), (Text)Text.translatable("advancements.adventure.two_birds_one_arrow.description"), null, AdvancementFrame.CHALLENGE, true, true, false)
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  399 */       .rewards(AdvancementRewards.Builder.experience(65))
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  404 */       .criterion("two_birds", KilledByArrowCriterion.Conditions.createCrossbow((RegistryEntryLookup)impl2, new EntityPredicate.Builder[] { EntityPredicate.Builder.create().type((RegistryEntryLookup)impl1, EntityType.PHANTOM), EntityPredicate.Builder.create().type((RegistryEntryLookup)impl1, EntityType.PHANTOM)
/*      */ 
/*      */ 
/*      */           
/*  408 */           })).build(exporter, "adventure/two_birds_one_arrow");
/*  409 */     Advancement.Builder.create()
/*  410 */       .parent(advancementEntry7)
/*      */ 
/*      */       
/*  413 */       .display((ItemConvertible)Items.CROSSBOW, (Text)Text.translatable("advancements.adventure.arbalistic.title"), (Text)Text.translatable("advancements.adventure.arbalistic.description"), null, AdvancementFrame.CHALLENGE, true, true, true)
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  421 */       .rewards(AdvancementRewards.Builder.experience(85))
/*  422 */       .criterion("arbalistic", KilledByArrowCriterion.Conditions.createCrossbow((RegistryEntryLookup)impl2, NumberRange.IntRange.exactly(5)))
/*  423 */       .build(exporter, "adventure/arbalistic");
/*  424 */     RegistryWrapper.Impl<BannerPattern> impl = registries.getOrThrow(RegistryKeys.BANNER_PATTERN);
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  445 */     AdvancementEntry advancementEntry8 = Advancement.Builder.create().parent(advancementEntry).display(Raid.createOminousBanner((RegistryEntryLookup)impl), (Text)Text.translatable("advancements.adventure.voluntary_exile.title"), (Text)Text.translatable("advancements.adventure.voluntary_exile.description"), null, AdvancementFrame.TASK, true, true, true).criterion("voluntary_exile", OnKilledCriterion.Conditions.createPlayerKilledEntity(EntityPredicate.Builder.create().type((RegistryEntryLookup)impl1, EntityTypeTags.RAIDERS).equipment(EntityEquipmentPredicate.ominousBannerOnHead((RegistryEntryLookup)impl2, (RegistryEntryLookup)impl)))).build(exporter, "adventure/voluntary_exile");
/*  446 */     Advancement.Builder.create()
/*  447 */       .parent(advancementEntry8)
/*      */       
/*  449 */       .display(Raid.createOminousBanner((RegistryEntryLookup)impl), (Text)Text.translatable("advancements.adventure.hero_of_the_village.title"), (Text)Text.translatable("advancements.adventure.hero_of_the_village.description"), null, AdvancementFrame.CHALLENGE, true, true, true)
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  458 */       .rewards(AdvancementRewards.Builder.experience(100))
/*  459 */       .criterion("hero_of_the_village", TickCriterion.Conditions.createHeroOfTheVillage())
/*  460 */       .build(exporter, "adventure/hero_of_the_village");
/*  461 */     Advancement.Builder.create()
/*  462 */       .parent(advancementEntry)
/*      */       
/*  464 */       .display((ItemConvertible)Blocks.HONEY_BLOCK.asItem(), (Text)Text.translatable("advancements.adventure.honey_block_slide.title"), (Text)Text.translatable("advancements.adventure.honey_block_slide.description"), null, AdvancementFrame.TASK, true, true, false)
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  473 */       .criterion("honey_block_slide", SlideDownBlockCriterion.Conditions.create(Blocks.HONEY_BLOCK))
/*  474 */       .build(exporter, "adventure/honey_block_slide");
/*  475 */     Advancement.Builder.create()
/*  476 */       .parent(advancementEntry5)
/*      */       
/*  478 */       .display((ItemConvertible)Blocks.TARGET.asItem(), (Text)Text.translatable("advancements.adventure.bullseye.title"), (Text)Text.translatable("advancements.adventure.bullseye.description"), null, AdvancementFrame.CHALLENGE, true, true, false)
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  487 */       .rewards(AdvancementRewards.Builder.experience(50))
/*      */ 
/*      */ 
/*      */       
/*  491 */       .criterion("bullseye", TargetHitCriterion.Conditions.create(NumberRange.IntRange.exactly(15), Optional.of(EntityPredicate.contextPredicateFromEntityPredicate(EntityPredicate.Builder.create().distance(DistancePredicate.horizontal(NumberRange.DoubleRange.atLeast(30.0D)))))))
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  499 */       .build(exporter, "adventure/bullseye");
/*  500 */     Advancement.Builder.create()
/*  501 */       .parent(advancementEntry2)
/*      */ 
/*      */       
/*  504 */       .display((ItemConvertible)Items.LEATHER_BOOTS, (Text)Text.translatable("advancements.adventure.walk_on_powder_snow_with_leather_boots.title"), (Text)Text.translatable("advancements.adventure.walk_on_powder_snow_with_leather_boots.description"), null, AdvancementFrame.TASK, true, true, false)
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  514 */       .criterion("walk_on_powder_snow_with_leather_boots", TickCriterion.Conditions.createLocation((RegistryEntryLookup)impl3, (RegistryEntryLookup)impl2, Blocks.POWDER_SNOW, Items.LEATHER_BOOTS))
/*      */       
/*  516 */       .build(exporter, "adventure/walk_on_powder_snow_with_leather_boots");
/*  517 */     Advancement.Builder.create()
/*  518 */       .parent(advancementEntry)
/*      */ 
/*      */       
/*  521 */       .display((ItemConvertible)Items.LIGHTNING_ROD, (Text)Text.translatable("advancements.adventure.lightning_rod_with_villager_no_fire.title"), (Text)Text.translatable("advancements.adventure.lightning_rod_with_villager_no_fire.description"), null, AdvancementFrame.TASK, true, true, false)
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  531 */       .criterion("lightning_rod_with_villager_no_fire", createLightningStrike(NumberRange.IntRange.exactly(0), Optional.of(EntityPredicate.Builder.create().type((RegistryEntryLookup)impl1, EntityType.VILLAGER).build())))
/*      */       
/*  533 */       .build(exporter, "adventure/lightning_rod_with_villager_no_fire");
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  552 */     AdvancementEntry advancementEntry9 = Advancement.Builder.create().parent(advancementEntry).display((ItemConvertible)Items.SPYGLASS, (Text)Text.translatable("advancements.adventure.spyglass_at_parrot.title"), (Text)Text.translatable("advancements.adventure.spyglass_at_parrot.description"), null, AdvancementFrame.TASK, true, true, false).criterion("spyglass_at_parrot", createLookingAtEntityUsing(EntityPredicate.Builder.create().type((RegistryEntryLookup)impl1, EntityType.PARROT), ItemPredicate.Builder.create().items((RegistryEntryLookup)impl2, new ItemConvertible[] { (ItemConvertible)Items.SPYGLASS }))).build(exporter, "adventure/spyglass_at_parrot");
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  571 */     AdvancementEntry advancementEntry10 = Advancement.Builder.create().parent(advancementEntry9).display((ItemConvertible)Items.SPYGLASS, (Text)Text.translatable("advancements.adventure.spyglass_at_ghast.title"), (Text)Text.translatable("advancements.adventure.spyglass_at_ghast.description"), null, AdvancementFrame.TASK, true, true, false).criterion("spyglass_at_ghast", createLookingAtEntityUsing(EntityPredicate.Builder.create().type((RegistryEntryLookup)impl1, EntityType.GHAST), ItemPredicate.Builder.create().items((RegistryEntryLookup)impl2, new ItemConvertible[] { (ItemConvertible)Items.SPYGLASS }))).build(exporter, "adventure/spyglass_at_ghast");
/*  572 */     Advancement.Builder.create()
/*  573 */       .parent(advancementEntry2)
/*      */ 
/*      */       
/*  576 */       .display((ItemConvertible)Items.JUKEBOX, (Text)Text.translatable("advancements.adventure.play_jukebox_in_meadows.title"), (Text)Text.translatable("advancements.adventure.play_jukebox_in_meadows.description"), null, AdvancementFrame.TASK, true, true, false)
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  584 */       .criterion("play_jukebox_in_meadows", 
/*      */         
/*  586 */         ItemCriterion.Conditions.createItemUsedOnBlock(
/*  587 */           LocationPredicate.Builder.create()
/*  588 */           .biome((RegistryEntryList)RegistryEntryList.of(new RegistryEntry[] { (RegistryEntry)registries.getOrThrow(RegistryKeys.BIOME).getOrThrow(BiomeKeys.MEADOW)
/*  589 */               }, )).block(BlockPredicate.Builder.create().blocks((RegistryEntryLookup)impl3, new Block[] { Blocks.JUKEBOX
/*  590 */               })), ItemPredicate.Builder.create()
/*  591 */           .components(ComponentsPredicate.Builder.create().partial(ComponentPredicateTypes.JUKEBOX_PLAYABLE, (ComponentPredicate)JukeboxPlayablePredicate.empty()).build())))
/*      */ 
/*      */       
/*  594 */       .build(exporter, "adventure/play_jukebox_in_meadows");
/*  595 */     Advancement.Builder.create()
/*  596 */       .parent(advancementEntry10)
/*      */ 
/*      */       
/*  599 */       .display((ItemConvertible)Items.SPYGLASS, (Text)Text.translatable("advancements.adventure.spyglass_at_dragon.title"), (Text)Text.translatable("advancements.adventure.spyglass_at_dragon.description"), null, AdvancementFrame.TASK, true, true, false)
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
/*  610 */       .criterion("spyglass_at_dragon", createLookingAtEntityUsing(EntityPredicate.Builder.create().type((RegistryEntryLookup)impl1, EntityType.ENDER_DRAGON), ItemPredicate.Builder.create().items((RegistryEntryLookup)impl2, new ItemConvertible[] { (ItemConvertible)Items.SPYGLASS
/*      */ 
/*      */             
/*  613 */             }))).build(exporter, "adventure/spyglass_at_dragon");
/*  614 */     Advancement.Builder.create()
/*  615 */       .parent(advancementEntry)
/*      */ 
/*      */       
/*  618 */       .display((ItemConvertible)Items.WATER_BUCKET, (Text)Text.translatable("advancements.adventure.fall_from_world_height.title"), (Text)Text.translatable("advancements.adventure.fall_from_world_height.description"), null, AdvancementFrame.TASK, true, true, false)
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  626 */       .criterion("fall_from_world_height", 
/*      */         
/*  628 */         TravelCriterion.Conditions.fallFromHeight(
/*  629 */           EntityPredicate.Builder.create().location(LocationPredicate.Builder.createY(NumberRange.DoubleRange.atMost(-59.0D))), 
/*  630 */           DistancePredicate.y(NumberRange.DoubleRange.atLeast(379.0D)), 
/*  631 */           LocationPredicate.Builder.createY(NumberRange.DoubleRange.atLeast(319.0D))))
/*      */ 
/*      */       
/*  634 */       .build(exporter, "adventure/fall_from_world_height");
/*  635 */     Advancement.Builder.create()
/*  636 */       .parent(advancementEntry4)
/*      */ 
/*      */       
/*  639 */       .display((ItemConvertible)Blocks.SCULK_CATALYST, (Text)Text.translatable("advancements.adventure.kill_mob_near_sculk_catalyst.title"), (Text)Text.translatable("advancements.adventure.kill_mob_near_sculk_catalyst.description"), null, AdvancementFrame.CHALLENGE, true, true, false)
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  647 */       .criterion("kill_mob_near_sculk_catalyst", OnKilledCriterion.Conditions.createKillMobNearSculkCatalyst())
/*  648 */       .build(exporter, "adventure/kill_mob_near_sculk_catalyst");
/*  649 */     Advancement.Builder.create()
/*  650 */       .parent(advancementEntry)
/*      */ 
/*      */       
/*  653 */       .display((ItemConvertible)Blocks.SCULK_SENSOR, (Text)Text.translatable("advancements.adventure.avoid_vibration.title"), (Text)Text.translatable("advancements.adventure.avoid_vibration.description"), null, AdvancementFrame.TASK, true, true, false)
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  661 */       .criterion("avoid_vibration", TickCriterion.Conditions.createAvoidVibration())
/*  662 */       .build(exporter, "adventure/avoid_vibration");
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
/*  675 */     AdvancementEntry advancementEntry11 = requireSalvagedSherd((RegistryEntryLookup<Item>)impl2, Advancement.Builder.create()).parent(advancementEntry).display((ItemConvertible)Items.BRUSH, (Text)Text.translatable("advancements.adventure.salvage_sherd.title"), (Text)Text.translatable("advancements.adventure.salvage_sherd.description"), null, AdvancementFrame.TASK, true, true, false).build(exporter, "adventure/salvage_sherd");
/*  676 */     Advancement.Builder.create()
/*  677 */       .parent(advancementEntry11)
/*  678 */       .display(
/*      */         
/*  680 */         DecoratedPotBlockEntity.getStackWith(new Sherds(Optional.empty(), Optional.of(Items.HEART_POTTERY_SHERD), Optional.empty(), Optional.of(Items.EXPLORER_POTTERY_SHERD))), 
/*      */         
/*  682 */         (Text)Text.translatable("advancements.adventure.craft_decorated_pot_using_only_sherds.title"), 
/*  683 */         (Text)Text.translatable("advancements.adventure.craft_decorated_pot_using_only_sherds.description"), null, AdvancementFrame.TASK, true, true, false)
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  690 */       .criterion("pot_crafted_using_only_sherds", 
/*      */         
/*  692 */         RecipeCraftedCriterion.Conditions.create(
/*  693 */           RegistryKey.of(RegistryKeys.RECIPE, Identifier.ofVanilla("decorated_pot")), 
/*  694 */           List.of(
/*  695 */             ItemPredicate.Builder.create().tag((RegistryEntryLookup)impl2, ItemTags.DECORATED_POT_SHERDS), 
/*  696 */             ItemPredicate.Builder.create().tag((RegistryEntryLookup)impl2, ItemTags.DECORATED_POT_SHERDS), 
/*  697 */             ItemPredicate.Builder.create().tag((RegistryEntryLookup)impl2, ItemTags.DECORATED_POT_SHERDS), 
/*  698 */             ItemPredicate.Builder.create().tag((RegistryEntryLookup)impl2, ItemTags.DECORATED_POT_SHERDS))))
/*      */ 
/*      */ 
/*      */       
/*  702 */       .build(exporter, "adventure/craft_decorated_pot_using_only_sherds");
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
/*  715 */     AdvancementEntry advancementEntry12 = requireTrimmedArmor(Advancement.Builder.create()).parent(advancementEntry).display(new ItemStack((ItemConvertible)Items.DUNE_ARMOR_TRIM_SMITHING_TEMPLATE), (Text)Text.translatable("advancements.adventure.trim_with_any_armor_pattern.title"), (Text)Text.translatable("advancements.adventure.trim_with_any_armor_pattern.description"), null, AdvancementFrame.TASK, true, true, false).build(exporter, "adventure/trim_with_any_armor_pattern");
/*  716 */     requireAllExclusiveTrimmedArmor(Advancement.Builder.create())
/*  717 */       .parent(advancementEntry12)
/*      */ 
/*      */       
/*  720 */       .display(new ItemStack((ItemConvertible)Items.SILENCE_ARMOR_TRIM_SMITHING_TEMPLATE), (Text)Text.translatable("advancements.adventure.trim_with_all_exclusive_armor_patterns.title"), (Text)Text.translatable("advancements.adventure.trim_with_all_exclusive_armor_patterns.description"), null, AdvancementFrame.CHALLENGE, true, true, false)
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  728 */       .rewards(AdvancementRewards.Builder.experience(150))
/*  729 */       .build(exporter, "adventure/trim_with_all_exclusive_armor_patterns");
/*  730 */     Advancement.Builder.create()
/*  731 */       .parent(advancementEntry)
/*      */ 
/*      */       
/*  734 */       .display((ItemConvertible)Items.CHISELED_BOOKSHELF, (Text)Text.translatable("advancements.adventure.read_power_from_chiseled_bookshelf.title"), (Text)Text.translatable("advancements.adventure.read_power_from_chiseled_bookshelf.description"), null, AdvancementFrame.TASK, true, true, false)
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  742 */       .criteriaMerger(AdvancementRequirements.CriterionMerger.OR)
/*  743 */       .criterion("chiseled_bookshelf", requirePlacedBlockReadByComparator((RegistryEntryLookup<Block>)impl3, Blocks.CHISELED_BOOKSHELF))
/*  744 */       .criterion("comparator", requirePlacedComparatorReadingBlock((RegistryEntryLookup<Block>)impl3, Blocks.CHISELED_BOOKSHELF))
/*  745 */       .build(exporter, "adventure/read_power_of_chiseled_bookshelf");
/*  746 */     Advancement.Builder.create()
/*  747 */       .parent(advancementEntry)
/*      */ 
/*      */       
/*  750 */       .display((ItemConvertible)Items.ARMADILLO_SCUTE, (Text)Text.translatable("advancements.adventure.brush_armadillo.title"), (Text)Text.translatable("advancements.adventure.brush_armadillo.description"), null, AdvancementFrame.TASK, true, true, false)
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  760 */       .criterion("brush_armadillo", PlayerInteractedWithEntityCriterion.Conditions.create(
/*  761 */           ItemPredicate.Builder.create().items((RegistryEntryLookup)impl2, new ItemConvertible[] { (ItemConvertible)Items.BRUSH
/*  762 */             }), Optional.of(EntityPredicate.contextPredicateFromEntityPredicate(EntityPredicate.Builder.create().type((RegistryEntryLookup)impl1, EntityType.ARMADILLO)))))
/*      */ 
/*      */       
/*  765 */       .build(exporter, "adventure/brush_armadillo");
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  784 */     AdvancementEntry advancementEntry13 = Advancement.Builder.create().parent(advancementEntry).display((ItemConvertible)Blocks.CHISELED_TUFF, (Text)Text.translatable("advancements.adventure.minecraft_trials_edition.title"), (Text)Text.translatable("advancements.adventure.minecraft_trials_edition.description"), null, AdvancementFrame.TASK, true, true, false).criterion("minecraft_trials_edition", TickCriterion.Conditions.createLocation(LocationPredicate.Builder.createStructure((RegistryEntry)registries.getOrThrow(RegistryKeys.STRUCTURE).getOrThrow(StructureKeys.TRIAL_CHAMBERS)))).build(exporter, "adventure/minecraft_trials_edition");
/*  785 */     Advancement.Builder.create()
/*  786 */       .parent(advancementEntry13)
/*      */ 
/*      */       
/*  789 */       .display((ItemConvertible)Items.COPPER_BULB, (Text)Text.translatable("advancements.adventure.lighten_up.title"), (Text)Text.translatable("advancements.adventure.lighten_up.description"), null, AdvancementFrame.TASK, true, true, false)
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
/*  800 */       .criterion("lighten_up", ItemCriterion.Conditions.createItemUsedOnBlock(LocationPredicate.Builder.create().block(BlockPredicate.Builder.create().blocks((RegistryEntryLookup)impl3, new Block[] { Blocks.OXIDIZED_COPPER_BULB, Blocks.WEATHERED_COPPER_BULB, Blocks.EXPOSED_COPPER_BULB, Blocks.WAXED_OXIDIZED_COPPER_BULB, Blocks.WAXED_WEATHERED_COPPER_BULB, Blocks.WAXED_EXPOSED_COPPER_BULB }).state(StatePredicate.Builder.create().exactMatch((Property)BulbBlock.LIT, true))), ItemPredicate.Builder.create().items((RegistryEntryLookup)impl2, (ItemConvertible[])VanillaHusbandryTabAdvancementGenerator.AXE_ITEMS)))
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
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  817 */       .build(exporter, "adventure/lighten_up");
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
/*  840 */     AdvancementEntry advancementEntry14 = Advancement.Builder.create().parent(advancementEntry13).display((ItemConvertible)Items.TRIAL_KEY, (Text)Text.translatable("advancements.adventure.under_lock_and_key.title"), (Text)Text.translatable("advancements.adventure.under_lock_and_key.description"), null, AdvancementFrame.TASK, true, true, false).criterion("under_lock_and_key", ItemCriterion.Conditions.createItemUsedOnBlock(LocationPredicate.Builder.create().block(BlockPredicate.Builder.create().blocks((RegistryEntryLookup)impl3, new Block[] { Blocks.VAULT }).state(StatePredicate.Builder.create().exactMatch((Property)VaultBlock.OMINOUS, false))), ItemPredicate.Builder.create().items((RegistryEntryLookup)impl2, new ItemConvertible[] { (ItemConvertible)Items.TRIAL_KEY }))).build(exporter, "adventure/under_lock_and_key");
/*  841 */     Advancement.Builder.create()
/*  842 */       .parent(advancementEntry14)
/*      */ 
/*      */       
/*  845 */       .display((ItemConvertible)Items.OMINOUS_TRIAL_KEY, (Text)Text.translatable("advancements.adventure.revaulting.title"), (Text)Text.translatable("advancements.adventure.revaulting.description"), null, AdvancementFrame.GOAL, true, true, false)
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
/*  856 */       .criterion("revaulting", ItemCriterion.Conditions.createItemUsedOnBlock(LocationPredicate.Builder.create().block(BlockPredicate.Builder.create().blocks((RegistryEntryLookup)impl3, new Block[] { Blocks.VAULT }).state(StatePredicate.Builder.create().exactMatch((Property)VaultBlock.OMINOUS, true))), ItemPredicate.Builder.create().items((RegistryEntryLookup)impl2, new ItemConvertible[] { (ItemConvertible)Items.OMINOUS_TRIAL_KEY
/*      */ 
/*      */ 
/*      */ 
/*      */             
/*  861 */             }))).build(exporter, "adventure/revaulting");
/*  862 */     Advancement.Builder.create()
/*  863 */       .parent(advancementEntry13)
/*      */ 
/*      */       
/*  866 */       .display((ItemConvertible)Items.WIND_CHARGE, (Text)Text.translatable("advancements.adventure.blowback.title"), (Text)Text.translatable("advancements.adventure.blowback.description"), null, AdvancementFrame.CHALLENGE, true, true, false)
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  874 */       .rewards(AdvancementRewards.Builder.experience(40))
/*      */ 
/*      */ 
/*      */       
/*  878 */       .criterion("blowback", OnKilledCriterion.Conditions.createPlayerKilledEntity(EntityPredicate.Builder.create().type((RegistryEntryLookup)impl1, EntityType.BREEZE), DamageSourcePredicate.Builder.create().tag(TagPredicate.expected(DamageTypeTags.IS_PROJECTILE)).directEntity(EntityPredicate.Builder.create().type((RegistryEntryLookup)impl1, EntityType.BREEZE_WIND_CHARGE))))
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  884 */       .build(exporter, "adventure/blowback");
/*  885 */     Advancement.Builder.create()
/*  886 */       .parent(advancementEntry)
/*      */ 
/*      */       
/*  889 */       .display((ItemConvertible)Items.CRAFTER, (Text)Text.translatable("advancements.adventure.crafters_crafting_crafters.title"), (Text)Text.translatable("advancements.adventure.crafters_crafting_crafters.description"), null, AdvancementFrame.TASK, true, true, false)
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  899 */       .criterion("crafter_crafted_crafter", RecipeCraftedCriterion.Conditions.createCrafterRecipeCrafted(RegistryKey.of(RegistryKeys.RECIPE, Identifier.ofVanilla("crafter"))))
/*      */       
/*  901 */       .build(exporter, "adventure/crafters_crafting_crafters");
/*  902 */     Advancement.Builder.create()
/*  903 */       .parent(advancementEntry)
/*      */ 
/*      */       
/*  906 */       .display((ItemConvertible)Items.LODESTONE, (Text)Text.translatable("advancements.adventure.use_lodestone.title"), (Text)Text.translatable("advancements.adventure.use_lodestone.description"), null, AdvancementFrame.TASK, true, true, false)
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
/*  917 */       .criterion("use_lodestone", ItemCriterion.Conditions.createItemUsedOnBlock(LocationPredicate.Builder.create().block(BlockPredicate.Builder.create().blocks((RegistryEntryLookup)impl3, new Block[] { Blocks.LODESTONE })), ItemPredicate.Builder.create().items((RegistryEntryLookup)impl2, new ItemConvertible[] { (ItemConvertible)Items.COMPASS
/*      */ 
/*      */ 
/*      */             
/*  921 */             }))).build(exporter, "adventure/use_lodestone");
/*  922 */     Advancement.Builder.create()
/*  923 */       .parent(advancementEntry13)
/*      */ 
/*      */       
/*  926 */       .display((ItemConvertible)Items.WIND_CHARGE, (Text)Text.translatable("advancements.adventure.who_needs_rockets.title"), (Text)Text.translatable("advancements.adventure.who_needs_rockets.description"), null, AdvancementFrame.TASK, true, true, false)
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
/*  937 */       .criterion("who_needs_rockets", FallAfterExplosionCriterion.Conditions.create(DistancePredicate.y(NumberRange.DoubleRange.atLeast(7.0D)), EntityPredicate.Builder.create().type((RegistryEntryLookup)impl1, EntityType.WIND_CHARGE)))
/*      */ 
/*      */       
/*  940 */       .build(exporter, "adventure/who_needs_rockets");
/*  941 */     Advancement.Builder.create()
/*  942 */       .parent(advancementEntry13)
/*      */ 
/*      */       
/*  945 */       .display((ItemConvertible)Items.MACE, (Text)Text.translatable("advancements.adventure.overoverkill.title"), (Text)Text.translatable("advancements.adventure.overoverkill.description"), null, AdvancementFrame.CHALLENGE, true, true, false)
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  953 */       .rewards(AdvancementRewards.Builder.experience(50))
/*      */ 
/*      */ 
/*      */       
/*  957 */       .criterion("overoverkill", PlayerHurtEntityCriterion.Conditions.create(DamagePredicate.Builder.create().dealt(NumberRange.DoubleRange.atLeast(100.0D)).type(DamageSourcePredicate.Builder.create().tag(TagPredicate.expected(DamageTypeTags.MACE_SMASH)).directEntity(EntityPredicate.Builder.create().type((RegistryEntryLookup)impl1, EntityType.PLAYER).equipment(EntityEquipmentPredicate.Builder.create().mainhand(ItemPredicate.Builder.create().items((RegistryEntryLookup)impl2, new ItemConvertible[] { (ItemConvertible)Items.MACE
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
/*  970 */                     }))))))).build(exporter, "adventure/overoverkill");
/*  971 */     Advancement.Builder.create()
/*  972 */       .parent(advancementEntry)
/*      */ 
/*      */       
/*  975 */       .display((ItemConvertible)Blocks.CREAKING_HEART, (Text)Text.translatable("advancements.adventure.heart_transplanter.title"), (Text)Text.translatable("advancements.adventure.heart_transplanter.description"), null, AdvancementFrame.TASK, true, true, false)
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  983 */       .criteriaMerger(AdvancementRequirements.CriterionMerger.OR)
/*      */ 
/*      */       
/*  986 */       .criterion("place_creaking_heart_dormant", ItemCriterion.Conditions.createPlacedWithState(Blocks.CREAKING_HEART, (Property)Properties.CREAKING_HEART_STATE, (Comparable)CreakingHeartState.DORMANT))
/*      */ 
/*      */ 
/*      */       
/*  990 */       .criterion("place_creaking_heart_awake", ItemCriterion.Conditions.createPlacedWithState(Blocks.CREAKING_HEART, (Property)Properties.CREAKING_HEART_STATE, (Comparable)CreakingHeartState.AWAKE))
/*      */       
/*  992 */       .criterion("place_pale_oak_log", requirePlacedPaleOakLog((RegistryEntryLookup<Block>)impl3, BlockTags.PALE_OAK_LOGS))
/*  993 */       .build(exporter, "adventure/heart_transplanter");
/*      */   }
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
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static AdvancementEntry createKillMobAdvancements(AdvancementEntry parent, Consumer<AdvancementEntry> exporter, RegistryEntryLookup<EntityType<?>> entityTypeRegistry, List<EntityType<?>> entityTypes) {
/* 1012 */     AdvancementEntry advancementEntry = requireListedMobsKilled(Advancement.Builder.create(), entityTypeRegistry, entityTypes).parent(parent).display((ItemConvertible)Items.IRON_SWORD, (Text)Text.translatable("advancements.adventure.kill_a_mob.title"), (Text)Text.translatable("advancements.adventure.kill_a_mob.description"), null, AdvancementFrame.TASK, true, true, false).criteriaMerger(AdvancementRequirements.CriterionMerger.OR).build(exporter, "adventure/kill_a_mob");
/* 1013 */     requireListedMobsKilled(Advancement.Builder.create(), entityTypeRegistry, entityTypes)
/* 1014 */       .parent(advancementEntry)
/*      */ 
/*      */       
/* 1017 */       .display((ItemConvertible)Items.DIAMOND_SWORD, (Text)Text.translatable("advancements.adventure.kill_all_mobs.title"), (Text)Text.translatable("advancements.adventure.kill_all_mobs.description"), null, AdvancementFrame.CHALLENGE, true, true, false)
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1025 */       .rewards(AdvancementRewards.Builder.experience(100))
/* 1026 */       .build(exporter, "adventure/kill_all_mobs");
/* 1027 */     return advancementEntry;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static AdvancementCriterion<ItemCriterion.Conditions> requirePlacedBlockReadByComparator(RegistryEntryLookup<Block> blockRegistry, Block block) {
/* 1035 */     LootCondition.Builder[] builders = (LootCondition.Builder[])ComparatorBlock.FACING.getValues().stream().map(facing -> { StatePredicate.Builder builder = StatePredicate.Builder.create().exactMatch((Property)ComparatorBlock.FACING, (Comparable)facing); BlockPredicate.Builder builder2 = BlockPredicate.Builder.create().blocks(registryEntryLookup, new Block[] { Blocks.COMPARATOR }).state(builder); return LocationCheckLootCondition.builder(LocationPredicate.Builder.create().block(builder2), new BlockPos(facing.getOpposite().getVector())); }).toArray(i -> new LootCondition.Builder[i]);
/* 1036 */     return ItemCriterion.Conditions.createPlacedBlock(new LootCondition.Builder[] { (LootCondition.Builder)BlockStatePropertyLootCondition.builder(block), (LootCondition.Builder)AnyOfLootCondition.builder(builders) });
/*      */   }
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
/*      */ 
/*      */   
/*      */   private static AdvancementCriterion<ItemCriterion.Conditions> requirePlacedComparatorReadingBlock(RegistryEntryLookup<Block> blockRegistry, Block block) {
/* 1053 */     LootCondition.Builder[] builders = (LootCondition.Builder[])ComparatorBlock.FACING.getValues().stream().map(facing -> { StatePredicate.Builder builder = StatePredicate.Builder.create().exactMatch((Property)ComparatorBlock.FACING, (Comparable)facing); BlockStatePropertyLootCondition.Builder builder2 = (new BlockStatePropertyLootCondition.Builder(Blocks.COMPARATOR)).properties(builder); LootCondition.Builder builder3 = LocationCheckLootCondition.builder(LocationPredicate.Builder.create().block(BlockPredicate.Builder.create().blocks(registryEntryLookup, new Block[] { block })), new BlockPos(facing.getVector())); return AllOfLootCondition.builder(new LootCondition.Builder[] { (LootCondition.Builder)builder2, builder3 }); }).toArray(i -> new LootCondition.Builder[i]);
/* 1054 */     return ItemCriterion.Conditions.createPlacedBlock(new LootCondition.Builder[] { (LootCondition.Builder)AnyOfLootCondition.builder(builders) });
/*      */   }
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
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static AdvancementCriterion<ItemCriterion.Conditions> requirePlacedPaleOakLog(RegistryEntryLookup<Block> blockRegistry, TagKey<Block> paleOakLogBlocks) {
/* 1073 */     LootCondition.Builder[] builders = (LootCondition.Builder[])Stream.<Direction>of(Direction.values()).map(direction -> { StatePredicate.Builder builder = StatePredicate.Builder.create().exactMatch((Property)CreakingHeartBlock.AXIS, (Comparable)direction.getAxis()); BlockPredicate.Builder builder2 = BlockPredicate.Builder.create().tag(registryEntryLookup, tagKey).state(builder); Vec3i vec3i = direction.getVector(); LootCondition.Builder builder3 = LocationCheckLootCondition.builder(LocationPredicate.Builder.create().block(builder2)); LootCondition.Builder builder4 = LocationCheckLootCondition.builder(LocationPredicate.Builder.create().block(BlockPredicate.Builder.create().blocks(registryEntryLookup, new Block[] { Blocks.CREAKING_HEART }).state(builder)), new BlockPos(vec3i)); LootCondition.Builder builder5 = LocationCheckLootCondition.builder(LocationPredicate.Builder.create().block(builder2), new BlockPos(vec3i.multiply(2))); return AllOfLootCondition.builder(new LootCondition.Builder[] { builder3, builder4, builder5 }); }).toArray(i -> new LootCondition.Builder[i]);
/* 1074 */     return ItemCriterion.Conditions.createPlacedBlock(new LootCondition.Builder[] { (LootCondition.Builder)AnyOfLootCondition.builder(builders) });
/*      */   }
/*      */   
/*      */   private static Advancement.Builder requireAllExclusiveTrimmedArmor(Advancement.Builder builder) {
/* 1078 */     builder.criteriaMerger(AdvancementRequirements.CriterionMerger.AND);
/*      */     
/* 1080 */     Set<Item> set = Set.of(Items.SPIRE_ARMOR_TRIM_SMITHING_TEMPLATE, Items.SNOUT_ARMOR_TRIM_SMITHING_TEMPLATE, Items.RIB_ARMOR_TRIM_SMITHING_TEMPLATE, Items.WARD_ARMOR_TRIM_SMITHING_TEMPLATE, Items.SILENCE_ARMOR_TRIM_SMITHING_TEMPLATE, Items.VEX_ARMOR_TRIM_SMITHING_TEMPLATE, Items.TIDE_ARMOR_TRIM_SMITHING_TEMPLATE, Items.WAYFINDER_ARMOR_TRIM_SMITHING_TEMPLATE);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1090 */     VanillaRecipeGenerator.streamSmithingTemplates().filter(template -> set.contains(template.template())).forEach(templatex -> builder.criterion("armor_trimmed_" + String.valueOf(templatex.recipeId().getValue()), RecipeCraftedCriterion.Conditions.create(templatex.recipeId())));
/*      */     
/* 1092 */     return builder;
/*      */   }
/*      */   
/*      */   private static Advancement.Builder requireTrimmedArmor(Advancement.Builder builder) {
/* 1096 */     builder.criteriaMerger(AdvancementRequirements.CriterionMerger.OR);
/* 1097 */     VanillaRecipeGenerator.streamSmithingTemplates().map(VanillaRecipeGenerator.SmithingTemplate::recipeId).forEach(template -> builder.criterion("armor_trimmed_" + String.valueOf(template.getValue()), RecipeCraftedCriterion.Conditions.create(template)));
/*      */ 
/*      */     
/* 1100 */     return builder;
/*      */   }
/*      */   
/*      */   private static Advancement.Builder requireSalvagedSherd(RegistryEntryLookup<Item> itemRegistry, Advancement.Builder builder) {
/* 1104 */     List<Pair<String, AdvancementCriterion<PlayerGeneratesContainerLootCriterion.Conditions>>> list = List.of(
/* 1105 */         Pair.of("desert_pyramid", PlayerGeneratesContainerLootCriterion.Conditions.create(LootTables.DESERT_PYRAMID_ARCHAEOLOGY)), 
/* 1106 */         Pair.of("desert_well", PlayerGeneratesContainerLootCriterion.Conditions.create(LootTables.DESERT_WELL_ARCHAEOLOGY)), 
/* 1107 */         Pair.of("ocean_ruin_cold", PlayerGeneratesContainerLootCriterion.Conditions.create(LootTables.OCEAN_RUIN_COLD_ARCHAEOLOGY)), 
/* 1108 */         Pair.of("ocean_ruin_warm", PlayerGeneratesContainerLootCriterion.Conditions.create(LootTables.OCEAN_RUIN_WARM_ARCHAEOLOGY)), 
/* 1109 */         Pair.of("trail_ruins_rare", PlayerGeneratesContainerLootCriterion.Conditions.create(LootTables.TRAIL_RUINS_RARE_ARCHAEOLOGY)), 
/* 1110 */         Pair.of("trail_ruins_common", PlayerGeneratesContainerLootCriterion.Conditions.create(LootTables.TRAIL_RUINS_COMMON_ARCHAEOLOGY)));
/*      */     
/* 1112 */     list.forEach(pair -> builder.criterion((String)pair.getFirst(), (AdvancementCriterion)pair.getSecond()));
/* 1113 */     String string = "has_sherd";
/* 1114 */     builder.criterion("has_sherd", InventoryChangedCriterion.Conditions.items(new ItemPredicate.Builder[] { ItemPredicate.Builder.create().tag(itemRegistry, ItemTags.DECORATED_POT_SHERDS) }));
/* 1115 */     builder.requirements(new AdvancementRequirements(List.of(list.stream().map(Pair::getFirst).toList(), List.of("has_sherd"))));
/* 1116 */     return builder;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected static void buildAdventuringTime(RegistryWrapper.WrapperLookup registries, Consumer<AdvancementEntry> exporter, AdvancementEntry parent, MultiNoiseBiomeSourceParameterList.Preset biomeSourceListPreset) {
/* 1125 */     requireListedBiomesVisited(Advancement.Builder.create(), registries, biomeSourceListPreset.biomeStream().toList())
/* 1126 */       .parent(parent)
/*      */ 
/*      */       
/* 1129 */       .display((ItemConvertible)Items.DIAMOND_BOOTS, (Text)Text.translatable("advancements.adventure.adventuring_time.title"), (Text)Text.translatable("advancements.adventure.adventuring_time.description"), null, AdvancementFrame.CHALLENGE, true, true, false)
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1137 */       .rewards(AdvancementRewards.Builder.experience(500))
/* 1138 */       .build(exporter, "adventure/adventuring_time");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static Advancement.Builder requireListedMobsKilled(Advancement.Builder builder, RegistryEntryLookup<EntityType<?>> entityTypeRegistry, List<EntityType<?>> entityTypes) {
/* 1145 */     entityTypes.forEach(entityType -> builder.criterion(Registries.ENTITY_TYPE.getId(entityType).toString(), OnKilledCriterion.Conditions.createPlayerKilledEntity(EntityPredicate.Builder.create().type(registryEntryLookup, entityType))));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1150 */     return builder;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   protected static Advancement.Builder requireListedBiomesVisited(Advancement.Builder builder, RegistryWrapper.WrapperLookup registries, List<RegistryKey<Biome>> biomes) {
/* 1156 */     RegistryWrapper.Impl impl = registries.getOrThrow(RegistryKeys.BIOME);
/*      */     
/* 1158 */     for (RegistryKey<Biome> registryKey : biomes) {
/* 1159 */       builder.criterion(registryKey.getValue().toString(), TickCriterion.Conditions.createLocation(LocationPredicate.Builder.createBiome((RegistryEntry)impl.getOrThrow(registryKey))));
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1165 */     return builder;
/*      */   }
/*      */   
/*      */   private static List<EntityType<?>> validateKillAllMobsTypeList(List<EntityType<?>> mobTypes, RegistryWrapper<EntityType<?>> entityTypeRegistry) {
/* 1169 */     List<String> list = new ArrayList<>();
/* 1170 */     Set<? extends EntityType<?>> set = Set.copyOf(mobTypes);
/* 1171 */     Set<SpawnGroup> set2 = (Set<SpawnGroup>)set.stream().map(EntityType::getSpawnGroup).collect(Collectors.toSet());
/* 1172 */     Sets.SetView setView1 = Sets.symmetricDifference(EXCEPTIONS.keySet(), set2);
/* 1173 */     if (!setView1.isEmpty())
/*      */     {
/*      */       
/* 1176 */       list.add("Found EntityType with MobCategory only in either expected exceptions or kill_all_mobs advancement: %s".formatted(new Object[] { setView1.stream().map(Object::toString).sorted().collect(Collectors.joining(", ")) }));
/*      */     }
/*      */ 
/*      */     
/* 1180 */     Sets.SetView setView2 = Sets.intersection((Set)EXCEPTIONS
/* 1181 */         .values().stream().flatMap(Collection::stream).collect(Collectors.toSet()), set);
/*      */     
/* 1183 */     if (!setView2.isEmpty())
/*      */     {
/*      */       
/* 1186 */       list.add("Found EntityType in both expected exceptions and kill_all_mobs advancement: %s".formatted(new Object[] { setView2.stream().map(Object::toString).sorted().collect(Collectors.joining(", ")) }));
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1192 */     Objects.requireNonNull(set);
/* 1193 */     Map<SpawnGroup, Set<EntityType<?>>> map = (Map<SpawnGroup, Set<EntityType<?>>>)entityTypeRegistry.streamEntries().map(RegistryEntry.Reference::value).filter(Predicate.not(set::contains)).collect(Collectors.groupingBy(EntityType::getSpawnGroup, Collectors.toSet()));
/* 1194 */     EXCEPTIONS.forEach((group, types) -> {
/*      */           Sets.SetView setView = Sets.difference((Set)map.getOrDefault(group, Set.of()), types);
/*      */ 
/*      */ 
/*      */           
/*      */           if (!setView.isEmpty()) {
/*      */             list.add("Found (new?) EntityType with MobCategory %s which are in neither expected exceptions nor kill_all_mobs advancement: %s".formatted(new Object[] { group, setView.stream().map(Object::toString).sorted().collect(Collectors.joining(", ")) }));
/*      */           }
/*      */         });
/*      */ 
/*      */     
/* 1205 */     if (!list.isEmpty()) {
/* 1206 */       Objects.requireNonNull(LOGGER); list.forEach(LOGGER::error);
/* 1207 */       throw new IllegalStateException("Found inconsistencies with kill_all_mobs advancement");
/*      */     } 
/* 1209 */     return mobTypes;
/*      */   }
/*      */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\data\advancement\vanilla\VanillaAdventureTabAdvancementGenerator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
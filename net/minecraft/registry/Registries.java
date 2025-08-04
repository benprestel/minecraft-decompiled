/*     */ package net.minecraft.registry;
/*     */ 
/*     */ import com.google.common.collect.Maps;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.Lifecycle;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.Map;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.Bootstrap;
/*     */ import net.minecraft.advancement.criterion.Criteria;
/*     */ import net.minecraft.advancement.criterion.Criterion;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockTypes;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.DecoratedPotPattern;
/*     */ import net.minecraft.block.DecoratedPotPatterns;
/*     */ import net.minecraft.block.entity.BlockEntityType;
/*     */ import net.minecraft.command.argument.ArgumentTypes;
/*     */ import net.minecraft.command.argument.serialize.ArgumentSerializer;
/*     */ import net.minecraft.component.ComponentType;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.EnchantmentEffectComponentTypes;
/*     */ import net.minecraft.dialog.DialogActionTypes;
/*     */ import net.minecraft.dialog.DialogBodyTypes;
/*     */ import net.minecraft.dialog.DialogTypes;
/*     */ import net.minecraft.dialog.InputControlTypes;
/*     */ import net.minecraft.dialog.action.DialogAction;
/*     */ import net.minecraft.dialog.body.DialogBody;
/*     */ import net.minecraft.dialog.input.InputControl;
/*     */ import net.minecraft.dialog.type.Dialog;
/*     */ import net.minecraft.enchantment.EnchantmentLevelBasedValue;
/*     */ import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
/*     */ import net.minecraft.enchantment.effect.EnchantmentLocationBasedEffect;
/*     */ import net.minecraft.enchantment.effect.EnchantmentValueEffect;
/*     */ import net.minecraft.enchantment.provider.EnchantmentProvider;
/*     */ import net.minecraft.enchantment.provider.EnchantmentProviderType;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.ai.brain.Activity;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.ai.brain.Schedule;
/*     */ import net.minecraft.entity.ai.brain.sensor.SensorType;
/*     */ import net.minecraft.entity.attribute.EntityAttribute;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.effect.StatusEffect;
/*     */ import net.minecraft.entity.effect.StatusEffects;
/*     */ import net.minecraft.entity.spawn.SpawnCondition;
/*     */ import net.minecraft.entity.spawn.SpawnConditions;
/*     */ import net.minecraft.fluid.Fluid;
/*     */ import net.minecraft.fluid.Fluids;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemGroup;
/*     */ import net.minecraft.item.ItemGroups;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.item.consume.ConsumeEffect;
/*     */ import net.minecraft.item.map.MapDecorationType;
/*     */ import net.minecraft.item.map.MapDecorationTypes;
/*     */ import net.minecraft.loot.condition.LootConditionType;
/*     */ import net.minecraft.loot.condition.LootConditionTypes;
/*     */ import net.minecraft.loot.entry.LootPoolEntryType;
/*     */ import net.minecraft.loot.entry.LootPoolEntryTypes;
/*     */ import net.minecraft.loot.function.LootFunctionType;
/*     */ import net.minecraft.loot.function.LootFunctionTypes;
/*     */ import net.minecraft.loot.provider.nbt.LootNbtProviderType;
/*     */ import net.minecraft.loot.provider.nbt.LootNbtProviderTypes;
/*     */ import net.minecraft.loot.provider.number.LootNumberProviderType;
/*     */ import net.minecraft.loot.provider.number.LootNumberProviderTypes;
/*     */ import net.minecraft.loot.provider.score.LootScoreProviderType;
/*     */ import net.minecraft.loot.provider.score.LootScoreProviderTypes;
/*     */ import net.minecraft.particle.ParticleType;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.potion.Potion;
/*     */ import net.minecraft.potion.Potions;
/*     */ import net.minecraft.predicate.component.ComponentPredicate;
/*     */ import net.minecraft.predicate.component.ComponentPredicateTypes;
/*     */ import net.minecraft.predicate.entity.EntitySubPredicate;
/*     */ import net.minecraft.predicate.entity.EntitySubPredicateTypes;
/*     */ import net.minecraft.recipe.RecipeSerializer;
/*     */ import net.minecraft.recipe.RecipeType;
/*     */ import net.minecraft.recipe.book.RecipeBookCategories;
/*     */ import net.minecraft.recipe.book.RecipeBookCategory;
/*     */ import net.minecraft.recipe.display.RecipeDisplay;
/*     */ import net.minecraft.recipe.display.RecipeDisplayBootstrap;
/*     */ import net.minecraft.recipe.display.SlotDisplay;
/*     */ import net.minecraft.recipe.display.SlotDisplays;
/*     */ import net.minecraft.registry.entry.RegistryEntryInfo;
/*     */ import net.minecraft.scoreboard.number.NumberFormatType;
/*     */ import net.minecraft.scoreboard.number.NumberFormatTypes;
/*     */ import net.minecraft.screen.ScreenHandlerType;
/*     */ import net.minecraft.server.world.ChunkTicketType;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.stat.StatType;
/*     */ import net.minecraft.stat.Stats;
/*     */ import net.minecraft.structure.StructurePieceType;
/*     */ import net.minecraft.structure.pool.StructurePoolElementType;
/*     */ import net.minecraft.structure.pool.alias.StructurePoolAliasBinding;
/*     */ import net.minecraft.structure.pool.alias.StructurePoolAliasBindings;
/*     */ import net.minecraft.structure.processor.StructureProcessorType;
/*     */ import net.minecraft.structure.rule.PosRuleTestType;
/*     */ import net.minecraft.structure.rule.RuleTestType;
/*     */ import net.minecraft.structure.rule.blockentity.RuleBlockEntityModifierType;
/*     */ import net.minecraft.test.BuiltinTestFunctions;
/*     */ import net.minecraft.test.TestContext;
/*     */ import net.minecraft.test.TestEnvironmentDefinition;
/*     */ import net.minecraft.test.TestInstance;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.floatprovider.FloatProviderType;
/*     */ import net.minecraft.util.math.intprovider.IntProviderType;
/*     */ import net.minecraft.village.VillagerProfession;
/*     */ import net.minecraft.village.VillagerType;
/*     */ import net.minecraft.world.biome.source.BiomeSource;
/*     */ import net.minecraft.world.biome.source.BiomeSources;
/*     */ import net.minecraft.world.chunk.ChunkStatus;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import net.minecraft.world.event.PositionSourceType;
/*     */ import net.minecraft.world.gen.blockpredicate.BlockPredicateType;
/*     */ import net.minecraft.world.gen.carver.Carver;
/*     */ import net.minecraft.world.gen.chunk.ChunkGenerator;
/*     */ import net.minecraft.world.gen.chunk.ChunkGenerators;
/*     */ import net.minecraft.world.gen.chunk.placement.StructurePlacementType;
/*     */ import net.minecraft.world.gen.densityfunction.DensityFunction;
/*     */ import net.minecraft.world.gen.densityfunction.DensityFunctionTypes;
/*     */ import net.minecraft.world.gen.feature.Feature;
/*     */ import net.minecraft.world.gen.feature.size.FeatureSizeType;
/*     */ import net.minecraft.world.gen.foliage.FoliagePlacerType;
/*     */ import net.minecraft.world.gen.heightprovider.HeightProviderType;
/*     */ import net.minecraft.world.gen.placementmodifier.PlacementModifierType;
/*     */ import net.minecraft.world.gen.root.RootPlacerType;
/*     */ import net.minecraft.world.gen.stateprovider.BlockStateProviderType;
/*     */ import net.minecraft.world.gen.structure.StructureType;
/*     */ import net.minecraft.world.gen.surfacebuilder.MaterialRules;
/*     */ import net.minecraft.world.gen.treedecorator.TreeDecoratorType;
/*     */ import net.minecraft.world.gen.trunk.TrunkPlacerType;
/*     */ import net.minecraft.world.poi.PointOfInterestType;
/*     */ import net.minecraft.world.poi.PointOfInterestTypes;
/*     */ import org.apache.commons.lang3.Validate;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Registries
/*     */ {
/* 146 */   private static final Logger LOGGER = LogUtils.getLogger(); private static final Map<Identifier, Supplier<?>> DEFAULT_ENTRIES = Maps.newLinkedHashMap(); private static final MutableRegistry<MutableRegistry<?>> ROOT = new SimpleRegistry<>((RegistryKey)RegistryKey.ofRegistry(RegistryKeys.ROOT), Lifecycle.stable()); public static final DefaultedRegistry<GameEvent> GAME_EVENT = create(RegistryKeys.GAME_EVENT, "step", GameEvent::registerAndGetDefault); public static final Registry<SoundEvent> SOUND_EVENT = create(RegistryKeys.SOUND_EVENT, registry -> SoundEvents.ENTITY_ITEM_PICKUP);
/* 147 */   public static final DefaultedRegistry<Fluid> FLUID = createIntrusive(RegistryKeys.FLUID, "empty", registry -> Fluids.EMPTY); public static final Registry<StatusEffect> STATUS_EFFECT = create(RegistryKeys.STATUS_EFFECT, StatusEffects::registerAndGetDefault);
/*     */   
/* 149 */   public static final DefaultedRegistry<Block> BLOCK = createIntrusive(RegistryKeys.BLOCK, "air", registry -> Blocks.AIR);
/* 150 */   public static final DefaultedRegistry<EntityType<?>> ENTITY_TYPE = createIntrusive(RegistryKeys.ENTITY_TYPE, "pig", registry -> EntityType.PIG);
/* 151 */   public static final DefaultedRegistry<Item> ITEM = createIntrusive(RegistryKeys.ITEM, "air", registry -> Items.AIR); public static final Registry<Potion> POTION = create(RegistryKeys.POTION, Potions::registerAndGetDefault);
/*     */   
/* 153 */   public static final Registry<ParticleType<?>> PARTICLE_TYPE = create(RegistryKeys.PARTICLE_TYPE, registry -> ParticleTypes.BLOCK);
/* 154 */   public static final Registry<BlockEntityType<?>> BLOCK_ENTITY_TYPE = createIntrusive(RegistryKeys.BLOCK_ENTITY_TYPE, registry -> BlockEntityType.FURNACE);
/* 155 */   public static final Registry<Identifier> CUSTOM_STAT = create(RegistryKeys.CUSTOM_STAT, registry -> Stats.JUMP);
/* 156 */   public static final DefaultedRegistry<ChunkStatus> CHUNK_STATUS = create(RegistryKeys.CHUNK_STATUS, "empty", registry -> ChunkStatus.EMPTY);
/* 157 */   public static final Registry<RuleTestType<?>> RULE_TEST = create(RegistryKeys.RULE_TEST, registry -> RuleTestType.ALWAYS_TRUE);
/*     */   
/* 159 */   public static final Registry<RuleBlockEntityModifierType<?>> RULE_BLOCK_ENTITY_MODIFIER = create(RegistryKeys.RULE_BLOCK_ENTITY_MODIFIER, registry -> RuleBlockEntityModifierType.PASSTHROUGH);
/*     */   
/* 161 */   public static final Registry<PosRuleTestType<?>> POS_RULE_TEST = create(RegistryKeys.POS_RULE_TEST, registry -> PosRuleTestType.ALWAYS_TRUE);
/* 162 */   public static final Registry<ScreenHandlerType<?>> SCREEN_HANDLER = create(RegistryKeys.SCREEN_HANDLER, registry -> ScreenHandlerType.ANVIL);
/* 163 */   public static final Registry<RecipeType<?>> RECIPE_TYPE = create(RegistryKeys.RECIPE_TYPE, registry -> RecipeType.CRAFTING);
/* 164 */   public static final Registry<RecipeSerializer<?>> RECIPE_SERIALIZER = create(RegistryKeys.RECIPE_SERIALIZER, registry -> RecipeSerializer.SHAPELESS); public static final Registry<EntityAttribute> ATTRIBUTE = create(RegistryKeys.ATTRIBUTE, EntityAttributes::registerAndGetDefault);
/*     */   
/* 166 */   public static final Registry<PositionSourceType<?>> POSITION_SOURCE_TYPE = create(RegistryKeys.POSITION_SOURCE_TYPE, registry -> PositionSourceType.BLOCK); public static final Registry<ArgumentSerializer<?, ?>> COMMAND_ARGUMENT_TYPE = create(RegistryKeys.COMMAND_ARGUMENT_TYPE, ArgumentTypes::register);
/*     */   
/* 168 */   public static final Registry<StatType<?>> STAT_TYPE = create(RegistryKeys.STAT_TYPE, registry -> Stats.USED); public static final DefaultedRegistry<VillagerType> VILLAGER_TYPE = create(RegistryKeys.VILLAGER_TYPE, "plains", VillagerType::registerAndGetDefault); public static final DefaultedRegistry<VillagerProfession> VILLAGER_PROFESSION = create(RegistryKeys.VILLAGER_PROFESSION, "none", VillagerProfession::registerAndGetDefault); public static final Registry<PointOfInterestType> POINT_OF_INTEREST_TYPE = create(RegistryKeys.POINT_OF_INTEREST_TYPE, PointOfInterestTypes::registerAndGetDefault);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 177 */   public static final DefaultedRegistry<MemoryModuleType<?>> MEMORY_MODULE_TYPE = create(RegistryKeys.MEMORY_MODULE_TYPE, "dummy", registry -> MemoryModuleType.DUMMY);
/*     */   
/* 179 */   public static final DefaultedRegistry<SensorType<?>> SENSOR_TYPE = create(RegistryKeys.SENSOR_TYPE, "dummy", registry -> SensorType.DUMMY);
/* 180 */   public static final Registry<Schedule> SCHEDULE = create(RegistryKeys.SCHEDULE, registry -> Schedule.EMPTY);
/* 181 */   public static final Registry<Activity> ACTIVITY = create(RegistryKeys.ACTIVITY, registry -> Activity.IDLE);
/* 182 */   public static final Registry<LootPoolEntryType> LOOT_POOL_ENTRY_TYPE = create(RegistryKeys.LOOT_POOL_ENTRY_TYPE, registry -> LootPoolEntryTypes.EMPTY);
/* 183 */   public static final Registry<LootFunctionType<?>> LOOT_FUNCTION_TYPE = create(RegistryKeys.LOOT_FUNCTION_TYPE, registry -> LootFunctionTypes.SET_COUNT);
/* 184 */   public static final Registry<LootConditionType> LOOT_CONDITION_TYPE = create(RegistryKeys.LOOT_CONDITION_TYPE, registry -> LootConditionTypes.INVERTED);
/*     */   
/* 186 */   public static final Registry<LootNumberProviderType> LOOT_NUMBER_PROVIDER_TYPE = create(RegistryKeys.LOOT_NUMBER_PROVIDER_TYPE, registry -> LootNumberProviderTypes.CONSTANT);
/*     */ 
/*     */   
/* 189 */   public static final Registry<LootNbtProviderType> LOOT_NBT_PROVIDER_TYPE = create(RegistryKeys.LOOT_NBT_PROVIDER_TYPE, registry -> LootNbtProviderTypes.CONTEXT);
/*     */ 
/*     */   
/* 192 */   public static final Registry<LootScoreProviderType> LOOT_SCORE_PROVIDER_TYPE = create(RegistryKeys.LOOT_SCORE_PROVIDER_TYPE, registry -> LootScoreProviderTypes.CONTEXT);
/*     */   
/* 194 */   public static final Registry<FloatProviderType<?>> FLOAT_PROVIDER_TYPE = create(RegistryKeys.FLOAT_PROVIDER_TYPE, registry -> FloatProviderType.CONSTANT);
/* 195 */   public static final Registry<IntProviderType<?>> INT_PROVIDER_TYPE = create(RegistryKeys.INT_PROVIDER_TYPE, registry -> IntProviderType.CONSTANT);
/* 196 */   public static final Registry<HeightProviderType<?>> HEIGHT_PROVIDER_TYPE = create(RegistryKeys.HEIGHT_PROVIDER_TYPE, registry -> HeightProviderType.CONSTANT);
/* 197 */   public static final Registry<BlockPredicateType<?>> BLOCK_PREDICATE_TYPE = create(RegistryKeys.BLOCK_PREDICATE_TYPE, registry -> BlockPredicateType.NOT);
/* 198 */   public static final Registry<Carver<?>> CARVER = create(RegistryKeys.CARVER, registry -> Carver.CAVE);
/* 199 */   public static final Registry<Feature<?>> FEATURE = create(RegistryKeys.FEATURE, registry -> Feature.ORE);
/*     */   
/* 201 */   public static final Registry<StructurePlacementType<?>> STRUCTURE_PLACEMENT = create(RegistryKeys.STRUCTURE_PLACEMENT, registry -> StructurePlacementType.RANDOM_SPREAD);
/*     */   
/* 203 */   public static final Registry<StructurePieceType> STRUCTURE_PIECE = create(RegistryKeys.STRUCTURE_PIECE, registry -> StructurePieceType.MINESHAFT_ROOM);
/* 204 */   public static final Registry<StructureType<?>> STRUCTURE_TYPE = create(RegistryKeys.STRUCTURE_TYPE, registry -> StructureType.JIGSAW);
/*     */   
/* 206 */   public static final Registry<PlacementModifierType<?>> PLACEMENT_MODIFIER_TYPE = create(RegistryKeys.PLACEMENT_MODIFIER_TYPE, registry -> PlacementModifierType.COUNT);
/*     */ 
/*     */   
/* 209 */   public static final Registry<BlockStateProviderType<?>> BLOCK_STATE_PROVIDER_TYPE = create(RegistryKeys.BLOCK_STATE_PROVIDER_TYPE, registry -> BlockStateProviderType.SIMPLE_STATE_PROVIDER);
/*     */ 
/*     */   
/* 212 */   public static final Registry<FoliagePlacerType<?>> FOLIAGE_PLACER_TYPE = create(RegistryKeys.FOLIAGE_PLACER_TYPE, registry -> FoliagePlacerType.BLOB_FOLIAGE_PLACER);
/*     */   
/* 214 */   public static final Registry<TrunkPlacerType<?>> TRUNK_PLACER_TYPE = create(RegistryKeys.TRUNK_PLACER_TYPE, registry -> TrunkPlacerType.STRAIGHT_TRUNK_PLACER);
/* 215 */   public static final Registry<RootPlacerType<?>> ROOT_PLACER_TYPE = create(RegistryKeys.ROOT_PLACER_TYPE, registry -> RootPlacerType.MANGROVE_ROOT_PLACER);
/* 216 */   public static final Registry<TreeDecoratorType<?>> TREE_DECORATOR_TYPE = create(RegistryKeys.TREE_DECORATOR_TYPE, registry -> TreeDecoratorType.LEAVE_VINE);
/*     */   
/* 218 */   public static final Registry<FeatureSizeType<?>> FEATURE_SIZE_TYPE = create(RegistryKeys.FEATURE_SIZE_TYPE, registry -> FeatureSizeType.TWO_LAYERS_FEATURE_SIZE); public static final Registry<MapCodec<? extends BiomeSource>> BIOME_SOURCE = create(RegistryKeys.BIOME_SOURCE, BiomeSources::registerAndGetDefault); public static final Registry<MapCodec<? extends ChunkGenerator>> CHUNK_GENERATOR = create(RegistryKeys.CHUNK_GENERATOR, ChunkGenerators::registerAndGetDefault); public static final Registry<MapCodec<? extends MaterialRules.MaterialCondition>> MATERIAL_CONDITION = create(RegistryKeys.MATERIAL_CONDITION, MaterialRules.MaterialCondition::registerAndGetDefault); public static final Registry<MapCodec<? extends MaterialRules.MaterialRule>> MATERIAL_RULE = create(RegistryKeys.MATERIAL_RULE, MaterialRules.MaterialRule::registerAndGetDefault); public static final Registry<MapCodec<? extends DensityFunction>> DENSITY_FUNCTION_TYPE = create(RegistryKeys.DENSITY_FUNCTION_TYPE, DensityFunctionTypes::registerAndGetDefault); public static final Registry<MapCodec<? extends Block>> BLOCK_TYPE = create(RegistryKeys.BLOCK_TYPE, BlockTypes::registerAndGetDefault);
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
/* 233 */   public static final Registry<StructureProcessorType<?>> STRUCTURE_PROCESSOR = create(RegistryKeys.STRUCTURE_PROCESSOR, registry -> StructureProcessorType.BLOCK_IGNORE);
/*     */ 
/*     */   
/* 236 */   public static final Registry<StructurePoolElementType<?>> STRUCTURE_POOL_ELEMENT = create(RegistryKeys.STRUCTURE_POOL_ELEMENT, registry -> StructurePoolElementType.EMPTY_POOL_ELEMENT); public static final Registry<MapCodec<? extends StructurePoolAliasBinding>> POOL_ALIAS_BINDING = create(RegistryKeys.POOL_ALIAS_BINDING, StructurePoolAliasBindings::registerAndGetDefault); public static final Registry<DecoratedPotPattern> DECORATED_POT_PATTERN = create(RegistryKeys.DECORATED_POT_PATTERN, DecoratedPotPatterns::registerAndGetDefault); public static final Registry<ItemGroup> ITEM_GROUP = create(RegistryKeys.ITEM_GROUP, ItemGroups::registerAndGetDefault); public static final Registry<Criterion<?>> CRITERION = create(RegistryKeys.CRITERION, Criteria::getDefault); public static final Registry<NumberFormatType<?>> NUMBER_FORMAT_TYPE = create(RegistryKeys.NUMBER_FORMAT_TYPE, NumberFormatTypes::registerAndGetDefault); public static final Registry<ComponentType<?>> DATA_COMPONENT_TYPE = create(RegistryKeys.DATA_COMPONENT_TYPE, DataComponentTypes::getDefault); public static final Registry<MapCodec<? extends EntitySubPredicate>> ENTITY_SUB_PREDICATE_TYPE = create(RegistryKeys.ENTITY_SUB_PREDICATE_TYPE, EntitySubPredicateTypes::getDefault); public static final Registry<ComponentPredicate.Type<?>> DATA_COMPONENT_PREDICATE_TYPE = create(RegistryKeys.DATA_COMPONENT_PREDICATE_TYPE, ComponentPredicateTypes::getDefault); public static final Registry<MapDecorationType> MAP_DECORATION_TYPE = create(RegistryKeys.MAP_DECORATION_TYPE, MapDecorationTypes::getDefault); public static final Registry<ComponentType<?>> ENCHANTMENT_EFFECT_COMPONENT_TYPE = create(RegistryKeys.ENCHANTMENT_EFFECT_COMPONENT_TYPE, EnchantmentEffectComponentTypes::getDefault); public static final Registry<MapCodec<? extends EnchantmentLevelBasedValue>> ENCHANTMENT_LEVEL_BASED_VALUE_TYPE = create(RegistryKeys.ENCHANTMENT_LEVEL_BASED_VALUE_TYPE, EnchantmentLevelBasedValue::registerAndGetDefault); public static final Registry<MapCodec<? extends EnchantmentEntityEffect>> ENCHANTMENT_ENTITY_EFFECT_TYPE = create(RegistryKeys.ENCHANTMENT_ENTITY_EFFECT_TYPE, EnchantmentEntityEffect::registerAndGetDefault); public static final Registry<MapCodec<? extends EnchantmentLocationBasedEffect>> ENCHANTMENT_LOCATION_BASED_EFFECT_TYPE = create(RegistryKeys.ENCHANTMENT_LOCATION_BASED_EFFECT_TYPE, EnchantmentLocationBasedEffect::registerAndGetDefault); public static final Registry<MapCodec<? extends EnchantmentValueEffect>> ENCHANTMENT_VALUE_EFFECT_TYPE = create(RegistryKeys.ENCHANTMENT_VALUE_EFFECT_TYPE, EnchantmentValueEffect::registerAndGetDefault); public static final Registry<MapCodec<? extends EnchantmentProvider>> ENCHANTMENT_PROVIDER_TYPE = create(RegistryKeys.ENCHANTMENT_PROVIDER_TYPE, EnchantmentProviderType::registerAndGetDefault);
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
/*     */   
/* 274 */   public static final Registry<ConsumeEffect.Type<?>> CONSUME_EFFECT_TYPE = create(RegistryKeys.CONSUME_EFFECT_TYPE, registry -> ConsumeEffect.Type.APPLY_EFFECTS); public static final Registry<RecipeDisplay.Serializer<?>> RECIPE_DISPLAY = create(RegistryKeys.RECIPE_DISPLAY, RecipeDisplayBootstrap::registerAndGetDefault); public static final Registry<SlotDisplay.Serializer<?>> SLOT_DISPLAY = create(RegistryKeys.SLOT_DISPLAY, SlotDisplays::registerAndGetDefault); public static final Registry<RecipeBookCategory> RECIPE_BOOK_CATEGORY = create(RegistryKeys.RECIPE_BOOK_CATEGORY, RecipeBookCategories::registerAndGetDefault);
/*     */ 
/*     */ 
/*     */ 
/*     */   
/* 279 */   public static final Registry<ChunkTicketType> TICKET_TYPE = create(RegistryKeys.TICKET_TYPE, registry -> ChunkTicketType.UNKNOWN); public static final Registry<MapCodec<? extends TestEnvironmentDefinition>> TEST_ENVIRONMENT_DEFINITION_TYPE = create(RegistryKeys.TEST_ENVIRONMENT_DEFINITION_TYPE, TestEnvironmentDefinition::registerAndGetDefault); public static final Registry<MapCodec<? extends TestInstance>> TEST_INSTANCE_TYPE = create(RegistryKeys.TEST_INSTANCE_TYPE, TestInstance::registerAndGetDefault); public static final Registry<MapCodec<? extends SpawnCondition>> SPAWN_CONDITION_TYPE = create(RegistryKeys.SPAWN_CONDITION_TYPE, SpawnConditions::registerAndGetDefault); public static final Registry<MapCodec<? extends Dialog>> DIALOG_TYPE = create(RegistryKeys.DIALOG_TYPE, DialogTypes::registerAndGetDefault); public static final Registry<MapCodec<? extends DialogAction>> DIALOG_ACTION_TYPE = create(RegistryKeys.DIALOG_ACTION_TYPE, DialogActionTypes::registerAndGetDefault); public static final Registry<MapCodec<? extends InputControl>> INPUT_CONTROL_TYPE = create(RegistryKeys.INPUT_CONTROL_TYPE, InputControlTypes::registerAndGetDefault); public static final Registry<MapCodec<? extends DialogBody>> DIALOG_BODY_TYPE = create(RegistryKeys.DIALOG_BODY_TYPE, DialogBodyTypes::registerAndGetDefault); public static final Registry<Consumer<TestContext>> TEST_FUNCTION = create(RegistryKeys.TEST_FUNCTION, BuiltinTestFunctions::registerAndGetDefault); public static final Registry<? extends Registry<?>> REGISTRIES = (Registry)ROOT;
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
/*     */   private static <T> Registry<T> create(RegistryKey<? extends Registry<T>> key, Initializer<T> initializer) {
/* 301 */     return create(key, new SimpleRegistry<>(key, Lifecycle.stable(), false), initializer);
/*     */   }
/*     */   
/*     */   private static <T> Registry<T> createIntrusive(RegistryKey<? extends Registry<T>> key, Initializer<T> initializer) {
/* 305 */     return create(key, new SimpleRegistry<>(key, Lifecycle.stable(), true), initializer);
/*     */   }
/*     */   
/*     */   private static <T> DefaultedRegistry<T> create(RegistryKey<? extends Registry<T>> key, String defaultId, Initializer<T> initializer) {
/* 309 */     return create(key, new SimpleDefaultedRegistry<>(defaultId, key, Lifecycle.stable(), false), initializer);
/*     */   }
/*     */   
/*     */   private static <T> DefaultedRegistry<T> createIntrusive(RegistryKey<? extends Registry<T>> key, String defaultId, Initializer<T> initializer) {
/* 313 */     return create(key, new SimpleDefaultedRegistry<>(defaultId, key, Lifecycle.stable(), true), initializer);
/*     */   }
/*     */   
/*     */   private static <T, R extends MutableRegistry<T>> R create(RegistryKey<? extends Registry<T>> key, R registry, Initializer<T> initializer) {
/* 317 */     Bootstrap.ensureBootstrapped(() -> "registry " + String.valueOf(registryKey.getValue()));
/* 318 */     Identifier identifier = key.getValue();
/* 319 */     DEFAULT_ENTRIES.put(identifier, () -> initializer.run(mutableRegistry));
/* 320 */     ROOT.add(key, registry, RegistryEntryInfo.DEFAULT);
/* 321 */     return registry;
/*     */   }
/*     */   
/*     */   public static void bootstrap() {
/* 325 */     init();
/* 326 */     freezeRegistries();
/* 327 */     validate(REGISTRIES);
/*     */   }
/*     */   
/*     */   private static void init() {
/* 331 */     DEFAULT_ENTRIES.forEach((id, initializer) -> {
/*     */           if (initializer.get() == null) {
/*     */             LOGGER.error("Unable to bootstrap registry '{}'", id);
/*     */           }
/*     */         });
/*     */   }
/*     */   
/*     */   private static void freezeRegistries() {
/* 339 */     REGISTRIES.freeze();
/*     */     
/* 341 */     for (Registry<?> registry : REGISTRIES) {
/* 342 */       resetTagEntries(registry);
/* 343 */       registry.freeze();
/*     */     } 
/*     */   }
/*     */   
/*     */   private static <T extends Registry<?>> void validate(Registry<T> registries) {
/* 348 */     registries.forEach(registry -> {
/*     */           if (registry.getIds().isEmpty()) {
/*     */             Util.logErrorOrPause("Registry '" + String.valueOf(registry2.getId(registry)) + "' was empty after loading");
/*     */           }
/*     */           if (registry instanceof DefaultedRegistry) {
/*     */             Identifier identifier = ((DefaultedRegistry)registry).getDefaultId();
/*     */             Validate.notNull(registry.get(identifier), "Missing default of DefaultedMappedRegistry: " + String.valueOf(identifier), new Object[0]);
/*     */           } 
/*     */         });
/*     */   }
/*     */ 
/*     */   
/*     */   public static <T> RegistryEntryLookup<T> createEntryLookup(Registry<T> registry) {
/* 361 */     return ((MutableRegistry<T>)registry).createMutableRegistryLookup();
/*     */   }
/*     */   
/*     */   private static void resetTagEntries(Registry<?> registry) {
/* 365 */     ((SimpleRegistry)registry).resetTagEntries();
/*     */   }
/*     */   
/*     */   @FunctionalInterface
/*     */   private static interface Initializer<T> {
/*     */     Object run(Registry<T> param1Registry);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\Registries.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
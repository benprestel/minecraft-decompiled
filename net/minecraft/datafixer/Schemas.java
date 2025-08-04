/*      */ package net.minecraft.datafixer;
/*      */ 
/*      */ import com.google.common.collect.ImmutableMap;
/*      */ import com.google.common.util.concurrent.ThreadFactoryBuilder;
/*      */ import com.mojang.datafixers.DSL;
/*      */ import com.mojang.datafixers.DataFix;
/*      */ import com.mojang.datafixers.DataFixer;
/*      */ import com.mojang.datafixers.DataFixerBuilder;
/*      */ import com.mojang.datafixers.OpticFinder;
/*      */ import com.mojang.datafixers.TypeRewriteRule;
/*      */ import com.mojang.datafixers.Typed;
/*      */ import com.mojang.datafixers.schemas.Schema;
/*      */ import com.mojang.datafixers.types.Type;
/*      */ import com.mojang.datafixers.util.Pair;
/*      */ import com.mojang.serialization.Dynamic;
/*      */ import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
/*      */ import java.util.Map;
/*      */ import java.util.Objects;
/*      */ import java.util.Set;
/*      */ import java.util.concurrent.CompletableFuture;
/*      */ import java.util.concurrent.Executor;
/*      */ import java.util.concurrent.Executors;
/*      */ import java.util.function.BiFunction;
/*      */ import java.util.function.Function;
/*      */ import java.util.function.UnaryOperator;
/*      */ import java.util.stream.Collectors;
/*      */ import java.util.stream.Stream;
/*      */ import net.minecraft.SharedConstants;
/*      */ import net.minecraft.datafixer.fix.AddFlagIfNotPresentFix;
/*      */ import net.minecraft.datafixer.fix.AddTrappedChestFix;
/*      */ import net.minecraft.datafixer.fix.AdvancementCriteriaRenameFix;
/*      */ import net.minecraft.datafixer.fix.AdvancementRenameFix;
/*      */ import net.minecraft.datafixer.fix.AdvancementsFix;
/*      */ import net.minecraft.datafixer.fix.AreaEffectCloudDurationScaleFix;
/*      */ import net.minecraft.datafixer.fix.AreaEffectCloudPotionFix;
/*      */ import net.minecraft.datafixer.fix.ArrowPickupFix;
/*      */ import net.minecraft.datafixer.fix.ArrowStoredWeaponFix;
/*      */ import net.minecraft.datafixer.fix.AttributeIdFix;
/*      */ import net.minecraft.datafixer.fix.AttributeIdPrefixFix;
/*      */ import net.minecraft.datafixer.fix.BannerCustomNameToItemNameFix;
/*      */ import net.minecraft.datafixer.fix.BannerPatternFormatFix;
/*      */ import net.minecraft.datafixer.fix.BedBlockEntityFix;
/*      */ import net.minecraft.datafixer.fix.BedItemColorFix;
/*      */ import net.minecraft.datafixer.fix.BeehiveFieldRenameFix;
/*      */ import net.minecraft.datafixer.fix.BiomeFormatFix;
/*      */ import net.minecraft.datafixer.fix.BitStorageAlignFix;
/*      */ import net.minecraft.datafixer.fix.BlendingDataFix;
/*      */ import net.minecraft.datafixer.fix.BlendingDataRemoveFromNetherEndFix;
/*      */ import net.minecraft.datafixer.fix.BlockEntityBannerColorFix;
/*      */ import net.minecraft.datafixer.fix.BlockEntityBlockStateFix;
/*      */ import net.minecraft.datafixer.fix.BlockEntityCustomNameToTextFix;
/*      */ import net.minecraft.datafixer.fix.BlockEntityFurnaceBurnTimeFix;
/*      */ import net.minecraft.datafixer.fix.BlockEntityIdFix;
/*      */ import net.minecraft.datafixer.fix.BlockEntityJukeboxFix;
/*      */ import net.minecraft.datafixer.fix.BlockEntityKeepPackedFix;
/*      */ import net.minecraft.datafixer.fix.BlockEntityLockToComponentFix;
/*      */ import net.minecraft.datafixer.fix.BlockEntityShulkerBoxColorFix;
/*      */ import net.minecraft.datafixer.fix.BlockEntityUuidFix;
/*      */ import net.minecraft.datafixer.fix.BlockNameFix;
/*      */ import net.minecraft.datafixer.fix.BlockNameFlatteningFix;
/*      */ import net.minecraft.datafixer.fix.BlockPosFormatFix;
/*      */ import net.minecraft.datafixer.fix.BlockStateStructureTemplateFix;
/*      */ import net.minecraft.datafixer.fix.BoatSplitFix;
/*      */ import net.minecraft.datafixer.fix.CarvingStepRemoveFix;
/*      */ import net.minecraft.datafixer.fix.CatTypeFix;
/*      */ import net.minecraft.datafixer.fix.CauldronRenameFix;
/*      */ import net.minecraft.datafixer.fix.ChoiceTypesFix;
/*      */ import net.minecraft.datafixer.fix.ChoiceWriteReadFix;
/*      */ import net.minecraft.datafixer.fix.ChunkDeleteIgnoredLightDataFix;
/*      */ import net.minecraft.datafixer.fix.ChunkDeleteLightFix;
/*      */ import net.minecraft.datafixer.fix.ChunkHeightAndBiomeFix;
/*      */ import net.minecraft.datafixer.fix.ChunkLevelTagRenameFix;
/*      */ import net.minecraft.datafixer.fix.ChunkLightRemoveFix;
/*      */ import net.minecraft.datafixer.fix.ChunkPalettedStorageFix;
/*      */ import net.minecraft.datafixer.fix.ChunkStatusFix;
/*      */ import net.minecraft.datafixer.fix.ChunkStatusFix2;
/*      */ import net.minecraft.datafixer.fix.ChunkStructuresTemplateRenameFix;
/*      */ import net.minecraft.datafixer.fix.ChunkTicketUnpackPosFix;
/*      */ import net.minecraft.datafixer.fix.ChunkToProtoChunkFix;
/*      */ import net.minecraft.datafixer.fix.ColorlessShulkerEntityFix;
/*      */ import net.minecraft.datafixer.fix.ContainerBlockEntityLockPredicateFix;
/*      */ import net.minecraft.datafixer.fix.CustomModelDataExpansionFix;
/*      */ import net.minecraft.datafixer.fix.DecoratedPotFieldRenameFix;
/*      */ import net.minecraft.datafixer.fix.DisplayNameFix;
/*      */ import net.minecraft.datafixer.fix.DropChancesFormatFix;
/*      */ import net.minecraft.datafixer.fix.DropInvalidSignDatafixDataFix;
/*      */ import net.minecraft.datafixer.fix.EmptyItemInHotbarFix;
/*      */ import net.minecraft.datafixer.fix.EmptyItemInVillagerTradeFix;
/*      */ import net.minecraft.datafixer.fix.EntityArmorStandSilentFix;
/*      */ import net.minecraft.datafixer.fix.EntityAttributeBaseFix;
/*      */ import net.minecraft.datafixer.fix.EntityBlockStateFix;
/*      */ import net.minecraft.datafixer.fix.EntityBrushableBlockFieldsRenameFix;
/*      */ import net.minecraft.datafixer.fix.EntityCatSplitFix;
/*      */ import net.minecraft.datafixer.fix.EntityCodSalmonFix;
/*      */ import net.minecraft.datafixer.fix.EntityCustomNameToTextFix;
/*      */ import net.minecraft.datafixer.fix.EntityElderGuardianSplitFix;
/*      */ import net.minecraft.datafixer.fix.EntityEquipmentToArmorAndHandFix;
/*      */ import net.minecraft.datafixer.fix.EntityFallDistanceFloatToDoubleFix;
/*      */ import net.minecraft.datafixer.fix.EntityHealthFix;
/*      */ import net.minecraft.datafixer.fix.EntityHorseSaddleFix;
/*      */ import net.minecraft.datafixer.fix.EntityHorseSplitFix;
/*      */ import net.minecraft.datafixer.fix.EntityIdFix;
/*      */ import net.minecraft.datafixer.fix.EntityItemFrameDirectionFix;
/*      */ import net.minecraft.datafixer.fix.EntityMinecartIdentifiersFix;
/*      */ import net.minecraft.datafixer.fix.EntityPaintingMotiveFix;
/*      */ import net.minecraft.datafixer.fix.EntityProjectileOwnerFix;
/*      */ import net.minecraft.datafixer.fix.EntityPufferfishRenameFix;
/*      */ import net.minecraft.datafixer.fix.EntityRavagerRenameFix;
/*      */ import net.minecraft.datafixer.fix.EntityRedundantChanceTagsFix;
/*      */ import net.minecraft.datafixer.fix.EntityRidingToPassengerFix;
/*      */ import net.minecraft.datafixer.fix.EntitySalmonSizeFix;
/*      */ import net.minecraft.datafixer.fix.EntityShulkerColorFix;
/*      */ import net.minecraft.datafixer.fix.EntityShulkerRotationFix;
/*      */ import net.minecraft.datafixer.fix.EntitySkeletonSplitFix;
/*      */ import net.minecraft.datafixer.fix.EntityStringUuidFix;
/*      */ import net.minecraft.datafixer.fix.EntityTheRenameningBlockFix;
/*      */ import net.minecraft.datafixer.fix.EntityTippedArrowFix;
/*      */ import net.minecraft.datafixer.fix.EntityUuidFix;
/*      */ import net.minecraft.datafixer.fix.EntityVariantTypeFix;
/*      */ import net.minecraft.datafixer.fix.EntityWolfColorFix;
/*      */ import net.minecraft.datafixer.fix.EntityZombieSplitFix;
/*      */ import net.minecraft.datafixer.fix.EntityZombieVillagerTypeFix;
/*      */ import net.minecraft.datafixer.fix.EntityZombifiedPiglinRenameFix;
/*      */ import net.minecraft.datafixer.fix.EquipmentFormatFix;
/*      */ import net.minecraft.datafixer.fix.EquippableAssetRenameFix;
/*      */ import net.minecraft.datafixer.fix.FireResistantToDamageResistantComponentFix;
/*      */ import net.minecraft.datafixer.fix.FoodToConsumableFix;
/*      */ import net.minecraft.datafixer.fix.ForcedChunkToTicketFix;
/*      */ import net.minecraft.datafixer.fix.FurnaceRecipesFix;
/*      */ import net.minecraft.datafixer.fix.GameEventRenamesFix;
/*      */ import net.minecraft.datafixer.fix.GoatHornIdFix;
/*      */ import net.minecraft.datafixer.fix.GoatMissingStateFix;
/*      */ import net.minecraft.datafixer.fix.HangingEntityFix;
/*      */ import net.minecraft.datafixer.fix.HeightmapRenamingFix;
/*      */ import net.minecraft.datafixer.fix.HorseArmorFix;
/*      */ import net.minecraft.datafixer.fix.HorseChestIndexingFix;
/*      */ import net.minecraft.datafixer.fix.IglooMetadataRemovalFix;
/*      */ import net.minecraft.datafixer.fix.InlineBlockPosFormatFix;
/*      */ import net.minecraft.datafixer.fix.InvalidLockComponentPredicateFix;
/*      */ import net.minecraft.datafixer.fix.ItemBannerColorFix;
/*      */ import net.minecraft.datafixer.fix.ItemCustomNameToComponentFix;
/*      */ import net.minecraft.datafixer.fix.ItemIdFix;
/*      */ import net.minecraft.datafixer.fix.ItemInstanceMapIdFix;
/*      */ import net.minecraft.datafixer.fix.ItemInstanceSpawnEggFix;
/*      */ import net.minecraft.datafixer.fix.ItemInstanceTheFlatteningFix;
/*      */ import net.minecraft.datafixer.fix.ItemLoreToTextFix;
/*      */ import net.minecraft.datafixer.fix.ItemNameFix;
/*      */ import net.minecraft.datafixer.fix.ItemPotionFix;
/*      */ import net.minecraft.datafixer.fix.ItemRemoveBlockEntityTagFix;
/*      */ import net.minecraft.datafixer.fix.ItemShulkerBoxColorFix;
/*      */ import net.minecraft.datafixer.fix.ItemSpawnEggFix;
/*      */ import net.minecraft.datafixer.fix.ItemStackComponentizationFix;
/*      */ import net.minecraft.datafixer.fix.ItemStackCustomNameToItemNameFix;
/*      */ import net.minecraft.datafixer.fix.ItemStackEnchantmentFix;
/*      */ import net.minecraft.datafixer.fix.ItemStackUuidFix;
/*      */ import net.minecraft.datafixer.fix.ItemVariantComponentizationFix;
/*      */ import net.minecraft.datafixer.fix.ItemWaterPotionFix;
/*      */ import net.minecraft.datafixer.fix.JigsawPropertiesFix;
/*      */ import net.minecraft.datafixer.fix.JigsawRotationFix;
/*      */ import net.minecraft.datafixer.fix.JukeboxTicksSinceSongStartedFix;
/*      */ import net.minecraft.datafixer.fix.LeavesFix;
/*      */ import net.minecraft.datafixer.fix.LegacyDimensionFix;
/*      */ import net.minecraft.datafixer.fix.LegacyDragonFightFix;
/*      */ import net.minecraft.datafixer.fix.LegacyHoverEventFix;
/*      */ import net.minecraft.datafixer.fix.LevelDataGeneratorOptionsFix;
/*      */ import net.minecraft.datafixer.fix.LevelFlatGeneratorInfoFix;
/*      */ import net.minecraft.datafixer.fix.LevelLegacyWorldGenSettingsFix;
/*      */ import net.minecraft.datafixer.fix.LockComponentPredicateFix;
/*      */ import net.minecraft.datafixer.fix.LodestoneCompassComponentFix;
/*      */ import net.minecraft.datafixer.fix.MapBannerBlockPosFormatFix;
/*      */ import net.minecraft.datafixer.fix.MapIdFix;
/*      */ import net.minecraft.datafixer.fix.MemoryExpiryDataFix;
/*      */ import net.minecraft.datafixer.fix.MissingDimensionFix;
/*      */ import net.minecraft.datafixer.fix.MobSpawnerEntityIdentifiersFix;
/*      */ import net.minecraft.datafixer.fix.NewVillageFix;
/*      */ import net.minecraft.datafixer.fix.ObjectiveRenderTypeFix;
/*      */ import net.minecraft.datafixer.fix.OminousBannerBlockEntityRenameFix;
/*      */ import net.minecraft.datafixer.fix.OminousBannerItemRenameFix;
/*      */ import net.minecraft.datafixer.fix.OminousBannerRarityFix;
/*      */ import net.minecraft.datafixer.fix.OptionFix;
/*      */ import net.minecraft.datafixer.fix.OptionsAccessibilityOnboardFix;
/*      */ import net.minecraft.datafixer.fix.OptionsAddTextBackgroundFix;
/*      */ import net.minecraft.datafixer.fix.OptionsAmbientOcclusionFix;
/*      */ import net.minecraft.datafixer.fix.OptionsForceVBOFix;
/*      */ import net.minecraft.datafixer.fix.OptionsKeyLwjgl3Fix;
/*      */ import net.minecraft.datafixer.fix.OptionsKeyTranslationFix;
/*      */ import net.minecraft.datafixer.fix.OptionsLowerCaseLanguageFix;
/*      */ import net.minecraft.datafixer.fix.OptionsMenuBlurrinessFix;
/*      */ import net.minecraft.datafixer.fix.OptionsProgrammerArtFix;
/*      */ import net.minecraft.datafixer.fix.ParticleUnflatteningFix;
/*      */ import net.minecraft.datafixer.fix.PersistentStateUuidFix;
/*      */ import net.minecraft.datafixer.fix.PlayerEquipmentFix;
/*      */ import net.minecraft.datafixer.fix.PlayerHeadBlockProfileFix;
/*      */ import net.minecraft.datafixer.fix.PlayerUuidFix;
/*      */ import net.minecraft.datafixer.fix.PointOfInterestRemoveFix;
/*      */ import net.minecraft.datafixer.fix.PointOfInterestRenameFix;
/*      */ import net.minecraft.datafixer.fix.PointOfInterestReorganizationFix;
/*      */ import net.minecraft.datafixer.fix.PrimedTntBlockStateFix;
/*      */ import net.minecraft.datafixer.fix.ProjectileItemTypeFix;
/*      */ import net.minecraft.datafixer.fix.ProtoChunkTickListFix;
/*      */ import net.minecraft.datafixer.fix.RaidRenamesDataFix;
/*      */ import net.minecraft.datafixer.fix.RandomSequenceSettingsFix;
/*      */ import net.minecraft.datafixer.fix.RedstoneConnectionsFix;
/*      */ import net.minecraft.datafixer.fix.RemoveEmptyItemInSuspiciousBlockFix;
/*      */ import net.minecraft.datafixer.fix.RemoveFeatureTogglesFix;
/*      */ import net.minecraft.datafixer.fix.RemoveFilteredBookTextFix;
/*      */ import net.minecraft.datafixer.fix.RemoveFilteredSignTextFix;
/*      */ import net.minecraft.datafixer.fix.RemoveGolemGossipFix;
/*      */ import net.minecraft.datafixer.fix.RemovePoiValidTagFix;
/*      */ import net.minecraft.datafixer.fix.RenameBlockEntityFix;
/*      */ import net.minecraft.datafixer.fix.RenameChunkStatusFix;
/*      */ import net.minecraft.datafixer.fix.RenameEnchantmentFix;
/*      */ import net.minecraft.datafixer.fix.RenameEntityAttributesFix;
/*      */ import net.minecraft.datafixer.fix.RenameEntityNbtKeyFix;
/*      */ import net.minecraft.datafixer.fix.RenameScoreboardDisplaySlotFix;
/*      */ import net.minecraft.datafixer.fix.RenameVariantsFix;
/*      */ import net.minecraft.datafixer.fix.SaddleEquipmentSlotFix;
/*      */ import net.minecraft.datafixer.fix.SignTextStrictJsonFix;
/*      */ import net.minecraft.datafixer.fix.SimpleBlockPropertyRenameFix;
/*      */ import net.minecraft.datafixer.fix.StatsCounterFix;
/*      */ import net.minecraft.datafixer.fix.StatsRenameFix;
/*      */ import net.minecraft.datafixer.fix.StatusEffectDurationFix;
/*      */ import net.minecraft.datafixer.fix.StatusEffectFix;
/*      */ import net.minecraft.datafixer.fix.StriderGravityFix;
/*      */ import net.minecraft.datafixer.fix.StructureFeatureChildrenPoolElementFix;
/*      */ import net.minecraft.datafixer.fix.StructureReferenceFix;
/*      */ import net.minecraft.datafixer.fix.StructureSeparationDataFix;
/*      */ import net.minecraft.datafixer.fix.StructureSettingsFlattenFix;
/*      */ import net.minecraft.datafixer.fix.StructuresToConfiguredStructuresFix;
/*      */ import net.minecraft.datafixer.fix.TextComponentHoverAndClickEventFix;
/*      */ import net.minecraft.datafixer.fix.TextComponentStringyFlagsFix;
/*      */ import net.minecraft.datafixer.fix.TextFixes;
/*      */ import net.minecraft.datafixer.fix.ThrownPotionSplitFix;
/*      */ import net.minecraft.datafixer.fix.TicksInWrongChunkFix;
/*      */ import net.minecraft.datafixer.fix.TippedArrowPotionToItemFix;
/*      */ import net.minecraft.datafixer.fix.TooltipDisplayComponentFix;
/*      */ import net.minecraft.datafixer.fix.TrialSpawnerConfigInRegistryFix;
/*      */ import net.minecraft.datafixer.fix.TrialSpawnerConfigTagFix;
/*      */ import net.minecraft.datafixer.fix.TypeChangeFix;
/*      */ import net.minecraft.datafixer.fix.UnflattenTextComponentFix;
/*      */ import net.minecraft.datafixer.fix.UntaggedSpawnerFix;
/*      */ import net.minecraft.datafixer.fix.UpdateSignTextFormatFix;
/*      */ import net.minecraft.datafixer.fix.VillagerCanPickUpLootFix;
/*      */ import net.minecraft.datafixer.fix.VillagerExperienceRebuildFix;
/*      */ import net.minecraft.datafixer.fix.VillagerFollowRangeFix;
/*      */ import net.minecraft.datafixer.fix.VillagerGossipFix;
/*      */ import net.minecraft.datafixer.fix.VillagerProfessionFix;
/*      */ import net.minecraft.datafixer.fix.VillagerTradeFix;
/*      */ import net.minecraft.datafixer.fix.WallPropertyFix;
/*      */ import net.minecraft.datafixer.fix.WeaponsmithChestLootTableFix;
/*      */ import net.minecraft.datafixer.fix.WolfHealthFix;
/*      */ import net.minecraft.datafixer.fix.WorldGenSettingsDisallowOldCustomWorldsFix;
/*      */ import net.minecraft.datafixer.fix.WorldGenSettingsHeightAndBiomeFix;
/*      */ import net.minecraft.datafixer.fix.WorldUuidFix;
/*      */ import net.minecraft.datafixer.fix.WriteAndReadFix;
/*      */ import net.minecraft.datafixer.fix.WrittenBookPagesStrictJsonFix;
/*      */ import net.minecraft.datafixer.fix.ZombieVillagerXpRebuildFix;
/*      */ import net.minecraft.datafixer.mapping.FlatteningBiomeMapping;
/*      */ import net.minecraft.datafixer.mapping.FlatteningRecipeMapping;
/*      */ import net.minecraft.datafixer.mapping.LegacyBiomeMapping;
/*      */ import net.minecraft.datafixer.mapping.LegacyCoralBlockMapping;
/*      */ import net.minecraft.datafixer.mapping.LegacyCoralFanBlockMapping;
/*      */ import net.minecraft.datafixer.mapping.LegacyDyeItemMapping;
/*      */ import net.minecraft.datafixer.mapping.WoodRecipeMapping;
/*      */ import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
/*      */ import net.minecraft.util.Util;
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
/*      */ public class Schemas
/*      */ {
/*      */   private static final BiFunction<Integer, Schema, Schema> EMPTY = Schema::new;
/*      */   private static final BiFunction<Integer, Schema, Schema> EMPTY_IDENTIFIER_NORMALIZE = IdentifierNormalizingSchema::new;
/*      */   private static final DataFixerBuilder.Result FIXER = create();
/*      */   public static final int field_38844 = 4295;
/*      */   
/*      */   public static DataFixer getFixer() {
/*  387 */     return FIXER.fixer();
/*      */   }
/*      */   
/*      */   private static DataFixerBuilder.Result create() {
/*  391 */     DataFixerBuilder dataFixerBuilder = new DataFixerBuilder(SharedConstants.getGameVersion().dataVersion().id());
/*  392 */     build(dataFixerBuilder);
/*  393 */     return dataFixerBuilder.build();
/*      */   }
/*      */   
/*      */   public static CompletableFuture<?> optimize(Set<DSL.TypeReference> requiredTypes) {
/*  397 */     if (requiredTypes.isEmpty()) {
/*  398 */       return CompletableFuture.completedFuture(null);
/*      */     }
/*  400 */     Executor executor = Executors.newSingleThreadExecutor((new ThreadFactoryBuilder()).setNameFormat("Datafixer Bootstrap").setDaemon(true).setPriority(1).build());
/*  401 */     return FIXER.optimize(requiredTypes, executor);
/*      */   }
/*      */ 
/*      */   
/*      */   private static void build(DataFixerBuilder builder) {
/*  406 */     builder.addSchema(99, net.minecraft.datafixer.schema.Schema99::new);
/*  407 */     Schema schema = builder.addSchema(100, net.minecraft.datafixer.schema.Schema100::new);
/*  408 */     builder.addFixer((DataFix)new EntityEquipmentToArmorAndHandFix(schema));
/*  409 */     Schema schema2 = builder.addSchema(101, EMPTY);
/*  410 */     builder.addFixer((DataFix)new VillagerCanPickUpLootFix(schema2));
/*  411 */     Schema schema3 = builder.addSchema(102, net.minecraft.datafixer.schema.Schema102::new);
/*  412 */     builder.addFixer((DataFix)new ItemIdFix(schema3, true));
/*  413 */     builder.addFixer((DataFix)new ItemPotionFix(schema3, false));
/*  414 */     Schema schema4 = builder.addSchema(105, EMPTY);
/*  415 */     builder.addFixer((DataFix)new ItemSpawnEggFix(schema4, true));
/*  416 */     Schema schema5 = builder.addSchema(106, net.minecraft.datafixer.schema.Schema106::new);
/*  417 */     builder.addFixer((DataFix)new MobSpawnerEntityIdentifiersFix(schema5, true));
/*  418 */     Schema schema6 = builder.addSchema(107, net.minecraft.datafixer.schema.Schema107::new);
/*  419 */     builder.addFixer((DataFix)new EntityMinecartIdentifiersFix(schema6));
/*  420 */     Schema schema7 = builder.addSchema(108, EMPTY);
/*  421 */     builder.addFixer((DataFix)new EntityStringUuidFix(schema7, true));
/*  422 */     Schema schema8 = builder.addSchema(109, EMPTY);
/*  423 */     builder.addFixer((DataFix)new EntityHealthFix(schema8, true));
/*  424 */     Schema schema9 = builder.addSchema(110, EMPTY);
/*  425 */     builder.addFixer((DataFix)new EntityHorseSaddleFix(schema9, true));
/*  426 */     Schema schema10 = builder.addSchema(111, EMPTY);
/*  427 */     builder.addFixer((DataFix)new HangingEntityFix(schema10, true));
/*  428 */     Schema schema11 = builder.addSchema(113, EMPTY);
/*  429 */     builder.addFixer((DataFix)new EntityRedundantChanceTagsFix(schema11, true));
/*  430 */     Schema schema12 = builder.addSchema(135, net.minecraft.datafixer.schema.Schema135::new);
/*  431 */     builder.addFixer((DataFix)new EntityRidingToPassengerFix(schema12, true));
/*  432 */     Schema schema13 = builder.addSchema(143, net.minecraft.datafixer.schema.Schema143::new);
/*  433 */     builder.addFixer((DataFix)new EntityTippedArrowFix(schema13, true));
/*  434 */     Schema schema14 = builder.addSchema(147, EMPTY);
/*  435 */     builder.addFixer((DataFix)new EntityArmorStandSilentFix(schema14, true));
/*  436 */     Schema schema15 = builder.addSchema(165, EMPTY);
/*  437 */     builder.addFixer((DataFix)new SignTextStrictJsonFix(schema15));
/*  438 */     builder.addFixer((DataFix)new WrittenBookPagesStrictJsonFix(schema15));
/*  439 */     Schema schema16 = builder.addSchema(501, net.minecraft.datafixer.schema.Schema501::new);
/*  440 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema16, "Add 1.10 entities fix", TypeReferences.ENTITY));
/*  441 */     Schema schema17 = builder.addSchema(502, EMPTY);
/*  442 */     builder.addFixer(ItemNameFix.create(schema17, "cooked_fished item renamer", id -> Objects.equals(IdentifierNormalizingSchema.normalize(id), "minecraft:cooked_fished") ? "minecraft:cooked_fish" : id));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  449 */     builder.addFixer((DataFix)new EntityZombieVillagerTypeFix(schema17, false));
/*  450 */     Schema schema18 = builder.addSchema(505, EMPTY);
/*  451 */     builder.addFixer((DataFix)new OptionsForceVBOFix(schema18, false));
/*  452 */     Schema schema19 = builder.addSchema(700, net.minecraft.datafixer.schema.Schema700::new);
/*  453 */     builder.addFixer((DataFix)new EntityElderGuardianSplitFix(schema19, true));
/*  454 */     Schema schema20 = builder.addSchema(701, net.minecraft.datafixer.schema.Schema701::new);
/*  455 */     builder.addFixer((DataFix)new EntitySkeletonSplitFix(schema20, true));
/*  456 */     Schema schema21 = builder.addSchema(702, net.minecraft.datafixer.schema.Schema702::new);
/*  457 */     builder.addFixer((DataFix)new EntityZombieSplitFix(schema21));
/*  458 */     Schema schema22 = builder.addSchema(703, net.minecraft.datafixer.schema.Schema703::new);
/*  459 */     builder.addFixer((DataFix)new EntityHorseSplitFix(schema22, true));
/*  460 */     Schema schema23 = builder.addSchema(704, net.minecraft.datafixer.schema.Schema704::new);
/*  461 */     builder.addFixer((DataFix)new BlockEntityIdFix(schema23, true));
/*  462 */     Schema schema24 = builder.addSchema(705, net.minecraft.datafixer.schema.Schema705::new);
/*  463 */     builder.addFixer((DataFix)new EntityIdFix(schema24, true));
/*  464 */     Schema schema25 = builder.addSchema(804, EMPTY_IDENTIFIER_NORMALIZE);
/*  465 */     builder.addFixer((DataFix)new ItemBannerColorFix(schema25, true));
/*  466 */     Schema schema26 = builder.addSchema(806, EMPTY_IDENTIFIER_NORMALIZE);
/*  467 */     builder.addFixer((DataFix)new ItemWaterPotionFix(schema26, false));
/*  468 */     Schema schema27 = builder.addSchema(808, net.minecraft.datafixer.schema.Schema808::new);
/*  469 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema27, "added shulker box", TypeReferences.BLOCK_ENTITY));
/*  470 */     Schema schema28 = builder.addSchema(808, 1, EMPTY_IDENTIFIER_NORMALIZE);
/*  471 */     builder.addFixer((DataFix)new EntityShulkerColorFix(schema28, false));
/*  472 */     Schema schema29 = builder.addSchema(813, EMPTY_IDENTIFIER_NORMALIZE);
/*  473 */     builder.addFixer((DataFix)new ItemShulkerBoxColorFix(schema29, false));
/*  474 */     builder.addFixer((DataFix)new BlockEntityShulkerBoxColorFix(schema29, false));
/*  475 */     Schema schema30 = builder.addSchema(816, EMPTY_IDENTIFIER_NORMALIZE);
/*  476 */     builder.addFixer((DataFix)new OptionsLowerCaseLanguageFix(schema30, false));
/*  477 */     Schema schema31 = builder.addSchema(820, EMPTY_IDENTIFIER_NORMALIZE);
/*  478 */     builder.addFixer(ItemNameFix.create(schema31, "totem item renamer", replacing("minecraft:totem", "minecraft:totem_of_undying")));
/*  479 */     Schema schema32 = builder.addSchema(1022, net.minecraft.datafixer.schema.Schema1022::new);
/*  480 */     builder.addFixer((DataFix)new WriteAndReadFix(schema32, "added shoulder entities to players", TypeReferences.PLAYER));
/*  481 */     Schema schema33 = builder.addSchema(1125, net.minecraft.datafixer.schema.Schema1125::new);
/*  482 */     builder.addFixer((DataFix)new BedBlockEntityFix(schema33, true));
/*  483 */     builder.addFixer((DataFix)new BedItemColorFix(schema33, false));
/*  484 */     Schema schema34 = builder.addSchema(1344, EMPTY_IDENTIFIER_NORMALIZE);
/*  485 */     builder.addFixer((DataFix)new OptionsKeyLwjgl3Fix(schema34, false));
/*  486 */     Schema schema35 = builder.addSchema(1446, EMPTY_IDENTIFIER_NORMALIZE);
/*  487 */     builder.addFixer((DataFix)new OptionsKeyTranslationFix(schema35, false));
/*  488 */     Schema schema36 = builder.addSchema(1450, EMPTY_IDENTIFIER_NORMALIZE);
/*  489 */     builder.addFixer((DataFix)new BlockStateStructureTemplateFix(schema36, false));
/*  490 */     Schema schema37 = builder.addSchema(1451, net.minecraft.datafixer.schema.Schema1451::new);
/*  491 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema37, "AddTrappedChestFix", TypeReferences.BLOCK_ENTITY));
/*  492 */     Schema schema38 = builder.addSchema(1451, 1, net.minecraft.datafixer.schema.Schema1451v1::new);
/*  493 */     builder.addFixer((DataFix)new ChunkPalettedStorageFix(schema38, true));
/*  494 */     Schema schema39 = builder.addSchema(1451, 2, net.minecraft.datafixer.schema.Schema1451v2::new);
/*  495 */     builder.addFixer((DataFix)new BlockEntityBlockStateFix(schema39, true));
/*  496 */     Schema schema40 = builder.addSchema(1451, 3, net.minecraft.datafixer.schema.Schema1451v3::new);
/*  497 */     builder.addFixer((DataFix)new EntityBlockStateFix(schema40, true));
/*  498 */     builder.addFixer((DataFix)new ItemInstanceMapIdFix(schema40, false));
/*  499 */     Schema schema41 = builder.addSchema(1451, 4, net.minecraft.datafixer.schema.Schema1451v4::new);
/*  500 */     builder.addFixer((DataFix)new BlockNameFlatteningFix(schema41, true));
/*  501 */     builder.addFixer((DataFix)new ItemInstanceTheFlatteningFix(schema41, false));
/*  502 */     Schema schema42 = builder.addSchema(1451, 5, net.minecraft.datafixer.schema.Schema1451v5::new);
/*  503 */     builder.addFixer((DataFix)new ItemRemoveBlockEntityTagFix(schema42, Set.of("minecraft:noteblock", "minecraft:flower_pot")));
/*  504 */     builder.addFixer((DataFix)new ItemInstanceSpawnEggFix(schema42, false, "minecraft:spawn_egg"));
/*  505 */     builder.addFixer((DataFix)new EntityWolfColorFix(schema42, false));
/*  506 */     builder.addFixer((DataFix)new BlockEntityBannerColorFix(schema42, false));
/*  507 */     builder.addFixer((DataFix)new LevelFlatGeneratorInfoFix(schema42, false));
/*  508 */     Schema schema43 = builder.addSchema(1451, 6, net.minecraft.datafixer.schema.Schema1451v6::new);
/*  509 */     builder.addFixer((DataFix)new StatsCounterFix(schema43, true));
/*  510 */     builder.addFixer((DataFix)new BlockEntityJukeboxFix(schema43, false));
/*  511 */     Schema schema44 = builder.addSchema(1451, 7, EMPTY_IDENTIFIER_NORMALIZE);
/*  512 */     builder.addFixer((DataFix)new VillagerTradeFix(schema44));
/*  513 */     Schema schema45 = builder.addSchema(1456, EMPTY_IDENTIFIER_NORMALIZE);
/*  514 */     builder.addFixer((DataFix)new EntityItemFrameDirectionFix(schema45, false));
/*  515 */     Schema schema46 = builder.addSchema(1458, net.minecraft.datafixer.schema.Schema1458::new);
/*  516 */     builder.addFixer((DataFix)new EntityCustomNameToTextFix(schema46));
/*  517 */     builder.addFixer((DataFix)new ItemCustomNameToComponentFix(schema46));
/*  518 */     builder.addFixer((DataFix)new BlockEntityCustomNameToTextFix(schema46));
/*  519 */     Schema schema47 = builder.addSchema(1460, net.minecraft.datafixer.schema.Schema1460::new);
/*  520 */     builder.addFixer((DataFix)new EntityPaintingMotiveFix(schema47, false));
/*  521 */     Schema schema48 = builder.addSchema(1466, net.minecraft.datafixer.schema.Schema1466::new);
/*  522 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema48, "Add DUMMY block entity", TypeReferences.BLOCK_ENTITY));
/*  523 */     builder.addFixer((DataFix)new ChunkToProtoChunkFix(schema48, true));
/*  524 */     Schema schema49 = builder.addSchema(1470, net.minecraft.datafixer.schema.Schema1470::new);
/*  525 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema49, "Add 1.13 entities fix", TypeReferences.ENTITY));
/*  526 */     Schema schema50 = builder.addSchema(1474, EMPTY_IDENTIFIER_NORMALIZE);
/*  527 */     builder.addFixer((DataFix)new ColorlessShulkerEntityFix(schema50, false));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  532 */     builder.addFixer(BlockNameFix.create(schema50, "Colorless shulker block fixer", id -> Objects.equals(IdentifierNormalizingSchema.normalize(id), "minecraft:purple_shulker_box") ? "minecraft:shulker_box" : id));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  539 */     builder.addFixer(ItemNameFix.create(schema50, "Colorless shulker item fixer", id -> Objects.equals(IdentifierNormalizingSchema.normalize(id), "minecraft:purple_shulker_box") ? "minecraft:shulker_box" : id));
/*      */ 
/*      */     
/*  542 */     Schema schema51 = builder.addSchema(1475, EMPTY_IDENTIFIER_NORMALIZE);
/*      */ 
/*      */     
/*  545 */     builder.addFixer(BlockNameFix.create(schema51, "Flowing fixer", replacing((Map<String, String>)ImmutableMap.of("minecraft:flowing_water", "minecraft:water", "minecraft:flowing_lava", "minecraft:lava"))));
/*      */ 
/*      */     
/*  548 */     Schema schema52 = builder.addSchema(1480, EMPTY_IDENTIFIER_NORMALIZE);
/*  549 */     builder.addFixer(BlockNameFix.create(schema52, "Rename coral blocks", replacing(LegacyCoralBlockMapping.MAP)));
/*  550 */     builder.addFixer(ItemNameFix.create(schema52, "Rename coral items", replacing(LegacyCoralBlockMapping.MAP)));
/*  551 */     Schema schema53 = builder.addSchema(1481, net.minecraft.datafixer.schema.Schema1481::new);
/*  552 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema53, "Add conduit", TypeReferences.BLOCK_ENTITY));
/*  553 */     Schema schema54 = builder.addSchema(1483, net.minecraft.datafixer.schema.Schema1483::new);
/*  554 */     builder.addFixer((DataFix)new EntityPufferfishRenameFix(schema54, true));
/*  555 */     builder.addFixer(ItemNameFix.create(schema54, "Rename pufferfish egg item", replacing(EntityPufferfishRenameFix.RENAMED_FISH)));
/*  556 */     Schema schema55 = builder.addSchema(1484, EMPTY_IDENTIFIER_NORMALIZE);
/*  557 */     builder.addFixer(ItemNameFix.create(schema55, "Rename seagrass items", replacing((Map<String, String>)ImmutableMap.of("minecraft:sea_grass", "minecraft:seagrass", "minecraft:tall_sea_grass", "minecraft:tall_seagrass"))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  564 */     builder.addFixer(BlockNameFix.create(schema55, "Rename seagrass blocks", replacing((Map<String, String>)ImmutableMap.of("minecraft:sea_grass", "minecraft:seagrass", "minecraft:tall_sea_grass", "minecraft:tall_seagrass"))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  571 */     builder.addFixer((DataFix)new HeightmapRenamingFix(schema55, false));
/*  572 */     Schema schema56 = builder.addSchema(1486, net.minecraft.datafixer.schema.Schema1486::new);
/*  573 */     builder.addFixer((DataFix)new EntityCodSalmonFix(schema56, true));
/*  574 */     builder.addFixer(ItemNameFix.create(schema56, "Rename cod/salmon egg items", replacing(EntityCodSalmonFix.SPAWN_EGGS)));
/*  575 */     Schema schema57 = builder.addSchema(1487, EMPTY_IDENTIFIER_NORMALIZE);
/*  576 */     builder.addFixer(ItemNameFix.create(schema57, "Rename prismarine_brick(s)_* blocks", replacing((Map<String, String>)ImmutableMap.of("minecraft:prismarine_bricks_slab", "minecraft:prismarine_brick_slab", "minecraft:prismarine_bricks_stairs", "minecraft:prismarine_brick_stairs"))));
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
/*  587 */     builder.addFixer(BlockNameFix.create(schema57, "Rename prismarine_brick(s)_* items", replacing((Map<String, String>)ImmutableMap.of("minecraft:prismarine_bricks_slab", "minecraft:prismarine_brick_slab", "minecraft:prismarine_bricks_stairs", "minecraft:prismarine_brick_stairs"))));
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
/*  598 */     Schema schema58 = builder.addSchema(1488, net.minecraft.datafixer.schema.Schema1488::new);
/*  599 */     builder.addFixer(BlockNameFix.create(schema58, "Rename kelp/kelptop", replacing((Map<String, String>)ImmutableMap.of("minecraft:kelp_top", "minecraft:kelp", "minecraft:kelp", "minecraft:kelp_plant"))));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  604 */     builder.addFixer(ItemNameFix.create(schema58, "Rename kelptop", replacing("minecraft:kelp_top", "minecraft:kelp")));
/*  605 */     builder.addFixer((DataFix)new ChoiceWriteReadFix(schema58, true, "Command block block entity custom name fix", TypeReferences.BLOCK_ENTITY, "minecraft:command_block")
/*      */         {
/*      */           protected <T> Dynamic<T> transform(Dynamic<T> data)
/*      */           {
/*  609 */             return BlockEntityCustomNameToTextFix.fixCustomName(data);
/*      */           }
/*      */         });
/*      */     
/*  613 */     builder.addFixer(new DataFix(schema58, false)
/*      */         {
/*      */           protected TypeRewriteRule makeRule()
/*      */           {
/*  617 */             Type<?> type = getInputSchema().getType(TypeReferences.ENTITY);
/*  618 */             OpticFinder<String> opticFinder = DSL.fieldFinder("id", IdentifierNormalizingSchema.getIdentifierType());
/*  619 */             OpticFinder<?> opticFinder2 = type.findField("CustomName");
/*  620 */             OpticFinder<Pair<String, String>> opticFinder3 = DSL.typeFinder(getInputSchema().getType(TypeReferences.TEXT_COMPONENT));
/*  621 */             return fixTypeEverywhereTyped("Command block minecart custom name fix", type, typed -> {
/*      */                   String string = typed.getOptional(opticFinder).orElse("");
/*      */ 
/*      */ 
/*      */ 
/*      */                   
/*      */                   return !"minecraft:commandblock_minecart".equals(string) ? typed : typed.updateTyped(opticFinder2, ());
/*      */                 });
/*      */           }
/*      */         });
/*      */ 
/*      */ 
/*      */     
/*  634 */     builder.addFixer((DataFix)new IglooMetadataRemovalFix(schema58, false));
/*  635 */     Schema schema59 = builder.addSchema(1490, EMPTY_IDENTIFIER_NORMALIZE);
/*  636 */     builder.addFixer(BlockNameFix.create(schema59, "Rename melon_block", replacing("minecraft:melon_block", "minecraft:melon")));
/*  637 */     builder.addFixer(ItemNameFix.create(schema59, "Rename melon_block/melon/speckled_melon", replacing((Map<String, String>)ImmutableMap.of("minecraft:melon_block", "minecraft:melon", "minecraft:melon", "minecraft:melon_slice", "minecraft:speckled_melon", "minecraft:glistering_melon_slice"))));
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
/*  648 */     Schema schema60 = builder.addSchema(1492, EMPTY_IDENTIFIER_NORMALIZE);
/*  649 */     builder.addFixer((DataFix)new ChunkStructuresTemplateRenameFix(schema60, false));
/*  650 */     Schema schema61 = builder.addSchema(1494, EMPTY_IDENTIFIER_NORMALIZE);
/*  651 */     builder.addFixer((DataFix)new ItemStackEnchantmentFix(schema61, false));
/*  652 */     Schema schema62 = builder.addSchema(1496, EMPTY_IDENTIFIER_NORMALIZE);
/*  653 */     builder.addFixer((DataFix)new LeavesFix(schema62, false));
/*  654 */     Schema schema63 = builder.addSchema(1500, EMPTY_IDENTIFIER_NORMALIZE);
/*  655 */     builder.addFixer((DataFix)new BlockEntityKeepPackedFix(schema63, false));
/*  656 */     Schema schema64 = builder.addSchema(1501, EMPTY_IDENTIFIER_NORMALIZE);
/*  657 */     builder.addFixer((DataFix)new AdvancementsFix(schema64, false));
/*  658 */     Schema schema65 = builder.addSchema(1502, EMPTY_IDENTIFIER_NORMALIZE);
/*  659 */     builder.addFixer((DataFix)new GameEventRenamesFix(schema65, "Recipes fix", TypeReferences.RECIPE, replacing(FlatteningRecipeMapping.RECIPES)));
/*  660 */     Schema schema66 = builder.addSchema(1506, EMPTY_IDENTIFIER_NORMALIZE);
/*  661 */     builder.addFixer((DataFix)new LevelDataGeneratorOptionsFix(schema66, false));
/*  662 */     Schema schema67 = builder.addSchema(1510, net.minecraft.datafixer.schema.Schema1510::new);
/*  663 */     builder.addFixer(BlockNameFix.create(schema67, "Block renamening fix", replacing(EntityTheRenameningBlockFix.BLOCKS)));
/*  664 */     builder.addFixer(ItemNameFix.create(schema67, "Item renamening fix", replacing(EntityTheRenameningBlockFix.ITEMS)));
/*  665 */     builder.addFixer((DataFix)new GameEventRenamesFix(schema67, "Recipes renamening fix", TypeReferences.RECIPE, replacing(WoodRecipeMapping.RECIPES)));
/*  666 */     builder.addFixer((DataFix)new EntityTheRenameningBlockFix(schema67, true));
/*  667 */     builder.addFixer((DataFix)new StatsRenameFix(schema67, "SwimStatsRenameFix", (Map)ImmutableMap.of("minecraft:swim_one_cm", "minecraft:walk_on_water_one_cm", "minecraft:dive_one_cm", "minecraft:walk_under_water_one_cm")));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  674 */     Schema schema68 = builder.addSchema(1514, EMPTY_IDENTIFIER_NORMALIZE);
/*  675 */     builder.addFixer((DataFix)new DisplayNameFix(schema68, "ObjectiveDisplayNameFix", TypeReferences.OBJECTIVE));
/*  676 */     builder.addFixer((DataFix)new DisplayNameFix(schema68, "TeamDisplayNameFix", TypeReferences.TEAM));
/*  677 */     builder.addFixer((DataFix)new ObjectiveRenderTypeFix(schema68));
/*  678 */     Schema schema69 = builder.addSchema(1515, EMPTY_IDENTIFIER_NORMALIZE);
/*  679 */     builder.addFixer(BlockNameFix.create(schema69, "Rename coral fan blocks", replacing(LegacyCoralFanBlockMapping.MAP)));
/*  680 */     Schema schema70 = builder.addSchema(1624, EMPTY_IDENTIFIER_NORMALIZE);
/*  681 */     builder.addFixer((DataFix)new AddTrappedChestFix(schema70, false));
/*  682 */     Schema schema71 = builder.addSchema(1800, net.minecraft.datafixer.schema.Schema1800::new);
/*  683 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema71, "Added 1.14 mobs fix", TypeReferences.ENTITY));
/*  684 */     builder.addFixer(ItemNameFix.create(schema71, "Rename dye items", replacing(LegacyDyeItemMapping.MAP)));
/*  685 */     Schema schema72 = builder.addSchema(1801, net.minecraft.datafixer.schema.Schema1801::new);
/*  686 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema72, "Added Illager Beast", TypeReferences.ENTITY));
/*  687 */     Schema schema73 = builder.addSchema(1802, EMPTY_IDENTIFIER_NORMALIZE);
/*  688 */     builder.addFixer(BlockNameFix.create(schema73, "Rename sign blocks & stone slabs", replacing((Map<String, String>)ImmutableMap.of("minecraft:stone_slab", "minecraft:smooth_stone_slab", "minecraft:sign", "minecraft:oak_sign", "minecraft:wall_sign", "minecraft:oak_wall_sign"))));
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
/*  699 */     builder.addFixer(ItemNameFix.create(schema73, "Rename sign item & stone slabs", replacing((Map<String, String>)ImmutableMap.of("minecraft:stone_slab", "minecraft:smooth_stone_slab", "minecraft:sign", "minecraft:oak_sign"))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  706 */     Schema schema74 = builder.addSchema(1803, EMPTY_IDENTIFIER_NORMALIZE);
/*  707 */     builder.addFixer((DataFix)new ItemLoreToTextFix(schema74));
/*  708 */     Schema schema75 = builder.addSchema(1904, net.minecraft.datafixer.schema.Schema1904::new);
/*  709 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema75, "Added Cats", TypeReferences.ENTITY));
/*  710 */     builder.addFixer((DataFix)new EntityCatSplitFix(schema75, false));
/*  711 */     Schema schema76 = builder.addSchema(1905, EMPTY_IDENTIFIER_NORMALIZE);
/*  712 */     builder.addFixer((DataFix)new ChunkStatusFix(schema76, false));
/*  713 */     Schema schema77 = builder.addSchema(1906, net.minecraft.datafixer.schema.Schema1906::new);
/*  714 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema77, "Add POI Blocks", TypeReferences.BLOCK_ENTITY));
/*  715 */     Schema schema78 = builder.addSchema(1909, net.minecraft.datafixer.schema.Schema1909::new);
/*  716 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema78, "Add jigsaw", TypeReferences.BLOCK_ENTITY));
/*  717 */     Schema schema79 = builder.addSchema(1911, EMPTY_IDENTIFIER_NORMALIZE);
/*  718 */     builder.addFixer((DataFix)new ChunkStatusFix2(schema79, false));
/*  719 */     Schema schema80 = builder.addSchema(1914, EMPTY_IDENTIFIER_NORMALIZE);
/*  720 */     builder.addFixer((DataFix)new WeaponsmithChestLootTableFix(schema80, false));
/*  721 */     Schema schema81 = builder.addSchema(1917, EMPTY_IDENTIFIER_NORMALIZE);
/*  722 */     builder.addFixer((DataFix)new CatTypeFix(schema81, false));
/*  723 */     Schema schema82 = builder.addSchema(1918, EMPTY_IDENTIFIER_NORMALIZE);
/*  724 */     builder.addFixer((DataFix)new VillagerProfessionFix(schema82, "minecraft:villager"));
/*  725 */     builder.addFixer((DataFix)new VillagerProfessionFix(schema82, "minecraft:zombie_villager"));
/*  726 */     Schema schema83 = builder.addSchema(1920, net.minecraft.datafixer.schema.Schema1920::new);
/*  727 */     builder.addFixer((DataFix)new NewVillageFix(schema83, false));
/*  728 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema83, "Add campfire", TypeReferences.BLOCK_ENTITY));
/*  729 */     Schema schema84 = builder.addSchema(1925, EMPTY_IDENTIFIER_NORMALIZE);
/*  730 */     builder.addFixer((DataFix)new MapIdFix(schema84));
/*  731 */     Schema schema85 = builder.addSchema(1928, net.minecraft.datafixer.schema.Schema1928::new);
/*  732 */     builder.addFixer((DataFix)new EntityRavagerRenameFix(schema85, true));
/*  733 */     builder.addFixer(ItemNameFix.create(schema85, "Rename ravager egg item", replacing(EntityRavagerRenameFix.ITEMS)));
/*  734 */     Schema schema86 = builder.addSchema(1929, net.minecraft.datafixer.schema.Schema1929::new);
/*  735 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema86, "Add Wandering Trader and Trader Llama", TypeReferences.ENTITY));
/*  736 */     Schema schema87 = builder.addSchema(1931, net.minecraft.datafixer.schema.Schema1931::new);
/*  737 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema87, "Added Fox", TypeReferences.ENTITY));
/*  738 */     Schema schema88 = builder.addSchema(1936, EMPTY_IDENTIFIER_NORMALIZE);
/*  739 */     builder.addFixer((DataFix)new OptionsAddTextBackgroundFix(schema88, false));
/*  740 */     Schema schema89 = builder.addSchema(1946, EMPTY_IDENTIFIER_NORMALIZE);
/*  741 */     builder.addFixer((DataFix)new PointOfInterestReorganizationFix(schema89, false));
/*  742 */     Schema schema90 = builder.addSchema(1948, EMPTY_IDENTIFIER_NORMALIZE);
/*  743 */     builder.addFixer((DataFix)new OminousBannerItemRenameFix(schema90));
/*  744 */     Schema schema91 = builder.addSchema(1953, EMPTY_IDENTIFIER_NORMALIZE);
/*  745 */     builder.addFixer((DataFix)new OminousBannerBlockEntityRenameFix(schema91, false));
/*  746 */     Schema schema92 = builder.addSchema(1955, EMPTY_IDENTIFIER_NORMALIZE);
/*  747 */     builder.addFixer((DataFix)new VillagerExperienceRebuildFix(schema92, false));
/*  748 */     builder.addFixer((DataFix)new ZombieVillagerXpRebuildFix(schema92, false));
/*  749 */     Schema schema93 = builder.addSchema(1961, EMPTY_IDENTIFIER_NORMALIZE);
/*  750 */     builder.addFixer((DataFix)new ChunkLightRemoveFix(schema93, false));
/*  751 */     Schema schema94 = builder.addSchema(1963, EMPTY_IDENTIFIER_NORMALIZE);
/*  752 */     builder.addFixer((DataFix)new RemoveGolemGossipFix(schema94, false));
/*  753 */     Schema schema95 = builder.addSchema(2100, net.minecraft.datafixer.schema.Schema2100::new);
/*  754 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema95, "Added Bee and Bee Stinger", TypeReferences.ENTITY));
/*  755 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema95, "Add beehive", TypeReferences.BLOCK_ENTITY));
/*  756 */     builder.addFixer((DataFix)new GameEventRenamesFix(schema95, "Rename sugar recipe", TypeReferences.RECIPE, replacing("minecraft:sugar", "minecraft:sugar_from_sugar_cane")));
/*      */ 
/*      */     
/*  759 */     builder.addFixer((DataFix)new AdvancementRenameFix(schema95, false, "Rename sugar recipe advancement", replacing("minecraft:recipes/misc/sugar", "minecraft:recipes/misc/sugar_from_sugar_cane")));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  764 */     Schema schema96 = builder.addSchema(2202, EMPTY_IDENTIFIER_NORMALIZE);
/*  765 */     builder.addFixer((DataFix)new BiomeFormatFix(schema96, false));
/*  766 */     Schema schema97 = builder.addSchema(2209, EMPTY_IDENTIFIER_NORMALIZE);
/*  767 */     UnaryOperator<String> unaryOperator = replacing("minecraft:bee_hive", "minecraft:beehive");
/*  768 */     builder.addFixer(ItemNameFix.create(schema97, "Rename bee_hive item to beehive", unaryOperator));
/*  769 */     builder.addFixer((DataFix)new PointOfInterestRenameFix(schema97, "Rename bee_hive poi to beehive", unaryOperator));
/*  770 */     builder.addFixer(BlockNameFix.create(schema97, "Rename bee_hive block to beehive", unaryOperator));
/*  771 */     Schema schema98 = builder.addSchema(2211, EMPTY_IDENTIFIER_NORMALIZE);
/*  772 */     builder.addFixer((DataFix)new StructureReferenceFix(schema98, false));
/*  773 */     Schema schema99 = builder.addSchema(2218, EMPTY_IDENTIFIER_NORMALIZE);
/*  774 */     builder.addFixer((DataFix)new RemovePoiValidTagFix(schema99, false));
/*  775 */     Schema schema100 = builder.addSchema(2501, net.minecraft.datafixer.schema.Schema2501::new);
/*  776 */     builder.addFixer((DataFix)new FurnaceRecipesFix(schema100, true));
/*  777 */     Schema schema101 = builder.addSchema(2502, net.minecraft.datafixer.schema.Schema2502::new);
/*  778 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema101, "Added Hoglin", TypeReferences.ENTITY));
/*  779 */     Schema schema102 = builder.addSchema(2503, EMPTY_IDENTIFIER_NORMALIZE);
/*  780 */     builder.addFixer((DataFix)new WallPropertyFix(schema102, false));
/*  781 */     builder.addFixer((DataFix)new AdvancementRenameFix(schema102, false, "Composter category change", replacing("minecraft:recipes/misc/composter", "minecraft:recipes/decorations/composter")));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  786 */     Schema schema103 = builder.addSchema(2505, net.minecraft.datafixer.schema.Schema2505::new);
/*  787 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema103, "Added Piglin", TypeReferences.ENTITY));
/*  788 */     builder.addFixer((DataFix)new MemoryExpiryDataFix(schema103, "minecraft:villager"));
/*  789 */     Schema schema104 = builder.addSchema(2508, EMPTY_IDENTIFIER_NORMALIZE);
/*  790 */     builder.addFixer(ItemNameFix.create(schema104, "Renamed fungi items to fungus", replacing((Map<String, String>)ImmutableMap.of("minecraft:warped_fungi", "minecraft:warped_fungus", "minecraft:crimson_fungi", "minecraft:crimson_fungus"))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  797 */     builder.addFixer(BlockNameFix.create(schema104, "Renamed fungi blocks to fungus", replacing((Map<String, String>)ImmutableMap.of("minecraft:warped_fungi", "minecraft:warped_fungus", "minecraft:crimson_fungi", "minecraft:crimson_fungus"))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  804 */     Schema schema105 = builder.addSchema(2509, net.minecraft.datafixer.schema.Schema2509::new);
/*  805 */     builder.addFixer((DataFix)new EntityZombifiedPiglinRenameFix(schema105));
/*  806 */     builder.addFixer(ItemNameFix.create(schema105, "Rename zombie pigman egg item", replacing(EntityZombifiedPiglinRenameFix.RENAMES)));
/*  807 */     Schema schema106 = builder.addSchema(2511, EMPTY_IDENTIFIER_NORMALIZE);
/*  808 */     builder.addFixer((DataFix)new EntityProjectileOwnerFix(schema106));
/*  809 */     Schema schema107 = builder.addSchema(2511, 1, net.minecraft.datafixer.schema.Schema2511_1::new);
/*  810 */     builder.addFixer((DataFix)new TypeChangeFix(schema107, "SplashPotionItemFieldRenameFix", TypeReferences.ENTITY, "minecraft:potion"));
/*  811 */     Schema schema108 = builder.addSchema(2514, EMPTY_IDENTIFIER_NORMALIZE);
/*  812 */     builder.addFixer((DataFix)new EntityUuidFix(schema108));
/*  813 */     builder.addFixer((DataFix)new BlockEntityUuidFix(schema108));
/*  814 */     builder.addFixer((DataFix)new PlayerUuidFix(schema108));
/*  815 */     builder.addFixer((DataFix)new WorldUuidFix(schema108));
/*  816 */     builder.addFixer((DataFix)new PersistentStateUuidFix(schema108));
/*  817 */     builder.addFixer((DataFix)new ItemStackUuidFix(schema108));
/*  818 */     Schema schema109 = builder.addSchema(2516, EMPTY_IDENTIFIER_NORMALIZE);
/*  819 */     builder.addFixer((DataFix)new VillagerGossipFix(schema109, "minecraft:villager"));
/*  820 */     builder.addFixer((DataFix)new VillagerGossipFix(schema109, "minecraft:zombie_villager"));
/*  821 */     Schema schema110 = builder.addSchema(2518, EMPTY_IDENTIFIER_NORMALIZE);
/*  822 */     builder.addFixer((DataFix)new JigsawPropertiesFix(schema110, false));
/*  823 */     builder.addFixer((DataFix)new JigsawRotationFix(schema110));
/*  824 */     Schema schema111 = builder.addSchema(2519, net.minecraft.datafixer.schema.Schema2519::new);
/*  825 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema111, "Added Strider", TypeReferences.ENTITY));
/*  826 */     Schema schema112 = builder.addSchema(2522, net.minecraft.datafixer.schema.Schema2522::new);
/*  827 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema112, "Added Zoglin", TypeReferences.ENTITY));
/*  828 */     Schema schema113 = builder.addSchema(2523, EMPTY_IDENTIFIER_NORMALIZE);
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  833 */     builder.addFixer((DataFix)new RenameEntityAttributesFix(schema113, "Attribute renames", replacingRaw((Map<String, String>)ImmutableMap.builder()
/*      */             
/*  835 */             .put("generic.maxHealth", "minecraft:generic.max_health")
/*  836 */             .put("Max Health", "minecraft:generic.max_health")
/*  837 */             .put("zombie.spawnReinforcements", "minecraft:zombie.spawn_reinforcements")
/*  838 */             .put("Spawn Reinforcements Chance", "minecraft:zombie.spawn_reinforcements")
/*  839 */             .put("horse.jumpStrength", "minecraft:horse.jump_strength")
/*  840 */             .put("Jump Strength", "minecraft:horse.jump_strength")
/*  841 */             .put("generic.followRange", "minecraft:generic.follow_range")
/*  842 */             .put("Follow Range", "minecraft:generic.follow_range")
/*  843 */             .put("generic.knockbackResistance", "minecraft:generic.knockback_resistance")
/*  844 */             .put("Knockback Resistance", "minecraft:generic.knockback_resistance")
/*  845 */             .put("generic.movementSpeed", "minecraft:generic.movement_speed")
/*  846 */             .put("Movement Speed", "minecraft:generic.movement_speed")
/*  847 */             .put("generic.flyingSpeed", "minecraft:generic.flying_speed")
/*  848 */             .put("Flying Speed", "minecraft:generic.flying_speed")
/*  849 */             .put("generic.attackDamage", "minecraft:generic.attack_damage")
/*  850 */             .put("generic.attackKnockback", "minecraft:generic.attack_knockback")
/*  851 */             .put("generic.attackSpeed", "minecraft:generic.attack_speed")
/*  852 */             .put("generic.armorToughness", "minecraft:generic.armor_toughness")
/*  853 */             .build())));
/*      */ 
/*      */ 
/*      */     
/*  857 */     Schema schema114 = builder.addSchema(2527, EMPTY_IDENTIFIER_NORMALIZE);
/*  858 */     builder.addFixer((DataFix)new BitStorageAlignFix(schema114));
/*  859 */     Schema schema115 = builder.addSchema(2528, EMPTY_IDENTIFIER_NORMALIZE);
/*  860 */     builder.addFixer(ItemNameFix.create(schema115, "Rename soul fire torch and soul fire lantern", replacing((Map<String, String>)ImmutableMap.of("minecraft:soul_fire_torch", "minecraft:soul_torch", "minecraft:soul_fire_lantern", "minecraft:soul_lantern"))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  867 */     builder.addFixer(BlockNameFix.create(schema115, "Rename soul fire torch and soul fire lantern", replacing((Map<String, String>)ImmutableMap.of("minecraft:soul_fire_torch", "minecraft:soul_torch", "minecraft:soul_fire_wall_torch", "minecraft:soul_wall_torch", "minecraft:soul_fire_lantern", "minecraft:soul_lantern"))));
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
/*  883 */     Schema schema116 = builder.addSchema(2529, EMPTY_IDENTIFIER_NORMALIZE);
/*  884 */     builder.addFixer((DataFix)new StriderGravityFix(schema116, false));
/*  885 */     Schema schema117 = builder.addSchema(2531, EMPTY_IDENTIFIER_NORMALIZE);
/*  886 */     builder.addFixer((DataFix)new RedstoneConnectionsFix(schema117));
/*  887 */     Schema schema118 = builder.addSchema(2533, EMPTY_IDENTIFIER_NORMALIZE);
/*  888 */     builder.addFixer((DataFix)new VillagerFollowRangeFix(schema118));
/*  889 */     Schema schema119 = builder.addSchema(2535, EMPTY_IDENTIFIER_NORMALIZE);
/*  890 */     builder.addFixer((DataFix)new EntityShulkerRotationFix(schema119));
/*  891 */     Schema schema120 = builder.addSchema(2537, EMPTY_IDENTIFIER_NORMALIZE);
/*  892 */     builder.addFixer((DataFix)new LegacyDimensionFix(schema120));
/*  893 */     Schema schema121 = builder.addSchema(2538, EMPTY_IDENTIFIER_NORMALIZE);
/*  894 */     builder.addFixer((DataFix)new LevelLegacyWorldGenSettingsFix(schema121));
/*  895 */     Schema schema122 = builder.addSchema(2550, EMPTY_IDENTIFIER_NORMALIZE);
/*  896 */     builder.addFixer((DataFix)new StructureSeparationDataFix(schema122));
/*  897 */     Schema schema123 = builder.addSchema(2551, net.minecraft.datafixer.schema.Schema2551::new);
/*  898 */     builder.addFixer((DataFix)new WriteAndReadFix(schema123, "add types to WorldGenData", TypeReferences.WORLD_GEN_SETTINGS));
/*  899 */     Schema schema124 = builder.addSchema(2552, EMPTY_IDENTIFIER_NORMALIZE);
/*  900 */     builder.addFixer((DataFix)new GameEventRenamesFix(schema124, "Nether biome rename", TypeReferences.BIOME, replacing("minecraft:nether", "minecraft:nether_wastes")));
/*  901 */     Schema schema125 = builder.addSchema(2553, EMPTY_IDENTIFIER_NORMALIZE);
/*  902 */     builder.addFixer((DataFix)new GameEventRenamesFix(schema125, "Biomes fix", TypeReferences.BIOME, replacing(FlatteningBiomeMapping.RENAMED_BIOMES)));
/*  903 */     Schema schema126 = builder.addSchema(2558, EMPTY_IDENTIFIER_NORMALIZE);
/*  904 */     builder.addFixer((DataFix)new MissingDimensionFix(schema126, false));
/*  905 */     builder.addFixer((DataFix)new OptionFix(schema126, false, "Rename swapHands setting", "key_key.swapHands", "key_key.swapOffhand"));
/*  906 */     Schema schema127 = builder.addSchema(2568, net.minecraft.datafixer.schema.Schema2568::new);
/*  907 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema127, "Added Piglin Brute", TypeReferences.ENTITY));
/*  908 */     Schema schema128 = builder.addSchema(2571, net.minecraft.datafixer.schema.Schema2571::new);
/*  909 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema128, "Added Goat", TypeReferences.ENTITY));
/*  910 */     Schema schema129 = builder.addSchema(2679, EMPTY_IDENTIFIER_NORMALIZE);
/*  911 */     builder.addFixer((DataFix)new CauldronRenameFix(schema129, false));
/*  912 */     Schema schema130 = builder.addSchema(2680, EMPTY_IDENTIFIER_NORMALIZE);
/*  913 */     builder.addFixer(ItemNameFix.create(schema130, "Renamed grass path item to dirt path", replacing("minecraft:grass_path", "minecraft:dirt_path")));
/*  914 */     builder.addFixer(BlockNameFix.create(schema130, "Renamed grass path block to dirt path", replacing("minecraft:grass_path", "minecraft:dirt_path")));
/*  915 */     Schema schema131 = builder.addSchema(2684, net.minecraft.datafixer.schema.Schema2684::new);
/*  916 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema131, "Added Sculk Sensor", TypeReferences.BLOCK_ENTITY));
/*  917 */     Schema schema132 = builder.addSchema(2686, net.minecraft.datafixer.schema.Schema2686::new);
/*  918 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema132, "Added Axolotl", TypeReferences.ENTITY));
/*  919 */     Schema schema133 = builder.addSchema(2688, net.minecraft.datafixer.schema.Schema2688::new);
/*  920 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema133, "Added Glow Squid", TypeReferences.ENTITY));
/*  921 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema133, "Added Glow Item Frame", TypeReferences.ENTITY));
/*  922 */     Schema schema134 = builder.addSchema(2690, EMPTY_IDENTIFIER_NORMALIZE);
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
/*  944 */     ImmutableMap<String, String> immutableMap = ImmutableMap.builder().put("minecraft:weathered_copper_block", "minecraft:oxidized_copper_block").put("minecraft:semi_weathered_copper_block", "minecraft:weathered_copper_block").put("minecraft:lightly_weathered_copper_block", "minecraft:exposed_copper_block").put("minecraft:weathered_cut_copper", "minecraft:oxidized_cut_copper").put("minecraft:semi_weathered_cut_copper", "minecraft:weathered_cut_copper").put("minecraft:lightly_weathered_cut_copper", "minecraft:exposed_cut_copper").put("minecraft:weathered_cut_copper_stairs", "minecraft:oxidized_cut_copper_stairs").put("minecraft:semi_weathered_cut_copper_stairs", "minecraft:weathered_cut_copper_stairs").put("minecraft:lightly_weathered_cut_copper_stairs", "minecraft:exposed_cut_copper_stairs").put("minecraft:weathered_cut_copper_slab", "minecraft:oxidized_cut_copper_slab").put("minecraft:semi_weathered_cut_copper_slab", "minecraft:weathered_cut_copper_slab").put("minecraft:lightly_weathered_cut_copper_slab", "minecraft:exposed_cut_copper_slab").put("minecraft:waxed_semi_weathered_copper", "minecraft:waxed_weathered_copper").put("minecraft:waxed_lightly_weathered_copper", "minecraft:waxed_exposed_copper").put("minecraft:waxed_semi_weathered_cut_copper", "minecraft:waxed_weathered_cut_copper").put("minecraft:waxed_lightly_weathered_cut_copper", "minecraft:waxed_exposed_cut_copper").put("minecraft:waxed_semi_weathered_cut_copper_stairs", "minecraft:waxed_weathered_cut_copper_stairs").put("minecraft:waxed_lightly_weathered_cut_copper_stairs", "minecraft:waxed_exposed_cut_copper_stairs").put("minecraft:waxed_semi_weathered_cut_copper_slab", "minecraft:waxed_weathered_cut_copper_slab").put("minecraft:waxed_lightly_weathered_cut_copper_slab", "minecraft:waxed_exposed_cut_copper_slab").build();
/*  945 */     builder.addFixer(ItemNameFix.create(schema134, "Renamed copper block items to new oxidized terms", replacing((Map<String, String>)immutableMap)));
/*  946 */     builder.addFixer(BlockNameFix.create(schema134, "Renamed copper blocks to new oxidized terms", replacing((Map<String, String>)immutableMap)));
/*  947 */     Schema schema135 = builder.addSchema(2691, EMPTY_IDENTIFIER_NORMALIZE);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  953 */     ImmutableMap<String, String> immutableMap2 = ImmutableMap.builder().put("minecraft:waxed_copper", "minecraft:waxed_copper_block").put("minecraft:oxidized_copper_block", "minecraft:oxidized_copper").put("minecraft:weathered_copper_block", "minecraft:weathered_copper").put("minecraft:exposed_copper_block", "minecraft:exposed_copper").build();
/*  954 */     builder.addFixer(ItemNameFix.create(schema135, "Rename copper item suffixes", replacing((Map<String, String>)immutableMap2)));
/*  955 */     builder.addFixer(BlockNameFix.create(schema135, "Rename copper blocks suffixes", replacing((Map<String, String>)immutableMap2)));
/*  956 */     Schema schema136 = builder.addSchema(2693, EMPTY_IDENTIFIER_NORMALIZE);
/*  957 */     builder.addFixer((DataFix)new AddFlagIfNotPresentFix(schema136, TypeReferences.WORLD_GEN_SETTINGS, "has_increased_height_already", false));
/*  958 */     Schema schema137 = builder.addSchema(2696, EMPTY_IDENTIFIER_NORMALIZE);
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
/*  977 */     ImmutableMap<String, String> immutableMap3 = ImmutableMap.builder().put("minecraft:grimstone", "minecraft:deepslate").put("minecraft:grimstone_slab", "minecraft:cobbled_deepslate_slab").put("minecraft:grimstone_stairs", "minecraft:cobbled_deepslate_stairs").put("minecraft:grimstone_wall", "minecraft:cobbled_deepslate_wall").put("minecraft:polished_grimstone", "minecraft:polished_deepslate").put("minecraft:polished_grimstone_slab", "minecraft:polished_deepslate_slab").put("minecraft:polished_grimstone_stairs", "minecraft:polished_deepslate_stairs").put("minecraft:polished_grimstone_wall", "minecraft:polished_deepslate_wall").put("minecraft:grimstone_tiles", "minecraft:deepslate_tiles").put("minecraft:grimstone_tile_slab", "minecraft:deepslate_tile_slab").put("minecraft:grimstone_tile_stairs", "minecraft:deepslate_tile_stairs").put("minecraft:grimstone_tile_wall", "minecraft:deepslate_tile_wall").put("minecraft:grimstone_bricks", "minecraft:deepslate_bricks").put("minecraft:grimstone_brick_slab", "minecraft:deepslate_brick_slab").put("minecraft:grimstone_brick_stairs", "minecraft:deepslate_brick_stairs").put("minecraft:grimstone_brick_wall", "minecraft:deepslate_brick_wall").put("minecraft:chiseled_grimstone", "minecraft:chiseled_deepslate").build();
/*  978 */     builder.addFixer(ItemNameFix.create(schema137, "Renamed grimstone block items to deepslate", replacing((Map<String, String>)immutableMap3)));
/*  979 */     builder.addFixer(BlockNameFix.create(schema137, "Renamed grimstone blocks to deepslate", replacing((Map<String, String>)immutableMap3)));
/*  980 */     Schema schema138 = builder.addSchema(2700, EMPTY_IDENTIFIER_NORMALIZE);
/*  981 */     builder.addFixer(BlockNameFix.create(schema138, "Renamed cave vines blocks", replacing((Map<String, String>)ImmutableMap.of("minecraft:cave_vines_head", "minecraft:cave_vines", "minecraft:cave_vines_body", "minecraft:cave_vines_plant"))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  988 */     Schema schema139 = builder.addSchema(2701, EMPTY_IDENTIFIER_NORMALIZE);
/*  989 */     builder.addFixer((DataFix)new StructureFeatureChildrenPoolElementFix(schema139));
/*  990 */     Schema schema140 = builder.addSchema(2702, EMPTY_IDENTIFIER_NORMALIZE);
/*  991 */     builder.addFixer((DataFix)new ArrowPickupFix(schema140));
/*  992 */     Schema schema141 = builder.addSchema(2704, net.minecraft.datafixer.schema.Schema2704::new);
/*  993 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema141, "Added Goat", TypeReferences.ENTITY));
/*  994 */     Schema schema142 = builder.addSchema(2707, net.minecraft.datafixer.schema.Schema2707::new);
/*  995 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema142, "Added Marker", TypeReferences.ENTITY));
/*  996 */     builder.addFixer((DataFix)new AddFlagIfNotPresentFix(schema142, TypeReferences.WORLD_GEN_SETTINGS, "has_increased_height_already", true));
/*  997 */     Schema schema143 = builder.addSchema(2710, EMPTY_IDENTIFIER_NORMALIZE);
/*  998 */     builder.addFixer((DataFix)new StatsRenameFix(schema143, "Renamed play_one_minute stat to play_time", (Map)ImmutableMap.of("minecraft:play_one_minute", "minecraft:play_time")));
/*      */ 
/*      */     
/* 1001 */     Schema schema144 = builder.addSchema(2717, EMPTY_IDENTIFIER_NORMALIZE);
/* 1002 */     builder.addFixer(ItemNameFix.create(schema144, "Rename azalea_leaves_flowers", replacing((Map<String, String>)ImmutableMap.of("minecraft:azalea_leaves_flowers", "minecraft:flowering_azalea_leaves"))));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1007 */     builder.addFixer(BlockNameFix.create(schema144, "Rename azalea_leaves_flowers items", replacing((Map<String, String>)ImmutableMap.of("minecraft:azalea_leaves_flowers", "minecraft:flowering_azalea_leaves"))));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1012 */     Schema schema145 = builder.addSchema(2825, EMPTY_IDENTIFIER_NORMALIZE);
/* 1013 */     builder.addFixer((DataFix)new AddFlagIfNotPresentFix(schema145, TypeReferences.WORLD_GEN_SETTINGS, "has_increased_height_already", false));
/* 1014 */     Schema schema146 = builder.addSchema(2831, net.minecraft.datafixer.schema.Schema2831::new);
/* 1015 */     builder.addFixer((DataFix)new UntaggedSpawnerFix(schema146));
/* 1016 */     Schema schema147 = builder.addSchema(2832, net.minecraft.datafixer.schema.Schema2832::new);
/* 1017 */     builder.addFixer((DataFix)new WorldGenSettingsHeightAndBiomeFix(schema147));
/* 1018 */     builder.addFixer((DataFix)new ChunkHeightAndBiomeFix(schema147));
/* 1019 */     Schema schema148 = builder.addSchema(2833, EMPTY_IDENTIFIER_NORMALIZE);
/* 1020 */     builder.addFixer((DataFix)new WorldGenSettingsDisallowOldCustomWorldsFix(schema148));
/* 1021 */     Schema schema149 = builder.addSchema(2838, EMPTY_IDENTIFIER_NORMALIZE);
/* 1022 */     builder.addFixer((DataFix)new GameEventRenamesFix(schema149, "Caves and Cliffs biome renames", TypeReferences.BIOME, replacing((Map<String, String>)LegacyBiomeMapping.MAP)));
/* 1023 */     Schema schema150 = builder.addSchema(2841, EMPTY_IDENTIFIER_NORMALIZE);
/* 1024 */     builder.addFixer((DataFix)new ProtoChunkTickListFix(schema150));
/* 1025 */     Schema schema151 = builder.addSchema(2842, net.minecraft.datafixer.schema.Schema2842::new);
/* 1026 */     builder.addFixer((DataFix)new ChunkLevelTagRenameFix(schema151));
/* 1027 */     Schema schema152 = builder.addSchema(2843, EMPTY_IDENTIFIER_NORMALIZE);
/* 1028 */     builder.addFixer((DataFix)new TicksInWrongChunkFix(schema152));
/* 1029 */     builder.addFixer((DataFix)new GameEventRenamesFix(schema152, "Remove Deep Warm Ocean", TypeReferences.BIOME, replacing("minecraft:deep_warm_ocean", "minecraft:warm_ocean")));
/*      */ 
/*      */     
/* 1032 */     Schema schema153 = builder.addSchema(2846, EMPTY_IDENTIFIER_NORMALIZE);
/* 1033 */     builder.addFixer((DataFix)new AdvancementRenameFix(schema153, false, "Rename some C&C part 2 advancements", replacing((Map<String, String>)ImmutableMap.of("minecraft:husbandry/play_jukebox_in_meadows", "minecraft:adventure/play_jukebox_in_meadows", "minecraft:adventure/caves_and_cliff", "minecraft:adventure/fall_from_world_height", "minecraft:adventure/ride_strider_in_overworld_lava", "minecraft:nether/ride_strider_in_overworld_lava"))));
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
/* 1050 */     Schema schema154 = builder.addSchema(2852, EMPTY_IDENTIFIER_NORMALIZE);
/* 1051 */     builder.addFixer((DataFix)new WorldGenSettingsDisallowOldCustomWorldsFix(schema154));
/* 1052 */     Schema schema155 = builder.addSchema(2967, EMPTY_IDENTIFIER_NORMALIZE);
/* 1053 */     builder.addFixer((DataFix)new StructureSettingsFlattenFix(schema155));
/* 1054 */     Schema schema156 = builder.addSchema(2970, EMPTY_IDENTIFIER_NORMALIZE);
/* 1055 */     builder.addFixer((DataFix)new StructuresToConfiguredStructuresFix(schema156));
/* 1056 */     Schema schema157 = builder.addSchema(3076, net.minecraft.datafixer.schema.Schema3076::new);
/* 1057 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema157, "Added Sculk Catalyst", TypeReferences.BLOCK_ENTITY));
/* 1058 */     Schema schema158 = builder.addSchema(3077, EMPTY_IDENTIFIER_NORMALIZE);
/* 1059 */     builder.addFixer((DataFix)new ChunkDeleteIgnoredLightDataFix(schema158));
/* 1060 */     Schema schema159 = builder.addSchema(3078, net.minecraft.datafixer.schema.Schema3078::new);
/* 1061 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema159, "Added Frog", TypeReferences.ENTITY));
/* 1062 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema159, "Added Tadpole", TypeReferences.ENTITY));
/* 1063 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema159, "Added Sculk Shrieker", TypeReferences.BLOCK_ENTITY));
/* 1064 */     Schema schema160 = builder.addSchema(3081, net.minecraft.datafixer.schema.Schema3081::new);
/* 1065 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema160, "Added Warden", TypeReferences.ENTITY));
/* 1066 */     Schema schema161 = builder.addSchema(3082, net.minecraft.datafixer.schema.Schema3082::new);
/* 1067 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema161, "Added Chest Boat", TypeReferences.ENTITY));
/* 1068 */     Schema schema162 = builder.addSchema(3083, net.minecraft.datafixer.schema.Schema3083::new);
/* 1069 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema162, "Added Allay", TypeReferences.ENTITY));
/* 1070 */     Schema schema163 = builder.addSchema(3084, EMPTY_IDENTIFIER_NORMALIZE);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1076 */     builder.addFixer((DataFix)new GameEventRenamesFix(schema163, "game_event_renames_3084", TypeReferences.GAME_EVENT_NAME, replacing((Map<String, String>)ImmutableMap.builder()
/*      */             
/* 1078 */             .put("minecraft:block_press", "minecraft:block_activate")
/* 1079 */             .put("minecraft:block_switch", "minecraft:block_activate")
/* 1080 */             .put("minecraft:block_unpress", "minecraft:block_deactivate")
/* 1081 */             .put("minecraft:block_unswitch", "minecraft:block_deactivate")
/* 1082 */             .put("minecraft:drinking_finish", "minecraft:drink")
/* 1083 */             .put("minecraft:elytra_free_fall", "minecraft:elytra_glide")
/* 1084 */             .put("minecraft:entity_damaged", "minecraft:entity_damage")
/* 1085 */             .put("minecraft:entity_dying", "minecraft:entity_die")
/* 1086 */             .put("minecraft:entity_killed", "minecraft:entity_die")
/* 1087 */             .put("minecraft:mob_interact", "minecraft:entity_interact")
/* 1088 */             .put("minecraft:ravager_roar", "minecraft:entity_roar")
/* 1089 */             .put("minecraft:ring_bell", "minecraft:block_change")
/* 1090 */             .put("minecraft:shulker_close", "minecraft:container_close")
/* 1091 */             .put("minecraft:shulker_open", "minecraft:container_open")
/* 1092 */             .put("minecraft:wolf_shaking", "minecraft:entity_shake")
/* 1093 */             .build())));
/*      */ 
/*      */ 
/*      */     
/* 1097 */     Schema schema164 = builder.addSchema(3086, EMPTY_IDENTIFIER_NORMALIZE);
/* 1098 */     Objects.requireNonNull((Int2ObjectOpenHashMap)Util.make(new Int2ObjectOpenHashMap(), catVariants -> { catVariants.defaultReturnValue("minecraft:tabby"); catVariants.put(0, "minecraft:tabby"); catVariants.put(1, "minecraft:black"); catVariants.put(2, "minecraft:red"); catVariants.put(3, "minecraft:siamese"); catVariants.put(4, "minecraft:british"); catVariants.put(5, "minecraft:calico"); catVariants.put(6, "minecraft:persian"); catVariants.put(7, "minecraft:ragdoll"); catVariants.put(8, "minecraft:white"); catVariants.put(9, "minecraft:jellie"); catVariants.put(10, "minecraft:all_black"); })); builder.addFixer((DataFix)new EntityVariantTypeFix(schema164, "Change cat variant type", TypeReferences.ENTITY, "minecraft:cat", "CatType", (Int2ObjectOpenHashMap)Util.make(new Int2ObjectOpenHashMap(), catVariants -> { catVariants.defaultReturnValue("minecraft:tabby"); catVariants.put(0, "minecraft:tabby"); catVariants.put(1, "minecraft:black"); catVariants.put(2, "minecraft:red"); catVariants.put(3, "minecraft:siamese"); catVariants.put(4, "minecraft:british"); catVariants.put(5, "minecraft:calico"); catVariants.put(6, "minecraft:persian"); catVariants.put(7, "minecraft:ragdoll"); catVariants.put(8, "minecraft:white"); catVariants.put(9, "minecraft:jellie"); catVariants.put(10, "minecraft:all_black"); })::get));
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
/* 1128 */     ImmutableMap<String, String> immutableMap4 = ImmutableMap.builder().put("textures/entity/cat/tabby.png", "minecraft:tabby").put("textures/entity/cat/black.png", "minecraft:black").put("textures/entity/cat/red.png", "minecraft:red").put("textures/entity/cat/siamese.png", "minecraft:siamese").put("textures/entity/cat/british_shorthair.png", "minecraft:british").put("textures/entity/cat/calico.png", "minecraft:calico").put("textures/entity/cat/persian.png", "minecraft:persian").put("textures/entity/cat/ragdoll.png", "minecraft:ragdoll").put("textures/entity/cat/white.png", "minecraft:white").put("textures/entity/cat/jellie.png", "minecraft:jellie").put("textures/entity/cat/all_black.png", "minecraft:all_black").build();
/*      */ 
/*      */     
/* 1131 */     builder.addFixer((DataFix)new AdvancementCriteriaRenameFix(schema164, "Migrate cat variant advancement", "minecraft:husbandry/complete_catalogue", string -> (String)immutableMap.getOrDefault(string, string)));
/*      */ 
/*      */     
/* 1134 */     Schema schema165 = builder.addSchema(3087, EMPTY_IDENTIFIER_NORMALIZE);
/* 1135 */     Objects.requireNonNull((Int2ObjectOpenHashMap)Util.make(new Int2ObjectOpenHashMap(), frogVariants -> { frogVariants.put(0, "minecraft:temperate"); frogVariants.put(1, "minecraft:warm"); frogVariants.put(2, "minecraft:cold"); })); builder.addFixer((DataFix)new EntityVariantTypeFix(schema165, "Change frog variant type", TypeReferences.ENTITY, "minecraft:frog", "Variant", (Int2ObjectOpenHashMap)Util.make(new Int2ObjectOpenHashMap(), frogVariants -> { frogVariants.put(0, "minecraft:temperate"); frogVariants.put(1, "minecraft:warm"); frogVariants.put(2, "minecraft:cold"); })::get));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1144 */     Schema schema166 = builder.addSchema(3090, EMPTY_IDENTIFIER_NORMALIZE);
/* 1145 */     builder.addFixer((DataFix)new RenameEntityNbtKeyFix(schema166, "EntityPaintingFieldsRenameFix", "minecraft:painting", Map.of("Motive", "variant", "Facing", "facing")));
/* 1146 */     Schema schema167 = builder.addSchema(3093, EMPTY_IDENTIFIER_NORMALIZE);
/* 1147 */     builder.addFixer((DataFix)new GoatMissingStateFix(schema167));
/* 1148 */     Schema schema168 = builder.addSchema(3094, EMPTY_IDENTIFIER_NORMALIZE);
/* 1149 */     builder.addFixer((DataFix)new GoatHornIdFix(schema168));
/* 1150 */     Schema schema169 = builder.addSchema(3097, EMPTY_IDENTIFIER_NORMALIZE);
/* 1151 */     builder.addFixer((DataFix)new RemoveFilteredBookTextFix(schema169));
/* 1152 */     builder.addFixer((DataFix)new RemoveFilteredSignTextFix(schema169));
/* 1153 */     Map<String, String> map = Map.of("minecraft:british", "minecraft:british_shorthair");
/* 1154 */     builder.addFixer((DataFix)new RenameVariantsFix(schema169, "Rename british shorthair", TypeReferences.ENTITY, "minecraft:cat", map));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1160 */     builder.addFixer((DataFix)new AdvancementCriteriaRenameFix(schema169, "Migrate cat variant advancement for british shorthair", "minecraft:husbandry/complete_catalogue", string -> (String)map.getOrDefault(string, string)));
/*      */ 
/*      */     
/* 1163 */     Objects.requireNonNull(Set.of("minecraft:unemployed", "minecraft:nitwit")); builder.addFixer((DataFix)new PointOfInterestRemoveFix(schema169, "Remove unpopulated villager PoI types", Set.of("minecraft:unemployed", "minecraft:nitwit")::contains));
/*      */ 
/*      */     
/* 1166 */     Schema schema170 = builder.addSchema(3108, EMPTY_IDENTIFIER_NORMALIZE);
/* 1167 */     builder.addFixer((DataFix)new BlendingDataRemoveFromNetherEndFix(schema170));
/* 1168 */     Schema schema171 = builder.addSchema(3201, EMPTY_IDENTIFIER_NORMALIZE);
/* 1169 */     builder.addFixer((DataFix)new OptionsProgrammerArtFix(schema171));
/* 1170 */     Schema schema172 = builder.addSchema(3202, net.minecraft.datafixer.schema.Schema3202::new);
/* 1171 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema172, "Added Hanging Sign", TypeReferences.BLOCK_ENTITY));
/* 1172 */     Schema schema173 = builder.addSchema(3203, net.minecraft.datafixer.schema.Schema3203::new);
/* 1173 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema173, "Added Camel", TypeReferences.ENTITY));
/* 1174 */     Schema schema174 = builder.addSchema(3204, net.minecraft.datafixer.schema.Schema3204::new);
/* 1175 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema174, "Added Chiseled Bookshelf", TypeReferences.BLOCK_ENTITY));
/* 1176 */     Schema schema175 = builder.addSchema(3209, EMPTY_IDENTIFIER_NORMALIZE);
/* 1177 */     builder.addFixer((DataFix)new ItemInstanceSpawnEggFix(schema175, false, "minecraft:pig_spawn_egg"));
/* 1178 */     Schema schema176 = builder.addSchema(3214, EMPTY_IDENTIFIER_NORMALIZE);
/* 1179 */     builder.addFixer((DataFix)new OptionsAmbientOcclusionFix(schema176));
/* 1180 */     Schema schema177 = builder.addSchema(3319, EMPTY_IDENTIFIER_NORMALIZE);
/* 1181 */     builder.addFixer((DataFix)new OptionsAccessibilityOnboardFix(schema177));
/* 1182 */     Schema schema178 = builder.addSchema(3322, EMPTY_IDENTIFIER_NORMALIZE);
/* 1183 */     builder.addFixer((DataFix)new StatusEffectDurationFix(schema178));
/* 1184 */     Schema schema179 = builder.addSchema(3325, net.minecraft.datafixer.schema.Schema3325::new);
/* 1185 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema179, "Added displays", TypeReferences.ENTITY));
/* 1186 */     Schema schema180 = builder.addSchema(3326, net.minecraft.datafixer.schema.Schema3326::new);
/* 1187 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema180, "Added Sniffer", TypeReferences.ENTITY));
/* 1188 */     Schema schema181 = builder.addSchema(3327, net.minecraft.datafixer.schema.Schema3327::new);
/* 1189 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema181, "Archaeology", TypeReferences.BLOCK_ENTITY));
/* 1190 */     Schema schema182 = builder.addSchema(3328, net.minecraft.datafixer.schema.Schema3328::new);
/* 1191 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema182, "Added interaction", TypeReferences.ENTITY));
/* 1192 */     Schema schema183 = builder.addSchema(3438, net.minecraft.datafixer.schema.Schema3438::new);
/* 1193 */     builder.addFixer(RenameBlockEntityFix.create(schema183, "Rename Suspicious Sand to Brushable Block", replacing("minecraft:suspicious_sand", "minecraft:brushable_block")));
/*      */ 
/*      */     
/* 1196 */     builder.addFixer((DataFix)new EntityBrushableBlockFieldsRenameFix(schema183));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1201 */     builder.addFixer(ItemNameFix.create(schema183, "Pottery shard renaming", replacing(
/* 1202 */             (Map<String, String>)ImmutableMap.of("minecraft:pottery_shard_archer", "minecraft:archer_pottery_shard", "minecraft:pottery_shard_prize", "minecraft:prize_pottery_shard", "minecraft:pottery_shard_arms_up", "minecraft:arms_up_pottery_shard", "minecraft:pottery_shard_skull", "minecraft:skull_pottery_shard"))));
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
/* 1215 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema183, "Added calibrated sculk sensor", TypeReferences.BLOCK_ENTITY));
/* 1216 */     Schema schema184 = builder.addSchema(3439, net.minecraft.datafixer.schema.Schema3439::new);
/* 1217 */     builder.addFixer((DataFix)new UpdateSignTextFormatFix(schema184, "Updated sign text format for Signs", "minecraft:sign"));
/* 1218 */     Schema schema185 = builder.addSchema(3439, 1, net.minecraft.datafixer.schema.Schema3439_1::new);
/* 1219 */     builder.addFixer((DataFix)new UpdateSignTextFormatFix(schema185, "Updated sign text format for Hanging Signs", "minecraft:hanging_sign"));
/* 1220 */     Schema schema186 = builder.addSchema(3440, EMPTY_IDENTIFIER_NORMALIZE);
/* 1221 */     builder.addFixer((DataFix)new GameEventRenamesFix(schema186, "Replace experimental 1.20 overworld", TypeReferences.MULTI_NOISE_BIOME_SOURCE_PARAMETER_LIST, replacing("minecraft:overworld_update_1_20", "minecraft:overworld")));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1229 */     builder.addFixer((DataFix)new RemoveFeatureTogglesFix(schema186, "Remove 1.20 feature toggle", Set.of("minecraft:update_1_20")));
/* 1230 */     Schema schema187 = builder.addSchema(3447, EMPTY_IDENTIFIER_NORMALIZE);
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1235 */     builder.addFixer(ItemNameFix.create(schema187, "Pottery shard item renaming to Pottery sherd", replacing(
/* 1236 */             (Map<String, String>)Stream.<String>of(new String[] {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */                 
/*      */                 "minecraft:angler_pottery_shard", "minecraft:archer_pottery_shard", "minecraft:arms_up_pottery_shard", "minecraft:blade_pottery_shard", "minecraft:brewer_pottery_shard", "minecraft:burn_pottery_shard", "minecraft:danger_pottery_shard", "minecraft:explorer_pottery_shard", "minecraft:friend_pottery_shard", "minecraft:heart_pottery_shard",
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */                 
/*      */                 "minecraft:heartbreak_pottery_shard", "minecraft:howl_pottery_shard", "minecraft:miner_pottery_shard", "minecraft:mourner_pottery_shard", "minecraft:plenty_pottery_shard", "minecraft:prize_pottery_shard", "minecraft:sheaf_pottery_shard", "minecraft:shelter_pottery_shard", "minecraft:skull_pottery_shard", "minecraft:snort_pottery_shard"
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */               
/* 1258 */               }).collect(Collectors.toMap(Function.identity(), string -> string.replace("_pottery_shard", "_pottery_sherd"))))));
/*      */ 
/*      */ 
/*      */     
/* 1262 */     Schema schema188 = builder.addSchema(3448, net.minecraft.datafixer.schema.Schema3448::new);
/* 1263 */     builder.addFixer((DataFix)new DecoratedPotFieldRenameFix(schema188));
/* 1264 */     Schema schema189 = builder.addSchema(3450, EMPTY_IDENTIFIER_NORMALIZE);
/* 1265 */     builder.addFixer((DataFix)new RenameChunkStatusFix(schema189, "Remove liquid_carvers and heightmap chunk statuses", replacing(Map.of("minecraft:liquid_carvers", "minecraft:carvers", "minecraft:heightmaps", "minecraft:spawn"))));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1272 */     Schema schema190 = builder.addSchema(3451, EMPTY_IDENTIFIER_NORMALIZE);
/* 1273 */     builder.addFixer((DataFix)new ChunkDeleteLightFix(schema190));
/* 1274 */     Schema schema191 = builder.addSchema(3459, EMPTY_IDENTIFIER_NORMALIZE);
/* 1275 */     builder.addFixer((DataFix)new LegacyDragonFightFix(schema191));
/* 1276 */     Schema schema192 = builder.addSchema(3564, EMPTY_IDENTIFIER_NORMALIZE);
/* 1277 */     builder.addFixer((DataFix)new DropInvalidSignDatafixDataFix(schema192, "minecraft:sign"));
/* 1278 */     Schema schema193 = builder.addSchema(3564, 1, EMPTY_IDENTIFIER_NORMALIZE);
/* 1279 */     builder.addFixer((DataFix)new DropInvalidSignDatafixDataFix(schema193, "minecraft:hanging_sign"));
/* 1280 */     Schema schema194 = builder.addSchema(3565, EMPTY_IDENTIFIER_NORMALIZE);
/* 1281 */     builder.addFixer((DataFix)new RandomSequenceSettingsFix(schema194));
/* 1282 */     Schema schema195 = builder.addSchema(3566, EMPTY_IDENTIFIER_NORMALIZE);
/* 1283 */     builder.addFixer((DataFix)new RenameScoreboardDisplaySlotFix(schema195));
/* 1284 */     Schema schema196 = builder.addSchema(3568, EMPTY_IDENTIFIER_NORMALIZE);
/* 1285 */     builder.addFixer((DataFix)new StatusEffectFix(schema196));
/* 1286 */     Schema schema197 = builder.addSchema(3682, net.minecraft.datafixer.schema.Schema3682::new);
/* 1287 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema197, "Added Crafter", TypeReferences.BLOCK_ENTITY));
/* 1288 */     Schema schema198 = builder.addSchema(3683, net.minecraft.datafixer.schema.Schema3683::new);
/* 1289 */     builder.addFixer((DataFix)new PrimedTntBlockStateFix(schema198));
/* 1290 */     Schema schema199 = builder.addSchema(3685, net.minecraft.datafixer.schema.Schema3685::new);
/* 1291 */     builder.addFixer((DataFix)new ProjectileItemTypeFix(schema199));
/* 1292 */     Schema schema200 = builder.addSchema(3689, net.minecraft.datafixer.schema.Schema3689::new);
/* 1293 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema200, "Added Breeze", TypeReferences.ENTITY));
/* 1294 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema200, "Added Trial Spawner", TypeReferences.BLOCK_ENTITY));
/* 1295 */     Schema schema201 = builder.addSchema(3692, EMPTY_IDENTIFIER_NORMALIZE);
/* 1296 */     UnaryOperator<String> unaryOperator2 = replacing(Map.of("minecraft:grass", "minecraft:short_grass"));
/* 1297 */     builder.addFixer(BlockNameFix.create(schema201, "Rename grass block to short_grass", unaryOperator2));
/* 1298 */     builder.addFixer(ItemNameFix.create(schema201, "Rename grass item to short_grass", unaryOperator2));
/* 1299 */     Schema schema202 = builder.addSchema(3799, net.minecraft.datafixer.schema.Schema3799::new);
/* 1300 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema202, "Added Armadillo", TypeReferences.ENTITY));
/* 1301 */     Schema schema203 = builder.addSchema(3800, EMPTY_IDENTIFIER_NORMALIZE);
/* 1302 */     UnaryOperator<String> unaryOperator3 = replacing(Map.of("minecraft:scute", "minecraft:turtle_scute"));
/* 1303 */     builder.addFixer(ItemNameFix.create(schema203, "Rename scute item to turtle_scute", unaryOperator3));
/* 1304 */     Schema schema204 = builder.addSchema(3803, EMPTY_IDENTIFIER_NORMALIZE);
/* 1305 */     builder.addFixer((DataFix)new RenameEnchantmentFix(schema204, "Rename sweeping enchant to sweeping_edge", Map.of("minecraft:sweeping", "minecraft:sweeping_edge")));
/* 1306 */     Schema schema205 = builder.addSchema(3807, net.minecraft.datafixer.schema.Schema3807::new);
/* 1307 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema205, "Added Vault", TypeReferences.BLOCK_ENTITY));
/* 1308 */     Schema schema206 = builder.addSchema(3807, 1, EMPTY_IDENTIFIER_NORMALIZE);
/* 1309 */     builder.addFixer((DataFix)new MapBannerBlockPosFormatFix(schema206));
/* 1310 */     Schema schema207 = builder.addSchema(3808, net.minecraft.datafixer.schema.Schema3808::new);
/* 1311 */     builder.addFixer((DataFix)new HorseArmorFix(schema207, "minecraft:horse", "ArmorItem", true));
/* 1312 */     Schema schema208 = builder.addSchema(3808, 1, net.minecraft.datafixer.schema.Schema3808_1::new);
/* 1313 */     builder.addFixer((DataFix)new HorseArmorFix(schema208, "minecraft:llama", "DecorItem", false));
/* 1314 */     Schema schema209 = builder.addSchema(3808, 2, net.minecraft.datafixer.schema.Schema3808_2::new);
/* 1315 */     builder.addFixer((DataFix)new HorseArmorFix(schema209, "minecraft:trader_llama", "DecorItem", false));
/* 1316 */     Schema schema210 = builder.addSchema(3809, EMPTY_IDENTIFIER_NORMALIZE);
/* 1317 */     builder.addFixer((DataFix)new HorseChestIndexingFix(schema210));
/* 1318 */     Schema schema211 = builder.addSchema(3812, EMPTY_IDENTIFIER_NORMALIZE);
/* 1319 */     builder.addFixer((DataFix)new WolfHealthFix(schema211));
/* 1320 */     Schema schema212 = builder.addSchema(3813, net.minecraft.datafixer.schema.Schema3813::new);
/* 1321 */     builder.addFixer((DataFix)new BlockPosFormatFix(schema212));
/* 1322 */     Schema schema213 = builder.addSchema(3814, EMPTY_IDENTIFIER_NORMALIZE);
/* 1323 */     builder.addFixer((DataFix)new RenameEntityAttributesFix(schema213, "Rename jump strength attribute", replacing("minecraft:horse.jump_strength", "minecraft:generic.jump_strength")));
/*      */ 
/*      */     
/* 1326 */     Schema schema214 = builder.addSchema(3816, net.minecraft.datafixer.schema.Schema3816::new);
/* 1327 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema214, "Added Bogged", TypeReferences.ENTITY));
/* 1328 */     Schema schema215 = builder.addSchema(3818, net.minecraft.datafixer.schema.Schema3818::new);
/* 1329 */     builder.addFixer((DataFix)new BeehiveFieldRenameFix(schema215));
/* 1330 */     builder.addFixer((DataFix)new EmptyItemInHotbarFix(schema215));
/* 1331 */     Schema schema216 = builder.addSchema(3818, 1, EMPTY_IDENTIFIER_NORMALIZE);
/* 1332 */     builder.addFixer((DataFix)new BannerPatternFormatFix(schema216));
/* 1333 */     Schema schema217 = builder.addSchema(3818, 2, EMPTY_IDENTIFIER_NORMALIZE);
/* 1334 */     builder.addFixer((DataFix)new TippedArrowPotionToItemFix(schema217));
/* 1335 */     Schema schema218 = builder.addSchema(3818, 3, net.minecraft.datafixer.schema.Schema3818_3::new);
/* 1336 */     builder.addFixer((DataFix)new WriteAndReadFix(schema218, "Inject data component types", TypeReferences.DATA_COMPONENTS));
/* 1337 */     Schema schema219 = builder.addSchema(3818, 4, net.minecraft.datafixer.schema.Schema3818_4::new);
/* 1338 */     builder.addFixer((DataFix)new ParticleUnflatteningFix(schema219));
/* 1339 */     Schema schema220 = builder.addSchema(3818, 5, net.minecraft.datafixer.schema.Schema3818_5::new);
/* 1340 */     builder.addFixer((DataFix)new ItemStackComponentizationFix(schema220));
/* 1341 */     Schema schema221 = builder.addSchema(3818, 6, EMPTY_IDENTIFIER_NORMALIZE);
/* 1342 */     builder.addFixer((DataFix)new AreaEffectCloudPotionFix(schema221));
/* 1343 */     Schema schema222 = builder.addSchema(3820, EMPTY_IDENTIFIER_NORMALIZE);
/* 1344 */     builder.addFixer((DataFix)new PlayerHeadBlockProfileFix(schema222));
/* 1345 */     builder.addFixer((DataFix)new LodestoneCompassComponentFix(schema222));
/* 1346 */     Schema schema223 = builder.addSchema(3825, net.minecraft.datafixer.schema.Schema3825::new);
/* 1347 */     builder.addFixer((DataFix)new ItemStackCustomNameToItemNameFix(schema223));
/* 1348 */     builder.addFixer((DataFix)new BannerCustomNameToItemNameFix(schema223));
/* 1349 */     builder.addFixer((DataFix)new TrialSpawnerConfigTagFix(schema223));
/* 1350 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema223, "Added Ominous Item Spawner", TypeReferences.ENTITY));
/* 1351 */     Schema schema224 = builder.addSchema(3828, EMPTY_IDENTIFIER_NORMALIZE);
/* 1352 */     builder.addFixer((DataFix)new EmptyItemInVillagerTradeFix(schema224));
/* 1353 */     Schema schema225 = builder.addSchema(3833, EMPTY_IDENTIFIER_NORMALIZE);
/* 1354 */     builder.addFixer((DataFix)new RemoveEmptyItemInSuspiciousBlockFix(schema225));
/* 1355 */     Schema schema226 = builder.addSchema(3938, net.minecraft.datafixer.schema.Schema3938::new);
/* 1356 */     builder.addFixer((DataFix)new ArrowStoredWeaponFix(schema226));
/* 1357 */     Schema schema227 = builder.addSchema(3939, EMPTY_IDENTIFIER_NORMALIZE);
/* 1358 */     builder.addFixer((DataFix)new RemoveFeatureTogglesFix(schema227, "Remove 1.21 feature toggle", Set.of("minecraft:update_1_21")));
/* 1359 */     Schema schema228 = builder.addSchema(3943, EMPTY_IDENTIFIER_NORMALIZE);
/* 1360 */     builder.addFixer((DataFix)new OptionsMenuBlurrinessFix(schema228));
/* 1361 */     Schema schema229 = builder.addSchema(3945, EMPTY_IDENTIFIER_NORMALIZE);
/* 1362 */     builder.addFixer((DataFix)new AttributeIdFix(schema229));
/* 1363 */     builder.addFixer((DataFix)new JukeboxTicksSinceSongStartedFix(schema229));
/* 1364 */     Schema schema230 = builder.addSchema(4054, EMPTY_IDENTIFIER_NORMALIZE);
/* 1365 */     builder.addFixer((DataFix)new OminousBannerRarityFix(schema230));
/* 1366 */     Schema schema231 = builder.addSchema(4055, EMPTY_IDENTIFIER_NORMALIZE);
/* 1367 */     builder.addFixer((DataFix)new AttributeIdPrefixFix(schema231));
/* 1368 */     Schema schema232 = builder.addSchema(4057, EMPTY_IDENTIFIER_NORMALIZE);
/* 1369 */     builder.addFixer((DataFix)new CarvingStepRemoveFix(schema232));
/* 1370 */     Schema schema233 = builder.addSchema(4059, net.minecraft.datafixer.schema.Schema4059::new);
/* 1371 */     builder.addFixer((DataFix)new FoodToConsumableFix(schema233));
/* 1372 */     Schema schema234 = builder.addSchema(4061, EMPTY_IDENTIFIER_NORMALIZE);
/* 1373 */     builder.addFixer((DataFix)new TrialSpawnerConfigInRegistryFix(schema234));
/* 1374 */     Schema schema235 = builder.addSchema(4064, EMPTY_IDENTIFIER_NORMALIZE);
/* 1375 */     builder.addFixer((DataFix)new FireResistantToDamageResistantComponentFix(schema235));
/* 1376 */     Schema schema236 = builder.addSchema(4067, net.minecraft.datafixer.schema.Schema4067::new);
/* 1377 */     builder.addFixer((DataFix)new BoatSplitFix(schema236));
/* 1378 */     builder.addFixer((DataFix)new RemoveFeatureTogglesFix(schema236, "Remove Bundle experimental feature flag", Set.of("minecraft:bundle")));
/* 1379 */     Schema schema237 = builder.addSchema(4068, EMPTY_IDENTIFIER_NORMALIZE);
/* 1380 */     builder.addFixer((DataFix)new LockComponentPredicateFix(schema237));
/* 1381 */     builder.addFixer((DataFix)new ContainerBlockEntityLockPredicateFix(schema237));
/* 1382 */     Schema schema238 = builder.addSchema(4070, net.minecraft.datafixer.schema.Schema4070::new);
/* 1383 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema238, "Added Pale Oak Boat and Pale Oak Chest Boat", TypeReferences.ENTITY));
/* 1384 */     Schema schema239 = builder.addSchema(4071, net.minecraft.datafixer.schema.Schema4071::new);
/* 1385 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema239, "Added Creaking", TypeReferences.ENTITY));
/* 1386 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema239, "Added Creaking Heart", TypeReferences.BLOCK_ENTITY));
/* 1387 */     Schema schema240 = builder.addSchema(4081, EMPTY_IDENTIFIER_NORMALIZE);
/* 1388 */     builder.addFixer((DataFix)new EntitySalmonSizeFix(schema240));
/* 1389 */     Schema schema241 = builder.addSchema(4173, EMPTY_IDENTIFIER_NORMALIZE);
/* 1390 */     builder.addFixer((DataFix)new RenameEntityNbtKeyFix(schema241, "Rename TNT Minecart fuse", "minecraft:tnt_minecart", Map.of("TNTFuse", "fuse")));
/* 1391 */     Schema schema242 = builder.addSchema(4175, EMPTY_IDENTIFIER_NORMALIZE);
/* 1392 */     builder.addFixer((DataFix)new EquippableAssetRenameFix(schema242));
/* 1393 */     builder.addFixer((DataFix)new CustomModelDataExpansionFix(schema242));
/* 1394 */     Schema schema243 = builder.addSchema(4176, EMPTY_IDENTIFIER_NORMALIZE);
/* 1395 */     builder.addFixer((DataFix)new BlockEntityLockToComponentFix(schema243));
/* 1396 */     builder.addFixer((DataFix)new InvalidLockComponentPredicateFix(schema243));
/* 1397 */     Schema schema244 = builder.addSchema(4180, EMPTY_IDENTIFIER_NORMALIZE);
/* 1398 */     builder.addFixer((DataFix)new RemoveFeatureTogglesFix(schema244, "Remove Winter Drop toggle", Set.of("minecraft:winter_drop")));
/* 1399 */     Schema schema245 = builder.addSchema(4181, EMPTY_IDENTIFIER_NORMALIZE);
/* 1400 */     builder.addFixer((DataFix)new BlockEntityFurnaceBurnTimeFix(schema245, "minecraft:furnace"));
/* 1401 */     builder.addFixer((DataFix)new BlockEntityFurnaceBurnTimeFix(schema245, "minecraft:smoker"));
/* 1402 */     builder.addFixer((DataFix)new BlockEntityFurnaceBurnTimeFix(schema245, "minecraft:blast_furnace"));
/* 1403 */     Schema schema246 = builder.addSchema(4187, EMPTY_IDENTIFIER_NORMALIZE);
/*      */ 
/*      */     
/* 1406 */     builder.addFixer((DataFix)new EntityAttributeBaseFix(schema246, "Villager follow range fix undo", "minecraft:villager", "minecraft:follow_range", followRange -> (followRange == 48.0D) ? 16.0D : followRange));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1411 */     builder.addFixer((DataFix)new EntityAttributeBaseFix(schema246, "Bee follow range fix", "minecraft:bee", "minecraft:follow_range", followRange -> (followRange == 48.0D) ? 16.0D : followRange));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1416 */     builder.addFixer((DataFix)new EntityAttributeBaseFix(schema246, "Allay follow range fix", "minecraft:allay", "minecraft:follow_range", followRange -> (followRange == 48.0D) ? 16.0D : followRange));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1421 */     builder.addFixer((DataFix)new EntityAttributeBaseFix(schema246, "Llama follow range fix", "minecraft:llama", "minecraft:follow_range", followRange -> (followRange == 40.0D) ? 16.0D : followRange));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1426 */     builder.addFixer((DataFix)new EntityAttributeBaseFix(schema246, "Piglin Brute follow range fix", "minecraft:piglin_brute", "minecraft:follow_range", followRange -> (followRange == 16.0D) ? 12.0D : followRange));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1431 */     builder.addFixer((DataFix)new EntityAttributeBaseFix(schema246, "Warden follow range fix", "minecraft:warden", "minecraft:follow_range", followRange -> (followRange == 16.0D) ? 24.0D : followRange));
/*      */ 
/*      */     
/* 1434 */     Schema schema247 = builder.addSchema(4290, net.minecraft.datafixer.schema.Schema4290::new);
/* 1435 */     builder.addFixer((DataFix)new UnflattenTextComponentFix(schema247));
/* 1436 */     Schema schema248 = builder.addSchema(4291, EMPTY_IDENTIFIER_NORMALIZE);
/* 1437 */     builder.addFixer((DataFix)new LegacyHoverEventFix(schema248));
/* 1438 */     builder.addFixer((DataFix)new TextComponentStringyFlagsFix(schema248));
/* 1439 */     Schema schema249 = builder.addSchema(4292, net.minecraft.datafixer.schema.Schema4292::new);
/* 1440 */     builder.addFixer((DataFix)new TextComponentHoverAndClickEventFix(schema249));
/* 1441 */     Schema schema250 = builder.addSchema(4293, EMPTY_IDENTIFIER_NORMALIZE);
/* 1442 */     builder.addFixer((DataFix)new DropChancesFormatFix(schema250));
/* 1443 */     Schema schema251 = builder.addSchema(4294, EMPTY_IDENTIFIER_NORMALIZE);
/* 1444 */     builder.addFixer((DataFix)new SimpleBlockPropertyRenameFix(schema251, "CreakingHeartBlockStateFix", "minecraft:creaking_heart", "active", "creaking_heart_state", value -> value.equals("true") ? "awake" : "uprooted"));
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1449 */     Schema schema252 = builder.addSchema(4295, EMPTY_IDENTIFIER_NORMALIZE);
/* 1450 */     builder.addFixer((DataFix)new BlendingDataFix(schema252));
/* 1451 */     Schema schema253 = builder.addSchema(4296, EMPTY_IDENTIFIER_NORMALIZE);
/* 1452 */     builder.addFixer((DataFix)new AreaEffectCloudDurationScaleFix(schema253));
/* 1453 */     Schema schema254 = builder.addSchema(4297, EMPTY_IDENTIFIER_NORMALIZE);
/* 1454 */     builder.addFixer((DataFix)new ForcedChunkToTicketFix(schema254));
/* 1455 */     Schema schema255 = builder.addSchema(4299, EMPTY_IDENTIFIER_NORMALIZE);
/* 1456 */     builder.addFixer((DataFix)new ItemVariantComponentizationFix(schema255));
/* 1457 */     Schema schema256 = builder.addSchema(4300, net.minecraft.datafixer.schema.Schema4300::new);
/* 1458 */     builder.addFixer((DataFix)new SaddleEquipmentSlotFix(schema256));
/* 1459 */     Schema schema257 = builder.addSchema(4301, net.minecraft.datafixer.schema.Schema4301::new);
/* 1460 */     builder.addFixer((DataFix)new EquipmentFormatFix(schema257));
/* 1461 */     Schema schema258 = builder.addSchema(4302, net.minecraft.datafixer.schema.Schema4302::new);
/* 1462 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema258, "Added Test and Test Instance Block Entities", TypeReferences.BLOCK_ENTITY));
/* 1463 */     Schema schema259 = builder.addSchema(4303, EMPTY_IDENTIFIER_NORMALIZE);
/* 1464 */     builder.addFixer((DataFix)new EntityFallDistanceFloatToDoubleFix(schema259, TypeReferences.ENTITY));
/* 1465 */     builder.addFixer((DataFix)new EntityFallDistanceFloatToDoubleFix(schema259, TypeReferences.PLAYER));
/* 1466 */     Schema schema260 = builder.addSchema(4305, EMPTY_IDENTIFIER_NORMALIZE);
/* 1467 */     builder.addFixer((DataFix)new SimpleBlockPropertyRenameFix(schema260, "rename test block mode", "minecraft:test_block", "test_block_mode", "mode", value -> value));
/* 1468 */     Schema schema261 = builder.addSchema(4306, net.minecraft.datafixer.schema.Schema4306::new);
/* 1469 */     builder.addFixer((DataFix)new ThrownPotionSplitFix(schema261));
/* 1470 */     Schema schema262 = builder.addSchema(4307, net.minecraft.datafixer.schema.Schema4307::new);
/* 1471 */     builder.addFixer((DataFix)new TooltipDisplayComponentFix(schema262));
/* 1472 */     Schema schema263 = builder.addSchema(4309, EMPTY_IDENTIFIER_NORMALIZE);
/* 1473 */     builder.addFixer((DataFix)new RaidRenamesDataFix(schema263));
/* 1474 */     builder.addFixer((DataFix)new ChunkTicketUnpackPosFix(schema263));
/* 1475 */     Schema schema264 = builder.addSchema(4311, EMPTY_IDENTIFIER_NORMALIZE);
/* 1476 */     builder.addFixer((DataFix)new AdvancementRenameFix(schema264, false, "Use lodestone category change", replacing("minecraft:nether/use_lodestone", "minecraft:adventure/use_lodestone")));
/*      */ 
/*      */     
/* 1479 */     Schema schema265 = builder.addSchema(4312, net.minecraft.datafixer.schema.Schema4312::new);
/* 1480 */     builder.addFixer((DataFix)new PlayerEquipmentFix(schema265));
/* 1481 */     Schema schema266 = builder.addSchema(4314, EMPTY_IDENTIFIER_NORMALIZE);
/* 1482 */     builder.addFixer((DataFix)new InlineBlockPosFormatFix(schema266));
/* 1483 */     Schema schema267 = builder.addSchema(4420, net.minecraft.datafixer.schema.Schema4420::new);
/* 1484 */     builder.addFixer((DataFix)new TypeChangeFix(schema267, "AreaEffectCloudCustomParticleFix", TypeReferences.ENTITY, "minecraft:area_effect_cloud"));
/* 1485 */     Schema schema268 = builder.addSchema(4421, net.minecraft.datafixer.schema.Schema4421::new);
/* 1486 */     builder.addFixer((DataFix)new ChoiceTypesFix(schema268, "Added Happy Ghast", TypeReferences.ENTITY));
/* 1487 */     Schema schema269 = builder.addSchema(4424, EMPTY_IDENTIFIER_NORMALIZE);
/* 1488 */     builder.addFixer((DataFix)new RemoveFeatureTogglesFix(schema269, "Remove Locator Bar experimental feature flag", Set.of("minecraft:locator_bar")));
/*      */   }
/*      */   
/*      */   private static UnaryOperator<String> replacingRaw(Map<String, String> replacements) {
/* 1492 */     return string -> (String)map.getOrDefault(string, string);
/*      */   }
/*      */   
/*      */   private static UnaryOperator<String> replacing(Map<String, String> replacements) {
/* 1496 */     return string -> (String)map.getOrDefault(IdentifierNormalizingSchema.normalize(string), string);
/*      */   }
/*      */   
/*      */   private static UnaryOperator<String> replacing(String old, String current) {
/* 1500 */     return string -> Objects.equals(IdentifierNormalizingSchema.normalize(string), string2) ? string3 : string;
/*      */   }
/*      */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\datafixer\Schemas.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
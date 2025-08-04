/*     */ package net.minecraft.block.entity;
/*     */ 
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.util.Set;
/*     */ import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityType;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.datafixer.TypeReferences;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.world.BlockView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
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
/*     */ public class BlockEntityType<T extends BlockEntity>
/*     */   implements FabricBlockEntityType
/*     */ {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   public static final BlockEntityType<FurnaceBlockEntity> FURNACE = create("furnace", FurnaceBlockEntity::new, new Block[] { Blocks.FURNACE });
/*     */   public static final BlockEntityType<ChestBlockEntity> CHEST = create("chest", ChestBlockEntity::new, new Block[] { Blocks.CHEST });
/*     */   public static final BlockEntityType<TrappedChestBlockEntity> TRAPPED_CHEST = create("trapped_chest", TrappedChestBlockEntity::new, new Block[] { Blocks.TRAPPED_CHEST });
/*     */   public static final BlockEntityType<EnderChestBlockEntity> ENDER_CHEST = create("ender_chest", EnderChestBlockEntity::new, new Block[] { Blocks.ENDER_CHEST });
/*     */   public static final BlockEntityType<JukeboxBlockEntity> JUKEBOX = create("jukebox", JukeboxBlockEntity::new, new Block[] { Blocks.JUKEBOX });
/*     */   public static final BlockEntityType<DispenserBlockEntity> DISPENSER = create("dispenser", DispenserBlockEntity::new, new Block[] { Blocks.DISPENSER });
/*     */   public static final BlockEntityType<DropperBlockEntity> DROPPER = create("dropper", DropperBlockEntity::new, new Block[] { Blocks.DROPPER });
/*     */   public static final BlockEntityType<SignBlockEntity> SIGN = create("sign", SignBlockEntity::new, new Block[] { 
/*     */         Blocks.OAK_SIGN, Blocks.SPRUCE_SIGN, Blocks.BIRCH_SIGN, Blocks.ACACIA_SIGN, Blocks.CHERRY_SIGN, Blocks.JUNGLE_SIGN, Blocks.DARK_OAK_SIGN, Blocks.PALE_OAK_SIGN, Blocks.OAK_WALL_SIGN, Blocks.SPRUCE_WALL_SIGN, 
/*     */         Blocks.BIRCH_WALL_SIGN, Blocks.ACACIA_WALL_SIGN, Blocks.CHERRY_WALL_SIGN, Blocks.JUNGLE_WALL_SIGN, Blocks.DARK_OAK_WALL_SIGN, Blocks.PALE_OAK_WALL_SIGN, Blocks.CRIMSON_SIGN, Blocks.CRIMSON_WALL_SIGN, Blocks.WARPED_SIGN, Blocks.WARPED_WALL_SIGN, 
/*     */         Blocks.MANGROVE_SIGN, Blocks.MANGROVE_WALL_SIGN, Blocks.BAMBOO_SIGN, Blocks.BAMBOO_WALL_SIGN });
/*     */   public static final BlockEntityType<HangingSignBlockEntity> HANGING_SIGN = create("hanging_sign", HangingSignBlockEntity::new, new Block[] { 
/*     */         Blocks.OAK_HANGING_SIGN, Blocks.SPRUCE_HANGING_SIGN, Blocks.BIRCH_HANGING_SIGN, Blocks.ACACIA_HANGING_SIGN, Blocks.CHERRY_HANGING_SIGN, Blocks.JUNGLE_HANGING_SIGN, Blocks.DARK_OAK_HANGING_SIGN, Blocks.PALE_OAK_HANGING_SIGN, Blocks.CRIMSON_HANGING_SIGN, Blocks.WARPED_HANGING_SIGN, 
/*     */         Blocks.MANGROVE_HANGING_SIGN, Blocks.BAMBOO_HANGING_SIGN, Blocks.OAK_WALL_HANGING_SIGN, Blocks.SPRUCE_WALL_HANGING_SIGN, Blocks.BIRCH_WALL_HANGING_SIGN, Blocks.ACACIA_WALL_HANGING_SIGN, Blocks.CHERRY_WALL_HANGING_SIGN, Blocks.JUNGLE_WALL_HANGING_SIGN, Blocks.DARK_OAK_WALL_HANGING_SIGN, Blocks.PALE_OAK_WALL_HANGING_SIGN, 
/*     */         Blocks.CRIMSON_WALL_HANGING_SIGN, Blocks.WARPED_WALL_HANGING_SIGN, Blocks.MANGROVE_WALL_HANGING_SIGN, Blocks.BAMBOO_WALL_HANGING_SIGN });
/*     */   public static final BlockEntityType<MobSpawnerBlockEntity> MOB_SPAWNER = create("mob_spawner", MobSpawnerBlockEntity::new, new Block[] { Blocks.SPAWNER });
/*     */   public static final BlockEntityType<CreakingHeartBlockEntity> CREAKING_HEART = create("creaking_heart", CreakingHeartBlockEntity::new, new Block[] { Blocks.CREAKING_HEART });
/*     */   public static final BlockEntityType<PistonBlockEntity> PISTON = create("piston", PistonBlockEntity::new, new Block[] { Blocks.MOVING_PISTON });
/*     */   public static final BlockEntityType<BrewingStandBlockEntity> BREWING_STAND = create("brewing_stand", BrewingStandBlockEntity::new, new Block[] { Blocks.BREWING_STAND });
/*     */   public static final BlockEntityType<EnchantingTableBlockEntity> ENCHANTING_TABLE = create("enchanting_table", EnchantingTableBlockEntity::new, new Block[] { Blocks.ENCHANTING_TABLE });
/*     */   public static final BlockEntityType<EndPortalBlockEntity> END_PORTAL = create("end_portal", EndPortalBlockEntity::new, new Block[] { Blocks.END_PORTAL });
/*     */   public static final BlockEntityType<BeaconBlockEntity> BEACON = create("beacon", BeaconBlockEntity::new, new Block[] { Blocks.BEACON });
/*     */   public static final BlockEntityType<SkullBlockEntity> SKULL = create("skull", SkullBlockEntity::new, new Block[] { 
/*     */         Blocks.SKELETON_SKULL, Blocks.SKELETON_WALL_SKULL, Blocks.CREEPER_HEAD, Blocks.CREEPER_WALL_HEAD, Blocks.DRAGON_HEAD, Blocks.DRAGON_WALL_HEAD, Blocks.ZOMBIE_HEAD, Blocks.ZOMBIE_WALL_HEAD, Blocks.WITHER_SKELETON_SKULL, Blocks.WITHER_SKELETON_WALL_SKULL, 
/*     */         Blocks.PLAYER_HEAD, Blocks.PLAYER_WALL_HEAD, Blocks.PIGLIN_HEAD, Blocks.PIGLIN_WALL_HEAD });
/*     */   public static final BlockEntityType<DaylightDetectorBlockEntity> DAYLIGHT_DETECTOR = create("daylight_detector", DaylightDetectorBlockEntity::new, new Block[] { Blocks.DAYLIGHT_DETECTOR });
/*     */   public static final BlockEntityType<HopperBlockEntity> HOPPER = create("hopper", HopperBlockEntity::new, new Block[] { Blocks.HOPPER });
/*     */   public static final BlockEntityType<ComparatorBlockEntity> COMPARATOR = create("comparator", ComparatorBlockEntity::new, new Block[] { Blocks.COMPARATOR });
/*     */   public static final BlockEntityType<BannerBlockEntity> BANNER = create("banner", BannerBlockEntity::new, new Block[] { 
/*     */         Blocks.WHITE_BANNER, Blocks.ORANGE_BANNER, Blocks.MAGENTA_BANNER, Blocks.LIGHT_BLUE_BANNER, Blocks.YELLOW_BANNER, Blocks.LIME_BANNER, Blocks.PINK_BANNER, Blocks.GRAY_BANNER, Blocks.LIGHT_GRAY_BANNER, Blocks.CYAN_BANNER, 
/*     */         Blocks.PURPLE_BANNER, Blocks.BLUE_BANNER, Blocks.BROWN_BANNER, Blocks.GREEN_BANNER, Blocks.RED_BANNER, Blocks.BLACK_BANNER, Blocks.WHITE_WALL_BANNER, Blocks.ORANGE_WALL_BANNER, Blocks.MAGENTA_WALL_BANNER, Blocks.LIGHT_BLUE_WALL_BANNER, 
/*     */         Blocks.YELLOW_WALL_BANNER, Blocks.LIME_WALL_BANNER, Blocks.PINK_WALL_BANNER, Blocks.GRAY_WALL_BANNER, Blocks.LIGHT_GRAY_WALL_BANNER, Blocks.CYAN_WALL_BANNER, Blocks.PURPLE_WALL_BANNER, Blocks.BLUE_WALL_BANNER, Blocks.BROWN_WALL_BANNER, Blocks.GREEN_WALL_BANNER, 
/*     */         Blocks.RED_WALL_BANNER, Blocks.BLACK_WALL_BANNER });
/*     */   public static final BlockEntityType<StructureBlockBlockEntity> STRUCTURE_BLOCK = create("structure_block", StructureBlockBlockEntity::new, new Block[] { Blocks.STRUCTURE_BLOCK });
/*     */   public static final BlockEntityType<EndGatewayBlockEntity> END_GATEWAY = create("end_gateway", EndGatewayBlockEntity::new, new Block[] { Blocks.END_GATEWAY });
/*     */   public static final BlockEntityType<CommandBlockBlockEntity> COMMAND_BLOCK = create("command_block", CommandBlockBlockEntity::new, new Block[] { Blocks.COMMAND_BLOCK, Blocks.CHAIN_COMMAND_BLOCK, Blocks.REPEATING_COMMAND_BLOCK });
/*     */   public static final BlockEntityType<ShulkerBoxBlockEntity> SHULKER_BOX = create("shulker_box", ShulkerBoxBlockEntity::new, new Block[] { 
/*     */         Blocks.SHULKER_BOX, Blocks.BLACK_SHULKER_BOX, Blocks.BLUE_SHULKER_BOX, Blocks.BROWN_SHULKER_BOX, Blocks.CYAN_SHULKER_BOX, Blocks.GRAY_SHULKER_BOX, Blocks.GREEN_SHULKER_BOX, Blocks.LIGHT_BLUE_SHULKER_BOX, Blocks.LIGHT_GRAY_SHULKER_BOX, Blocks.LIME_SHULKER_BOX, 
/*     */         Blocks.MAGENTA_SHULKER_BOX, Blocks.ORANGE_SHULKER_BOX, Blocks.PINK_SHULKER_BOX, Blocks.PURPLE_SHULKER_BOX, Blocks.RED_SHULKER_BOX, Blocks.WHITE_SHULKER_BOX, Blocks.YELLOW_SHULKER_BOX });
/*     */   public static final BlockEntityType<BedBlockEntity> BED = create("bed", BedBlockEntity::new, new Block[] { 
/*     */         Blocks.RED_BED, Blocks.BLACK_BED, Blocks.BLUE_BED, Blocks.BROWN_BED, Blocks.CYAN_BED, Blocks.GRAY_BED, Blocks.GREEN_BED, Blocks.LIGHT_BLUE_BED, Blocks.LIGHT_GRAY_BED, Blocks.LIME_BED, 
/*     */         Blocks.MAGENTA_BED, Blocks.ORANGE_BED, Blocks.PINK_BED, Blocks.PURPLE_BED, Blocks.WHITE_BED, Blocks.YELLOW_BED });
/*     */   public static final BlockEntityType<ConduitBlockEntity> CONDUIT = create("conduit", ConduitBlockEntity::new, new Block[] { Blocks.CONDUIT });
/*     */   public static final BlockEntityType<BarrelBlockEntity> BARREL = create("barrel", BarrelBlockEntity::new, new Block[] { Blocks.BARREL });
/*     */   public static final BlockEntityType<SmokerBlockEntity> SMOKER = create("smoker", SmokerBlockEntity::new, new Block[] { Blocks.SMOKER });
/*     */   public static final BlockEntityType<BlastFurnaceBlockEntity> BLAST_FURNACE = create("blast_furnace", BlastFurnaceBlockEntity::new, new Block[] { Blocks.BLAST_FURNACE });
/*     */   public static final BlockEntityType<LecternBlockEntity> LECTERN = create("lectern", LecternBlockEntity::new, new Block[] { Blocks.LECTERN });
/*     */   public static final BlockEntityType<BellBlockEntity> BELL = create("bell", BellBlockEntity::new, new Block[] { Blocks.BELL });
/*     */   public static final BlockEntityType<JigsawBlockEntity> JIGSAW = create("jigsaw", JigsawBlockEntity::new, new Block[] { Blocks.JIGSAW });
/*     */   public static final BlockEntityType<CampfireBlockEntity> CAMPFIRE = create("campfire", CampfireBlockEntity::new, new Block[] { Blocks.CAMPFIRE, Blocks.SOUL_CAMPFIRE });
/*     */   public static final BlockEntityType<BeehiveBlockEntity> BEEHIVE = create("beehive", BeehiveBlockEntity::new, new Block[] { Blocks.BEE_NEST, Blocks.BEEHIVE });
/*     */   public static final BlockEntityType<SculkSensorBlockEntity> SCULK_SENSOR = create("sculk_sensor", SculkSensorBlockEntity::new, new Block[] { Blocks.SCULK_SENSOR });
/*     */   public static final BlockEntityType<CalibratedSculkSensorBlockEntity> CALIBRATED_SCULK_SENSOR = create("calibrated_sculk_sensor", CalibratedSculkSensorBlockEntity::new, new Block[] { Blocks.CALIBRATED_SCULK_SENSOR });
/*     */   public static final BlockEntityType<SculkCatalystBlockEntity> SCULK_CATALYST = create("sculk_catalyst", SculkCatalystBlockEntity::new, new Block[] { Blocks.SCULK_CATALYST });
/*     */   public static final BlockEntityType<SculkShriekerBlockEntity> SCULK_SHRIEKER = create("sculk_shrieker", SculkShriekerBlockEntity::new, new Block[] { Blocks.SCULK_SHRIEKER });
/*     */   public static final BlockEntityType<ChiseledBookshelfBlockEntity> CHISELED_BOOKSHELF = create("chiseled_bookshelf", ChiseledBookshelfBlockEntity::new, new Block[] { Blocks.CHISELED_BOOKSHELF });
/*     */   public static final BlockEntityType<BrushableBlockEntity> BRUSHABLE_BLOCK = create("brushable_block", BrushableBlockEntity::new, new Block[] { Blocks.SUSPICIOUS_SAND, Blocks.SUSPICIOUS_GRAVEL });
/*     */   public static final BlockEntityType<DecoratedPotBlockEntity> DECORATED_POT = create("decorated_pot", DecoratedPotBlockEntity::new, new Block[] { Blocks.DECORATED_POT });
/*     */   public static final BlockEntityType<CrafterBlockEntity> CRAFTER = create("crafter", CrafterBlockEntity::new, new Block[] { Blocks.CRAFTER });
/*     */   public static final BlockEntityType<TrialSpawnerBlockEntity> TRIAL_SPAWNER = create("trial_spawner", TrialSpawnerBlockEntity::new, new Block[] { Blocks.TRIAL_SPAWNER });
/*     */   public static final BlockEntityType<VaultBlockEntity> VAULT = create("vault", VaultBlockEntity::new, new Block[] { Blocks.VAULT });
/*     */   public static final BlockEntityType<TestBlockEntity> TEST_BLOCK = create("test_block", TestBlockEntity::new, new Block[] { Blocks.TEST_BLOCK });
/*     */   public static final BlockEntityType<TestInstanceBlockEntity> TEST_INSTANCE_BLOCK = create("test_instance_block", TestInstanceBlockEntity::new, new Block[] { Blocks.TEST_INSTANCE_BLOCK });
/*     */   private static final Set<BlockEntityType<?>> POTENTIALLY_EXECUTES_COMMANDS = Set.of(COMMAND_BLOCK, LECTERN, SIGN, HANGING_SIGN, MOB_SPAWNER, TRIAL_SPAWNER);
/*     */   private final BlockEntityFactory<? extends T> factory;
/*     */   private final Set<Block> blocks;
/*     */   
/*     */   @Nullable
/*     */   public static Identifier getId(BlockEntityType<?> type) {
/* 258 */     return Registries.BLOCK_ENTITY_TYPE.getId(type);
/*     */   }
/*     */   
/*     */   private static <T extends BlockEntity> BlockEntityType<T> create(String id, BlockEntityFactory<? extends T> factory, Block... blocks) {
/* 262 */     if (blocks.length == 0) {
/* 263 */       LOGGER.warn("Block entity type {} requires at least one valid block to be defined!", id);
/*     */     }
/*     */     
/* 266 */     Util.getChoiceType(TypeReferences.BLOCK_ENTITY, id);
/* 267 */     return (BlockEntityType<T>)Registry.register(Registries.BLOCK_ENTITY_TYPE, id, new BlockEntityType<>(factory, Set.of(blocks)));
/*     */   }
/*     */ 
/*     */   
/* 271 */   private final RegistryEntry.Reference<BlockEntityType<?>> registryEntry = Registries.BLOCK_ENTITY_TYPE.createEntry(this); private BlockEntityType(BlockEntityFactory<? extends T> factory, Set<Block> blocks) { this.factory = factory;
/* 272 */     this.blocks = blocks; }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public T instantiate(BlockPos pos, BlockState state) {
/* 281 */     return this.factory.create(pos, state);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean supports(BlockState state) {
/* 291 */     return this.blocks.contains(state.getBlock());
/*     */   }
/*     */   
/*     */   @Deprecated
/*     */   public RegistryEntry.Reference<BlockEntityType<?>> getRegistryEntry() {
/* 296 */     return this.registryEntry;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public T get(BlockView world, BlockPos pos) {
/* 307 */     BlockEntity blockEntity = world.getBlockEntity(pos);
/* 308 */     return (T)((blockEntity == null || blockEntity.getType() != this) ? null : blockEntity);
/*     */   }
/*     */   
/*     */   public boolean canPotentiallyExecuteCommands() {
/* 312 */     return POTENTIALLY_EXECUTES_COMMANDS.contains(this);
/*     */   }
/*     */   
/*     */   @FunctionalInterface
/*     */   private static interface BlockEntityFactory<T extends BlockEntity> {
/*     */     T create(BlockPos param1BlockPos, BlockState param1BlockState);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\BlockEntityType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
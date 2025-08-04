/*      */ package net.minecraft.block;
/*      */ 
/*      */ import com.mojang.datafixers.kinds.App;
/*      */ import com.mojang.datafixers.kinds.Applicative;
/*      */ import com.mojang.serialization.Codec;
/*      */ import com.mojang.serialization.MapCodec;
/*      */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*      */ import it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap;
/*      */ import java.util.Arrays;
/*      */ import java.util.Collections;
/*      */ import java.util.List;
/*      */ import java.util.Locale;
/*      */ import java.util.Objects;
/*      */ import java.util.Optional;
/*      */ import java.util.function.BiConsumer;
/*      */ import java.util.function.Function;
/*      */ import java.util.function.Predicate;
/*      */ import java.util.function.ToIntFunction;
/*      */ import java.util.stream.Stream;
/*      */ import net.minecraft.block.entity.BlockEntity;
/*      */ import net.minecraft.block.entity.BlockEntityTicker;
/*      */ import net.minecraft.block.entity.BlockEntityType;
/*      */ import net.minecraft.block.enums.NoteBlockInstrument;
/*      */ import net.minecraft.block.piston.PistonBehavior;
/*      */ import net.minecraft.entity.Entity;
/*      */ import net.minecraft.entity.EntityCollisionHandler;
/*      */ import net.minecraft.entity.EntityType;
/*      */ import net.minecraft.entity.ai.pathing.NavigationType;
/*      */ import net.minecraft.entity.player.PlayerEntity;
/*      */ import net.minecraft.entity.projectile.ProjectileEntity;
/*      */ import net.minecraft.fluid.Fluid;
/*      */ import net.minecraft.fluid.FluidState;
/*      */ import net.minecraft.fluid.Fluids;
/*      */ import net.minecraft.item.Item;
/*      */ import net.minecraft.item.ItemConvertible;
/*      */ import net.minecraft.item.ItemPlacementContext;
/*      */ import net.minecraft.item.ItemStack;
/*      */ import net.minecraft.loot.LootTable;
/*      */ import net.minecraft.loot.context.LootContextParameters;
/*      */ import net.minecraft.loot.context.LootContextTypes;
/*      */ import net.minecraft.loot.context.LootWorldContext;
/*      */ import net.minecraft.registry.Registries;
/*      */ import net.minecraft.registry.RegistryKey;
/*      */ import net.minecraft.registry.RegistryKeyedValue;
/*      */ import net.minecraft.registry.RegistryKeys;
/*      */ import net.minecraft.registry.entry.RegistryEntry;
/*      */ import net.minecraft.registry.entry.RegistryEntryList;
/*      */ import net.minecraft.registry.tag.FluidTags;
/*      */ import net.minecraft.registry.tag.TagKey;
/*      */ import net.minecraft.resource.featuretoggle.FeatureFlag;
/*      */ import net.minecraft.resource.featuretoggle.FeatureFlags;
/*      */ import net.minecraft.resource.featuretoggle.FeatureSet;
/*      */ import net.minecraft.resource.featuretoggle.ToggleableFeature;
/*      */ import net.minecraft.screen.NamedScreenHandlerFactory;
/*      */ import net.minecraft.server.network.DebugInfoSender;
/*      */ import net.minecraft.server.world.ServerWorld;
/*      */ import net.minecraft.sound.BlockSoundGroup;
/*      */ import net.minecraft.state.State;
/*      */ import net.minecraft.state.property.Property;
/*      */ import net.minecraft.util.ActionResult;
/*      */ import net.minecraft.util.BlockMirror;
/*      */ import net.minecraft.util.BlockRotation;
/*      */ import net.minecraft.util.DyeColor;
/*      */ import net.minecraft.util.Hand;
/*      */ import net.minecraft.util.Util;
/*      */ import net.minecraft.util.hit.BlockHitResult;
/*      */ import net.minecraft.util.math.BlockPos;
/*      */ import net.minecraft.util.math.Box;
/*      */ import net.minecraft.util.math.Direction;
/*      */ import net.minecraft.util.math.MathHelper;
/*      */ import net.minecraft.util.math.Vec3d;
/*      */ import net.minecraft.util.math.Vec3i;
/*      */ import net.minecraft.util.math.random.Random;
/*      */ import net.minecraft.util.shape.VoxelShape;
/*      */ import net.minecraft.util.shape.VoxelShapes;
/*      */ import net.minecraft.world.BlockView;
/*      */ import net.minecraft.world.EmptyBlockView;
/*      */ import net.minecraft.world.World;
/*      */ import net.minecraft.world.WorldAccess;
/*      */ import net.minecraft.world.WorldView;
/*      */ import net.minecraft.world.block.WireOrientation;
/*      */ import net.minecraft.world.explosion.Explosion;
/*      */ import net.minecraft.world.tick.ScheduledTickView;
/*      */ import org.jetbrains.annotations.Nullable;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public abstract class AbstractBlock
/*      */   implements ToggleableFeature
/*      */ {
/*      */   protected static final Direction[] DIRECTIONS = new Direction[] { Direction.WEST, Direction.EAST, Direction.NORTH, Direction.SOUTH, Direction.DOWN, Direction.UP };
/*      */   protected final boolean collidable;
/*      */   protected final float resistance;
/*      */   protected final boolean randomTicks;
/*      */   protected final BlockSoundGroup soundGroup;
/*      */   protected final float slipperiness;
/*      */   protected final float velocityMultiplier;
/*      */   protected final float jumpVelocityMultiplier;
/*      */   protected final boolean dynamicBounds;
/*      */   protected final FeatureSet requiredFeatures;
/*      */   protected final Settings settings;
/*      */   protected final Optional<RegistryKey<LootTable>> lootTableKey;
/*      */   protected final String translationKey;
/*      */   
/*      */   public AbstractBlock(Settings settings) {
/*  381 */     this.collidable = settings.collidable;
/*  382 */     this.lootTableKey = settings.getLootTableKey();
/*  383 */     this.translationKey = settings.getTranslationKey();
/*  384 */     this.resistance = settings.resistance;
/*  385 */     this.randomTicks = settings.randomTicks;
/*  386 */     this.soundGroup = settings.soundGroup;
/*  387 */     this.slipperiness = settings.slipperiness;
/*  388 */     this.velocityMultiplier = settings.velocityMultiplier;
/*  389 */     this.jumpVelocityMultiplier = settings.jumpVelocityMultiplier;
/*  390 */     this.dynamicBounds = settings.dynamicBounds;
/*  391 */     this.requiredFeatures = settings.requiredFeatures;
/*  392 */     this.settings = settings;
/*      */   }
/*      */   
/*      */   public Settings getSettings() {
/*  396 */     return this.settings;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   protected static <B extends Block> RecordCodecBuilder<B, Settings> createSettingsCodec() {
/*  402 */     return Settings.CODEC.fieldOf("properties").forGetter(AbstractBlock::getSettings);
/*      */   }
/*      */   
/*      */   public static <B extends Block> MapCodec<B> createCodec(Function<Settings, B> blockFromSettings) {
/*  406 */     return RecordCodecBuilder.mapCodec(instance -> instance.group((App)createSettingsCodec()).apply((Applicative)instance, function));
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
/*      */   protected void prepare(BlockState state, WorldAccess world, BlockPos pos, int flags, int maxUpdateDepth) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected boolean canPathfindThrough(BlockState state, NavigationType type) {
/*  436 */     switch (null.field_10659[type.ordinal()]) {
/*      */       case 1:
/*  438 */         return !state.isFullCube((BlockView)EmptyBlockView.INSTANCE, BlockPos.ORIGIN);
/*      */       case 2:
/*  440 */         return state.getFluidState().isIn(FluidTags.WATER);
/*      */       case 3:
/*  442 */         return !state.isFullCube((BlockView)EmptyBlockView.INSTANCE, BlockPos.ORIGIN);
/*      */     } 
/*  444 */     return false;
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) {
/*  501 */     return state;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected boolean isSideInvisible(BlockState state, BlockState stateFrom, Direction direction) {
/*  508 */     return false;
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
/*      */   protected void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, @Nullable WireOrientation wireOrientation, boolean notify) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void onStateReplaced(BlockState state, ServerWorld world, BlockPos pos, boolean moved) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void onExploded(BlockState state, ServerWorld world, BlockPos pos, Explosion explosion, BiConsumer<ItemStack, BlockPos> stackMerger) {
/*  554 */     if (state.isAir() || explosion.getDestructionType() == Explosion.DestructionType.TRIGGER_BLOCK)
/*  555 */       return;  Block block = state.getBlock();
/*  556 */     boolean bl = explosion.getCausingEntity() instanceof PlayerEntity;
/*  557 */     if (block.shouldDropItemsOnExplosion(explosion)) {
/*  558 */       BlockEntity blockEntity = state.hasBlockEntity() ? world.getBlockEntity(pos) : null;
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  563 */       LootWorldContext.Builder builder = (new LootWorldContext.Builder(world)).add(LootContextParameters.ORIGIN, Vec3d.ofCenter((Vec3i)pos)).add(LootContextParameters.TOOL, ItemStack.EMPTY).addOptional(LootContextParameters.BLOCK_ENTITY, blockEntity).addOptional(LootContextParameters.THIS_ENTITY, explosion.getEntity());
/*  564 */       if (explosion.getDestructionType() == Explosion.DestructionType.DESTROY_WITH_DECAY) {
/*  565 */         builder.add(LootContextParameters.EXPLOSION_RADIUS, Float.valueOf(explosion.getPower()));
/*      */       }
/*      */       
/*  568 */       state.onStacksDropped(world, pos, ItemStack.EMPTY, bl);
/*  569 */       state.getDroppedStacks(builder).forEach(stack -> biConsumer.accept(stack, blockPos));
/*      */     } 
/*      */     
/*  572 */     world.setBlockState(pos, Blocks.AIR.getDefaultState(), 3);
/*  573 */     block.onDestroyedByExplosion(world, pos, explosion);
/*      */   }
/*      */ 
/*      */   
/*      */   protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
/*  578 */     return (ActionResult)ActionResult.PASS;
/*      */   }
/*      */   
/*      */   protected ActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
/*  582 */     return (ActionResult)ActionResult.PASS_TO_DEFAULT_BLOCK_ACTION;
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
/*      */   protected boolean onSyncedBlockEvent(BlockState state, World world, BlockPos pos, int type, int data) {
/*  594 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected BlockRenderType getRenderType(BlockState state) {
/*  603 */     return BlockRenderType.MODEL;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected boolean hasSidedTransparency(BlockState state) {
/*  612 */     return false;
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
/*      */   protected boolean emitsRedstonePower(BlockState state) {
/*  626 */     return false;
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
/*      */   protected FluidState getFluidState(BlockState state) {
/*  639 */     return Fluids.EMPTY.getDefaultState();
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
/*      */   protected boolean hasComparatorOutput(BlockState state) {
/*  653 */     return false;
/*      */   }
/*      */   
/*      */   protected float getMaxHorizontalModelOffset() {
/*  657 */     return 0.25F;
/*      */   }
/*      */   
/*      */   protected float getVerticalModelOffsetMultiplier() {
/*  661 */     return 0.2F;
/*      */   }
/*      */ 
/*      */   
/*      */   public FeatureSet getRequiredFeatures() {
/*  666 */     return this.requiredFeatures;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected BlockState rotate(BlockState state, BlockRotation rotation) {
/*  677 */     return state;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected BlockState mirror(BlockState state, BlockMirror mirror) {
/*  688 */     return state;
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
/*      */   protected boolean canReplace(BlockState state, ItemPlacementContext context) {
/*  707 */     return (state.isReplaceable() && (context.getStack().isEmpty() || !context.getStack().isOf(asItem())));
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
/*      */   protected boolean canBucketPlace(BlockState state, Fluid fluid) {
/*  725 */     return (state.isReplaceable() || !state.isSolid());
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected List<ItemStack> getDroppedStacks(BlockState state, LootWorldContext.Builder builder) {
/*  749 */     if (this.lootTableKey.isEmpty()) {
/*  750 */       return Collections.emptyList();
/*      */     }
/*  752 */     LootWorldContext lootWorldContext = builder.add(LootContextParameters.BLOCK_STATE, state).build(LootContextTypes.BLOCK);
/*  753 */     ServerWorld serverWorld = lootWorldContext.getWorld();
/*  754 */     LootTable lootTable = serverWorld.getServer().getReloadableRegistries().getLootTable(this.lootTableKey.get());
/*  755 */     return (List<ItemStack>)lootTable.generateLoot(lootWorldContext);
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
/*      */   protected long getRenderingSeed(BlockState state, BlockPos pos) {
/*  768 */     return MathHelper.hashCode((Vec3i)pos);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected VoxelShape getCullingShape(BlockState state) {
/*  775 */     return state.getOutlineShape((BlockView)EmptyBlockView.INSTANCE, BlockPos.ORIGIN);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected VoxelShape getSidesShape(BlockState state, BlockView world, BlockPos pos) {
/*  782 */     return getCollisionShape(state, world, pos, ShapeContext.absent());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected VoxelShape getRaycastShape(BlockState state, BlockView world, BlockPos pos) {
/*  789 */     return VoxelShapes.empty();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected int getOpacity(BlockState state) {
/*  796 */     if (state.isOpaqueFullCube()) {
/*  797 */       return 15;
/*      */     }
/*  799 */     return state.isTransparent() ? 0 : 1;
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   protected NamedScreenHandlerFactory createScreenHandlerFactory(BlockState state, World world, BlockPos pos) {
/*  825 */     return null;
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
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/*  848 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected float getAmbientOcclusionLightLevel(BlockState state, BlockView world, BlockPos pos) {
/*  855 */     return state.isFullCube(world, pos) ? 0.2F : 1.0F;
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
/*      */   protected int getComparatorOutput(BlockState state, World world, BlockPos pos) {
/*  867 */     return 0;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  874 */     return VoxelShapes.fullCube();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected VoxelShape getCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  881 */     return this.collidable ? state.getOutlineShape(world, pos) : VoxelShapes.empty();
/*      */   }
/*      */   
/*      */   protected VoxelShape getInsideCollisionShape(BlockState state, BlockView world, BlockPos pos, Entity entity) {
/*  885 */     return VoxelShapes.fullCube();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected boolean isShapeFullCube(BlockState state, BlockView world, BlockPos pos) {
/*  892 */     return Block.isShapeFullCube(state.getCollisionShape(world, pos));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected VoxelShape getCameraCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  899 */     return getCollisionShape(state, world, pos, context);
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
/*      */ 
/*      */ 
/*      */   
/*      */   protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected float calcBlockBreakingDelta(BlockState state, PlayerEntity player, BlockView world, BlockPos pos) {
/*  960 */     float f = state.getHardness(world, pos);
/*  961 */     if (f == -1.0F) {
/*  962 */       return 0.0F;
/*      */     }
/*  964 */     int i = player.canHarvest(state) ? 30 : 100;
/*  965 */     return player.getBlockBreakingSpeed(state) / f / i;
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
/*      */   protected void onStacksDropped(BlockState state, ServerWorld world, BlockPos pos, ItemStack tool, boolean dropExperience) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void onBlockBreakStart(BlockState state, World world, BlockPos pos, PlayerEntity player) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected int getWeakRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) {
/* 1018 */     return 0;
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity, EntityCollisionHandler handler) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected int getStrongRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) {
/* 1064 */     return 0;
/*      */   }
/*      */   
/*      */   public final Optional<RegistryKey<LootTable>> getLootTableKey() {
/* 1068 */     return this.lootTableKey;
/*      */   }
/*      */   
/*      */   public final String getTranslationKey() {
/* 1072 */     return this.translationKey;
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
/*      */   protected void onProjectileHit(World world, BlockState state, BlockHitResult hit, ProjectileEntity projectile) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected boolean isTransparent(BlockState state) {
/* 1098 */     return (!Block.isShapeFullCube(state.getOutlineShape((BlockView)EmptyBlockView.INSTANCE, BlockPos.ORIGIN)) && state.getFluidState().isEmpty());
/*      */   }
/*      */   
/*      */   protected boolean hasRandomTicks(BlockState state) {
/* 1102 */     return this.randomTicks;
/*      */   }
/*      */   
/*      */   protected BlockSoundGroup getSoundGroup(BlockState state) {
/* 1106 */     return this.soundGroup;
/*      */   }
/*      */   
/*      */   protected ItemStack getPickStack(WorldView world, BlockPos pos, BlockState state, boolean includeData) {
/* 1110 */     return new ItemStack((ItemConvertible)asItem());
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
/*      */ 
/*      */   
/*      */   public MapColor getDefaultMapColor() {
/* 1131 */     return this.settings.mapColorProvider.apply(asBlock().getDefaultState());
/*      */   }
/*      */   
/*      */   public float getHardness() {
/* 1135 */     return this.settings.hardness;
/*      */   }
/*      */   protected abstract MapCodec<? extends Block> getCodec();
/*      */   public abstract Item asItem();
/*      */   protected abstract Block asBlock();
/* 1140 */   public static abstract class AbstractBlockState extends State<Block, BlockState> { private static final Direction[] DIRECTIONS = Direction.values(); private static final VoxelShape[] EMPTY_CULLING_FACES; private static final VoxelShape[] FULL_CULLING_FACES; private final int luminance; private final boolean hasSidedTransparency; private final boolean isAir; private final boolean burnable; @Deprecated private final boolean liquid; @Deprecated private boolean solid; private final PistonBehavior pistonBehavior; private final MapColor mapColor; private final float hardness; private final boolean toolRequired; private final boolean opaque; private final AbstractBlock.ContextPredicate solidBlockPredicate; private final AbstractBlock.ContextPredicate suffocationPredicate; static { EMPTY_CULLING_FACES = (VoxelShape[])Util.make(new VoxelShape[DIRECTIONS.length], direction -> Arrays.fill((Object[])direction, VoxelShapes.empty()));
/*      */       
/* 1142 */       FULL_CULLING_FACES = (VoxelShape[])Util.make(new VoxelShape[DIRECTIONS.length], direction -> Arrays.fill((Object[])direction, VoxelShapes.fullCube())); }
/*      */ 
/*      */ 
/*      */     
/*      */     private final AbstractBlock.ContextPredicate blockVisionPredicate;
/*      */     
/*      */     private final AbstractBlock.ContextPredicate postProcessPredicate;
/*      */     
/*      */     private final AbstractBlock.ContextPredicate emissiveLightingPredicate;
/*      */     
/*      */     @Nullable
/*      */     private final AbstractBlock.Offsetter offsetter;
/*      */     
/*      */     private final boolean blockBreakParticles;
/*      */     
/*      */     private final NoteBlockInstrument instrument;
/*      */     
/*      */     private final boolean replaceable;
/*      */     
/*      */     @Nullable
/*      */     private ShapeCache shapeCache;
/*      */     
/*      */     private FluidState fluidState;
/*      */     
/*      */     private boolean ticksRandomly;
/*      */     
/*      */     private boolean opaqueFullCube;
/*      */     
/*      */     private VoxelShape cullingShape;
/*      */     
/*      */     private VoxelShape[] cullingFaces;
/*      */     
/*      */     private boolean transparent;
/*      */     private int opacity;
/*      */     
/*      */     protected AbstractBlockState(Block block, Reference2ObjectArrayMap<Property<?>, Comparable<?>> propertyMap, MapCodec<BlockState> codec) {
/* 1178 */       super(block, propertyMap, codec); this.fluidState = Fluids.EMPTY.getDefaultState();
/* 1179 */       AbstractBlock.Settings settings = block.settings;
/* 1180 */       this.luminance = settings.luminance.applyAsInt(asBlockState());
/* 1181 */       this.hasSidedTransparency = block.hasSidedTransparency(asBlockState());
/* 1182 */       this.isAir = settings.isAir;
/* 1183 */       this.burnable = settings.burnable;
/* 1184 */       this.liquid = settings.liquid;
/* 1185 */       this.pistonBehavior = settings.pistonBehavior;
/* 1186 */       this.mapColor = settings.mapColorProvider.apply(asBlockState());
/* 1187 */       this.hardness = settings.hardness;
/* 1188 */       this.toolRequired = settings.toolRequired;
/* 1189 */       this.opaque = settings.opaque;
/* 1190 */       this.solidBlockPredicate = settings.solidBlockPredicate;
/* 1191 */       this.suffocationPredicate = settings.suffocationPredicate;
/* 1192 */       this.blockVisionPredicate = settings.blockVisionPredicate;
/* 1193 */       this.postProcessPredicate = settings.postProcessPredicate;
/* 1194 */       this.emissiveLightingPredicate = settings.emissiveLightingPredicate;
/* 1195 */       this.offsetter = settings.offsetter;
/* 1196 */       this.blockBreakParticles = settings.blockBreakParticles;
/* 1197 */       this.instrument = settings.instrument;
/* 1198 */       this.replaceable = settings.replaceable;
/*      */     }
/*      */     
/*      */     private boolean shouldBeSolid() {
/* 1202 */       if (((Block)this.owner).settings.forceSolid)
/* 1203 */         return true; 
/* 1204 */       if (((Block)this.owner).settings.forceNotSolid)
/* 1205 */         return false; 
/* 1206 */       if (this.shapeCache == null) {
/* 1207 */         return false;
/*      */       }
/* 1209 */       VoxelShape voxelShape = this.shapeCache.collisionShape;
/* 1210 */       if (voxelShape.isEmpty()) {
/* 1211 */         return false;
/*      */       }
/* 1213 */       Box box = voxelShape.getBoundingBox();
/* 1214 */       return (box.getAverageSideLength() >= 0.7291666666666666D) ? true : ((box.getLengthY() >= 1.0D));
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public void initShapeCache() {
/* 1220 */       this.fluidState = ((Block)this.owner).getFluidState(asBlockState());
/* 1221 */       this.ticksRandomly = ((Block)this.owner).hasRandomTicks(asBlockState());
/* 1222 */       if (!getBlock().hasDynamicBounds()) {
/* 1223 */         this.shapeCache = new ShapeCache(asBlockState());
/*      */       }
/*      */       
/* 1226 */       this.solid = shouldBeSolid();
/* 1227 */       this.cullingShape = this.opaque ? ((Block)this.owner).getCullingShape(asBlockState()) : VoxelShapes.empty();
/* 1228 */       this.opaqueFullCube = Block.isShapeFullCube(this.cullingShape);
/* 1229 */       if (this.cullingShape.isEmpty()) {
/* 1230 */         this.cullingFaces = EMPTY_CULLING_FACES;
/* 1231 */       } else if (this.opaqueFullCube) {
/* 1232 */         this.cullingFaces = FULL_CULLING_FACES;
/*      */       } else {
/* 1234 */         this.cullingFaces = new VoxelShape[DIRECTIONS.length];
/*      */         
/* 1236 */         for (Direction direction : DIRECTIONS) {
/* 1237 */           this.cullingFaces[direction.ordinal()] = this.cullingShape.getFace(direction);
/*      */         }
/*      */       } 
/*      */       
/* 1241 */       this.transparent = ((Block)this.owner).isTransparent(asBlockState());
/* 1242 */       this.opacity = ((Block)this.owner).getOpacity(asBlockState());
/*      */     }
/*      */     
/*      */     public Block getBlock() {
/* 1246 */       return (Block)this.owner;
/*      */     }
/*      */     
/*      */     public RegistryEntry<Block> getRegistryEntry() {
/* 1250 */       return (RegistryEntry<Block>)((Block)this.owner).getRegistryEntry();
/*      */     }
/*      */     
/*      */     @Deprecated
/*      */     public boolean blocksMovement() {
/* 1255 */       Block block = getBlock();
/* 1256 */       return (block != Blocks.COBWEB && block != Blocks.BAMBOO_SAPLING && isSolid());
/*      */     }
/*      */     
/*      */     @Deprecated
/*      */     public boolean isSolid() {
/* 1261 */       return this.solid;
/*      */     }
/*      */     
/*      */     public boolean allowsSpawning(BlockView world, BlockPos pos, EntityType<?> type) {
/* 1265 */       return (getBlock()).settings.allowsSpawningPredicate.test(asBlockState(), world, pos, type);
/*      */     }
/*      */     
/*      */     public boolean isTransparent() {
/* 1269 */       return this.transparent;
/*      */     }
/*      */     
/*      */     public int getOpacity() {
/* 1273 */       return this.opacity;
/*      */     }
/*      */     
/*      */     public VoxelShape getCullingFace(Direction direction) {
/* 1277 */       return this.cullingFaces[direction.ordinal()];
/*      */     }
/*      */     
/*      */     public VoxelShape getCullingShape() {
/* 1281 */       return this.cullingShape;
/*      */     }
/*      */     
/*      */     public boolean exceedsCube() {
/* 1285 */       return (this.shapeCache == null || this.shapeCache.exceedsCube);
/*      */     }
/*      */     
/*      */     public boolean hasSidedTransparency() {
/* 1289 */       return this.hasSidedTransparency;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public int getLuminance() {
/* 1296 */       return this.luminance;
/*      */     }
/*      */     
/*      */     public boolean isAir() {
/* 1300 */       return this.isAir;
/*      */     }
/*      */     
/*      */     public boolean isBurnable() {
/* 1304 */       return this.burnable;
/*      */     }
/*      */     
/*      */     @Deprecated
/*      */     public boolean isLiquid() {
/* 1309 */       return this.liquid;
/*      */     }
/*      */     
/*      */     public MapColor getMapColor(BlockView world, BlockPos pos) {
/* 1313 */       return this.mapColor;
/*      */     }
/*      */     
/*      */     public BlockState rotate(BlockRotation rotation) {
/* 1317 */       return getBlock().rotate(asBlockState(), rotation);
/*      */     }
/*      */     
/*      */     public BlockState mirror(BlockMirror mirror) {
/* 1321 */       return getBlock().mirror(asBlockState(), mirror);
/*      */     }
/*      */     
/*      */     public BlockRenderType getRenderType() {
/* 1325 */       return getBlock().getRenderType(asBlockState());
/*      */     }
/*      */     
/*      */     public boolean hasEmissiveLighting(BlockView world, BlockPos pos) {
/* 1329 */       return this.emissiveLightingPredicate.test(asBlockState(), world, pos);
/*      */     }
/*      */     
/*      */     public float getAmbientOcclusionLightLevel(BlockView world, BlockPos pos) {
/* 1333 */       return getBlock().getAmbientOcclusionLightLevel(asBlockState(), world, pos);
/*      */     }
/*      */     
/*      */     public boolean isSolidBlock(BlockView world, BlockPos pos) {
/* 1337 */       return this.solidBlockPredicate.test(asBlockState(), world, pos);
/*      */     }
/*      */     
/*      */     public boolean emitsRedstonePower() {
/* 1341 */       return getBlock().emitsRedstonePower(asBlockState());
/*      */     }
/*      */     
/*      */     public int getWeakRedstonePower(BlockView world, BlockPos pos, Direction direction) {
/* 1345 */       return getBlock().getWeakRedstonePower(asBlockState(), world, pos, direction);
/*      */     }
/*      */     
/*      */     public boolean hasComparatorOutput() {
/* 1349 */       return getBlock().hasComparatorOutput(asBlockState());
/*      */     }
/*      */     
/*      */     public int getComparatorOutput(World world, BlockPos pos) {
/* 1353 */       return getBlock().getComparatorOutput(asBlockState(), world, pos);
/*      */     }
/*      */     
/*      */     public float getHardness(BlockView world, BlockPos pos) {
/* 1357 */       return this.hardness;
/*      */     }
/*      */     
/*      */     public float calcBlockBreakingDelta(PlayerEntity player, BlockView world, BlockPos pos) {
/* 1361 */       return getBlock().calcBlockBreakingDelta(asBlockState(), player, world, pos);
/*      */     }
/*      */     
/*      */     public int getStrongRedstonePower(BlockView world, BlockPos pos, Direction direction) {
/* 1365 */       return getBlock().getStrongRedstonePower(asBlockState(), world, pos, direction);
/*      */     }
/*      */     
/*      */     public PistonBehavior getPistonBehavior() {
/* 1369 */       return this.pistonBehavior;
/*      */     }
/*      */     
/*      */     public boolean isOpaqueFullCube() {
/* 1373 */       return this.opaqueFullCube;
/*      */     }
/*      */     
/*      */     public boolean isOpaque() {
/* 1377 */       return this.opaque;
/*      */     }
/*      */     
/*      */     public boolean isSideInvisible(BlockState state, Direction direction) {
/* 1381 */       return getBlock().isSideInvisible(asBlockState(), state, direction);
/*      */     }
/*      */     
/*      */     public VoxelShape getOutlineShape(BlockView world, BlockPos pos) {
/* 1385 */       return getOutlineShape(world, pos, ShapeContext.absent());
/*      */     }
/*      */     
/*      */     public VoxelShape getOutlineShape(BlockView world, BlockPos pos, ShapeContext context) {
/* 1389 */       return getBlock().getOutlineShape(asBlockState(), world, pos, context);
/*      */     }
/*      */     
/*      */     public VoxelShape getCollisionShape(BlockView world, BlockPos pos) {
/* 1393 */       return (this.shapeCache != null) ? this.shapeCache.collisionShape : getCollisionShape(world, pos, ShapeContext.absent());
/*      */     }
/*      */     
/*      */     public VoxelShape getCollisionShape(BlockView world, BlockPos pos, ShapeContext context) {
/* 1397 */       return getBlock().getCollisionShape(asBlockState(), world, pos, context);
/*      */     }
/*      */     
/*      */     public VoxelShape getInsideCollisionShape(BlockView blockView, BlockPos pos, Entity entity) {
/* 1401 */       return getBlock().getInsideCollisionShape(asBlockState(), blockView, pos, entity);
/*      */     }
/*      */     
/*      */     public VoxelShape getSidesShape(BlockView world, BlockPos pos) {
/* 1405 */       return getBlock().getSidesShape(asBlockState(), world, pos);
/*      */     }
/*      */     
/*      */     public VoxelShape getCameraCollisionShape(BlockView world, BlockPos pos, ShapeContext context) {
/* 1409 */       return getBlock().getCameraCollisionShape(asBlockState(), world, pos, context);
/*      */     }
/*      */     
/*      */     public VoxelShape getRaycastShape(BlockView world, BlockPos pos) {
/* 1413 */       return getBlock().getRaycastShape(asBlockState(), world, pos);
/*      */     }
/*      */     
/*      */     public final boolean hasSolidTopSurface(BlockView world, BlockPos pos, Entity entity) {
/* 1417 */       return isSolidSurface(world, pos, entity, Direction.UP);
/*      */     }
/*      */     
/*      */     public final boolean isSolidSurface(BlockView world, BlockPos pos, Entity entity, Direction direction) {
/* 1421 */       return Block.isFaceFullSquare(getCollisionShape(world, pos, ShapeContext.of(entity)), direction);
/*      */     }
/*      */     
/*      */     public Vec3d getModelOffset(BlockPos pos) {
/* 1425 */       AbstractBlock.Offsetter offsetter = this.offsetter;
/* 1426 */       return (offsetter != null) ? offsetter.evaluate(asBlockState(), pos) : Vec3d.ZERO;
/*      */     }
/*      */     
/*      */     public boolean hasModelOffset() {
/* 1430 */       return (this.offsetter != null);
/*      */     }
/*      */     
/*      */     public boolean onSyncedBlockEvent(World world, BlockPos pos, int type, int data) {
/* 1434 */       return getBlock().onSyncedBlockEvent(asBlockState(), world, pos, type, data);
/*      */     }
/*      */     
/*      */     public void neighborUpdate(World world, BlockPos pos, Block sourceBlock, @Nullable WireOrientation wireOrientation, boolean notify) {
/* 1438 */       DebugInfoSender.sendNeighborUpdate(world, pos);
/* 1439 */       getBlock().neighborUpdate(asBlockState(), world, pos, sourceBlock, wireOrientation, notify);
/*      */     }
/*      */     
/*      */     public final void updateNeighbors(WorldAccess world, BlockPos pos, int flags) {
/* 1443 */       updateNeighbors(world, pos, flags, 512);
/*      */     }
/*      */     
/*      */     public final void updateNeighbors(WorldAccess world, BlockPos pos, int flags, int maxUpdateDepth) {
/* 1447 */       BlockPos.Mutable mutable = new BlockPos.Mutable();
/*      */       
/* 1449 */       for (Direction direction : AbstractBlock.DIRECTIONS) {
/* 1450 */         mutable.set((Vec3i)pos, direction);
/* 1451 */         world.replaceWithStateForNeighborUpdate(direction.getOpposite(), (BlockPos)mutable, pos, asBlockState(), flags, maxUpdateDepth);
/*      */       } 
/*      */     }
/*      */     
/*      */     public final void prepare(WorldAccess world, BlockPos pos, int flags) {
/* 1456 */       prepare(world, pos, flags, 512);
/*      */     }
/*      */     
/*      */     public void prepare(WorldAccess world, BlockPos pos, int flags, int maxUpdateDepth) {
/* 1460 */       getBlock().prepare(asBlockState(), world, pos, flags, maxUpdateDepth);
/*      */     }
/*      */     
/*      */     public void onBlockAdded(World world, BlockPos pos, BlockState state, boolean notify) {
/* 1464 */       getBlock().onBlockAdded(asBlockState(), world, pos, state, notify);
/*      */     }
/*      */     
/*      */     public void onStateReplaced(ServerWorld world, BlockPos pos, boolean moved) {
/* 1468 */       getBlock().onStateReplaced(asBlockState(), world, pos, moved);
/*      */     }
/*      */     
/*      */     public void onExploded(ServerWorld world, BlockPos pos, Explosion explosion, BiConsumer<ItemStack, BlockPos> stackMerger) {
/* 1472 */       getBlock().onExploded(asBlockState(), world, pos, explosion, stackMerger);
/*      */     }
/*      */     
/*      */     public void scheduledTick(ServerWorld world, BlockPos pos, Random random) {
/* 1476 */       getBlock().scheduledTick(asBlockState(), world, pos, random);
/*      */     }
/*      */     
/*      */     public void randomTick(ServerWorld world, BlockPos pos, Random random) {
/* 1480 */       getBlock().randomTick(asBlockState(), world, pos, random);
/*      */     }
/*      */     
/*      */     public void onEntityCollision(World world, BlockPos pos, Entity entity, EntityCollisionHandler entityCollisionHandler) {
/* 1484 */       getBlock().onEntityCollision(asBlockState(), world, pos, entity, entityCollisionHandler);
/*      */     }
/*      */     
/*      */     public void onStacksDropped(ServerWorld world, BlockPos pos, ItemStack tool, boolean dropExperience) {
/* 1488 */       getBlock().onStacksDropped(asBlockState(), world, pos, tool, dropExperience);
/*      */     }
/*      */     
/*      */     public List<ItemStack> getDroppedStacks(LootWorldContext.Builder builder) {
/* 1492 */       return getBlock().getDroppedStacks(asBlockState(), builder);
/*      */     }
/*      */     
/*      */     public ActionResult onUseWithItem(ItemStack stack, World world, PlayerEntity player, Hand hand, BlockHitResult hit) {
/* 1496 */       return getBlock().onUseWithItem(stack, asBlockState(), world, hit.getBlockPos(), player, hand, hit);
/*      */     }
/*      */     
/*      */     public ActionResult onUse(World world, PlayerEntity player, BlockHitResult hit) {
/* 1500 */       return getBlock().onUse(asBlockState(), world, hit.getBlockPos(), player, hit);
/*      */     }
/*      */     
/*      */     public void onBlockBreakStart(World world, BlockPos pos, PlayerEntity player) {
/* 1504 */       getBlock().onBlockBreakStart(asBlockState(), world, pos, player);
/*      */     }
/*      */     
/*      */     public boolean shouldSuffocate(BlockView world, BlockPos pos) {
/* 1508 */       return this.suffocationPredicate.test(asBlockState(), world, pos);
/*      */     }
/*      */     
/*      */     public boolean shouldBlockVision(BlockView world, BlockPos pos) {
/* 1512 */       return this.blockVisionPredicate.test(asBlockState(), world, pos);
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public BlockState getStateForNeighborUpdate(WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) {
/* 1529 */       return getBlock().getStateForNeighborUpdate(asBlockState(), world, tickView, pos, direction, neighborPos, neighborState, random);
/*      */     }
/*      */     
/*      */     public boolean canPathfindThrough(NavigationType type) {
/* 1533 */       return getBlock().canPathfindThrough(asBlockState(), type);
/*      */     }
/*      */     
/*      */     public boolean canReplace(ItemPlacementContext context) {
/* 1537 */       return getBlock().canReplace(asBlockState(), context);
/*      */     }
/*      */     
/*      */     public boolean canBucketPlace(Fluid fluid) {
/* 1541 */       return getBlock().canBucketPlace(asBlockState(), fluid);
/*      */     }
/*      */     
/*      */     public boolean isReplaceable() {
/* 1545 */       return this.replaceable;
/*      */     }
/*      */     
/*      */     public boolean canPlaceAt(WorldView world, BlockPos pos) {
/* 1549 */       return getBlock().canPlaceAt(asBlockState(), world, pos);
/*      */     }
/*      */     
/*      */     public boolean shouldPostProcess(BlockView world, BlockPos pos) {
/* 1553 */       return this.postProcessPredicate.test(asBlockState(), world, pos);
/*      */     }
/*      */     
/*      */     @Nullable
/*      */     public NamedScreenHandlerFactory createScreenHandlerFactory(World world, BlockPos pos) {
/* 1558 */       return getBlock().createScreenHandlerFactory(asBlockState(), world, pos);
/*      */     }
/*      */     
/*      */     public boolean isIn(TagKey<Block> tag) {
/* 1562 */       return getBlock().getRegistryEntry().isIn(tag);
/*      */     }
/*      */     
/*      */     public boolean isIn(TagKey<Block> tag, Predicate<AbstractBlockState> predicate) {
/* 1566 */       return (isIn(tag) && predicate.test(this));
/*      */     }
/*      */     
/*      */     public boolean isIn(RegistryEntryList<Block> blocks) {
/* 1570 */       return blocks.contains((RegistryEntry)getBlock().getRegistryEntry());
/*      */     }
/*      */     
/*      */     public boolean isOf(RegistryEntry<Block> blockEntry) {
/* 1574 */       return isOf((Block)blockEntry.value());
/*      */     }
/*      */     
/*      */     public Stream<TagKey<Block>> streamTags() {
/* 1578 */       return getBlock().getRegistryEntry().streamTags();
/*      */     }
/*      */     
/*      */     public boolean hasBlockEntity() {
/* 1582 */       return getBlock() instanceof BlockEntityProvider;
/*      */     }
/*      */     
/*      */     @Nullable
/*      */     public <T extends BlockEntity> BlockEntityTicker<T> getBlockEntityTicker(World world, BlockEntityType<T> blockEntityType) {
/* 1587 */       return (getBlock() instanceof BlockEntityProvider) ? ((BlockEntityProvider)getBlock()).getTicker(world, asBlockState(), blockEntityType) : null;
/*      */     }
/*      */     
/*      */     public boolean isOf(Block block) {
/* 1591 */       return (getBlock() == block);
/*      */     }
/*      */     
/*      */     public boolean matchesKey(RegistryKey<Block> key) {
/* 1595 */       return getBlock().getRegistryEntry().matchesKey(key);
/*      */     }
/*      */     
/*      */     public FluidState getFluidState() {
/* 1599 */       return this.fluidState;
/*      */     }
/*      */     
/*      */     public boolean hasRandomTicks() {
/* 1603 */       return this.ticksRandomly;
/*      */     }
/*      */     
/*      */     public long getRenderingSeed(BlockPos pos) {
/* 1607 */       return getBlock().getRenderingSeed(asBlockState(), pos);
/*      */     }
/*      */     
/*      */     public BlockSoundGroup getSoundGroup() {
/* 1611 */       return getBlock().getSoundGroup(asBlockState());
/*      */     }
/*      */     
/*      */     public void onProjectileHit(World world, BlockState state, BlockHitResult hit, ProjectileEntity projectile) {
/* 1615 */       getBlock().onProjectileHit(world, state, hit, projectile);
/*      */     }
/*      */     
/*      */     public boolean isSideSolidFullSquare(BlockView world, BlockPos pos, Direction direction) {
/* 1619 */       return isSideSolid(world, pos, direction, SideShapeType.FULL);
/*      */     }
/*      */     
/*      */     public boolean isSideSolid(BlockView world, BlockPos pos, Direction direction, SideShapeType shapeType) {
/* 1623 */       return (this.shapeCache != null) ? this.shapeCache.isSideSolid(direction, shapeType) : shapeType.matches(asBlockState(), world, pos, direction);
/*      */     }
/*      */     
/*      */     public boolean isFullCube(BlockView world, BlockPos pos) {
/* 1627 */       return (this.shapeCache != null) ? this.shapeCache.isFullCube : getBlock().isShapeFullCube(asBlockState(), world, pos);
/*      */     }
/*      */     
/*      */     public ItemStack getPickStack(WorldView world, BlockPos pos, boolean includeData) {
/* 1631 */       return getBlock().getPickStack(world, pos, asBlockState(), includeData);
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     public boolean isToolRequired() {
/* 1637 */       return this.toolRequired;
/*      */     }
/*      */     
/*      */     public boolean hasBlockBreakParticles() {
/* 1641 */       return this.blockBreakParticles;
/*      */     }
/*      */     
/*      */     public NoteBlockInstrument getInstrument() {
/* 1645 */       return this.instrument;
/*      */     }
/*      */     protected abstract BlockState asBlockState();
/*      */     
/*      */     private static final class ShapeCache { private static final Direction[] DIRECTIONS = Direction.values();
/*      */       private static final int SHAPE_TYPE_LENGTH = (SideShapeType.values()).length;
/*      */       protected final VoxelShape collisionShape;
/*      */       protected final boolean exceedsCube;
/*      */       private final boolean[] solidSides;
/*      */       protected final boolean isFullCube;
/*      */       
/*      */       ShapeCache(BlockState state) {
/* 1657 */         Block block = state.getBlock();
/* 1658 */         this.collisionShape = block.getCollisionShape(state, (BlockView)EmptyBlockView.INSTANCE, BlockPos.ORIGIN, ShapeContext.absent());
/* 1659 */         if (!this.collisionShape.isEmpty() && state.hasModelOffset())
/*      */         {
/*      */           
/* 1662 */           throw new IllegalStateException(String.format(Locale.ROOT, "%s has a collision shape and an offset type, but is not marked as dynamicShape in its properties.", new Object[] { Registries.BLOCK.getId(block) }));
/*      */         }
/*      */ 
/*      */ 
/*      */         
/* 1667 */         this.exceedsCube = Arrays.<Direction.Axis>stream(Direction.Axis.values()).anyMatch(axis -> (this.collisionShape.getMin(axis) < 0.0D || this.collisionShape.getMax(axis) > 1.0D));
/* 1668 */         this.solidSides = new boolean[DIRECTIONS.length * SHAPE_TYPE_LENGTH];
/*      */         
/* 1670 */         for (Direction direction : DIRECTIONS) {
/* 1671 */           for (SideShapeType sideShapeType : SideShapeType.values()) {
/* 1672 */             this.solidSides[indexSolidSide(direction, sideShapeType)] = sideShapeType.matches(state, (BlockView)EmptyBlockView.INSTANCE, BlockPos.ORIGIN, direction);
/*      */           }
/*      */         } 
/*      */         
/* 1676 */         this.isFullCube = Block.isShapeFullCube(state.getCollisionShape((BlockView)EmptyBlockView.INSTANCE, BlockPos.ORIGIN));
/*      */       }
/*      */ 
/*      */       
/*      */       public boolean isSideSolid(Direction direction, SideShapeType shapeType) {
/* 1681 */         return this.solidSides[indexSolidSide(direction, shapeType)];
/*      */       }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       private static int indexSolidSide(Direction direction, SideShapeType shapeType)
/*      */       {
/* 2051 */         return direction.ordinal() * SHAPE_TYPE_LENGTH + shapeType.ordinal(); } } } private static final class ShapeCache { private static final Direction[] DIRECTIONS = Direction.values(); private static final int SHAPE_TYPE_LENGTH = (SideShapeType.values()).length; protected final VoxelShape collisionShape; protected final boolean exceedsCube; private static int indexSolidSide(Direction direction, SideShapeType shapeType) { return direction.ordinal() * SHAPE_TYPE_LENGTH + shapeType.ordinal(); } private final boolean[] solidSides; protected final boolean isFullCube; ShapeCache(BlockState state) { Block block = state.getBlock(); this.collisionShape = block.getCollisionShape(state, (BlockView)EmptyBlockView.INSTANCE, BlockPos.ORIGIN, ShapeContext.absent()); if (!this.collisionShape.isEmpty() && state.hasModelOffset()) throw new IllegalStateException(String.format(Locale.ROOT, "%s has a collision shape and an offset type, but is not marked as dynamicShape in its properties.", new Object[] { Registries.BLOCK.getId(block) }));  this.exceedsCube = Arrays.<Direction.Axis>stream(Direction.Axis.values()).anyMatch(axis -> (this.collisionShape.getMin(axis) < 0.0D || this.collisionShape.getMax(axis) > 1.0D)); this.solidSides = new boolean[DIRECTIONS.length * SHAPE_TYPE_LENGTH]; for (Direction direction : DIRECTIONS) { for (SideShapeType sideShapeType : SideShapeType.values()) this.solidSides[indexSolidSide(direction, sideShapeType)] = sideShapeType.matches(state, (BlockView)EmptyBlockView.INSTANCE, BlockPos.ORIGIN, direction);  }  this.isFullCube = Block.isShapeFullCube(state.getCollisionShape((BlockView)EmptyBlockView.INSTANCE, BlockPos.ORIGIN)); } public boolean isSideSolid(Direction direction, SideShapeType shapeType) { return this.solidSides[indexSolidSide(direction, shapeType)]; } } public static class Settings { public static final Codec<Settings> CODEC = Codec.unit(() -> create()); Function<BlockState, MapColor> mapColorProvider; boolean collidable; BlockSoundGroup soundGroup; ToIntFunction<BlockState> luminance; float resistance; float hardness; boolean toolRequired; boolean randomTicks; float slipperiness; float velocityMultiplier; float jumpVelocityMultiplier; @Nullable private RegistryKey<Block> registryKey; private RegistryKeyedValue<Block, Optional<RegistryKey<LootTable>>> lootTable; private RegistryKeyedValue<Block, String> translationKey; boolean opaque; boolean isAir; boolean burnable; @Deprecated boolean liquid; protected String getTranslationKey() { return (String)this.translationKey.get(Objects.<RegistryKey>requireNonNull(this.registryKey, "Block id not set")); }
/*      */ 
/*      */     
/*      */     @Deprecated
/*      */     boolean forceNotSolid;
/*      */     boolean forceSolid;
/*      */     PistonBehavior pistonBehavior;
/*      */     boolean blockBreakParticles;
/*      */     NoteBlockInstrument instrument;
/*      */     boolean replaceable;
/*      */     AbstractBlock.TypedContextPredicate<EntityType<?>> allowsSpawningPredicate;
/*      */     AbstractBlock.ContextPredicate solidBlockPredicate;
/*      */     AbstractBlock.ContextPredicate suffocationPredicate;
/*      */     AbstractBlock.ContextPredicate blockVisionPredicate;
/*      */     AbstractBlock.ContextPredicate postProcessPredicate;
/*      */     AbstractBlock.ContextPredicate emissiveLightingPredicate;
/*      */     boolean dynamicBounds;
/*      */     FeatureSet requiredFeatures;
/*      */     @Nullable
/*      */     AbstractBlock.Offsetter offsetter;
/*      */     
/*      */     private Settings() {
/*      */       this.mapColorProvider = (state -> MapColor.CLEAR);
/*      */       this.collidable = true;
/*      */       this.soundGroup = BlockSoundGroup.STONE;
/*      */       this.luminance = (state -> 0);
/*      */       this.slipperiness = 0.6F;
/*      */       this.velocityMultiplier = 1.0F;
/*      */       this.jumpVelocityMultiplier = 1.0F;
/*      */       this.lootTable = (registryKey -> Optional.of(RegistryKey.of(RegistryKeys.LOOT_TABLE, registryKey.getValue().withPrefixedPath("blocks/"))));
/*      */       this.translationKey = (registryKey -> Util.createTranslationKey("block", registryKey.getValue()));
/*      */       this.opaque = true;
/*      */       this.pistonBehavior = PistonBehavior.NORMAL;
/*      */       this.blockBreakParticles = true;
/*      */       this.instrument = NoteBlockInstrument.HARP;
/*      */       this.allowsSpawningPredicate = ((state, world, pos, type) -> (state.isSideSolidFullSquare(world, pos, Direction.UP) && state.getLuminance() < 14));
/*      */       this.solidBlockPredicate = ((state, world, pos) -> state.isFullCube(world, pos));
/*      */       this.blockVisionPredicate = this.suffocationPredicate = ((state, world, pos) -> (state.blocksMovement() && state.isFullCube(world, pos)));
/*      */       this.postProcessPredicate = ((state, world, pos) -> false);
/*      */       this.emissiveLightingPredicate = ((state, world, pos) -> false);
/*      */       this.requiredFeatures = FeatureFlags.VANILLA_FEATURES;
/*      */     }
/*      */     
/*      */     public static Settings create() {
/*      */       return new Settings();
/*      */     }
/*      */     
/*      */     public static Settings copy(AbstractBlock block) {
/*      */       Settings settings = copyShallow(block);
/*      */       Settings settings2 = block.settings;
/*      */       settings.jumpVelocityMultiplier = settings2.jumpVelocityMultiplier;
/*      */       settings.solidBlockPredicate = settings2.solidBlockPredicate;
/*      */       settings.allowsSpawningPredicate = settings2.allowsSpawningPredicate;
/*      */       settings.postProcessPredicate = settings2.postProcessPredicate;
/*      */       settings.suffocationPredicate = settings2.suffocationPredicate;
/*      */       settings.blockVisionPredicate = settings2.blockVisionPredicate;
/*      */       settings.lootTable = settings2.lootTable;
/*      */       settings.translationKey = settings2.translationKey;
/*      */       return settings;
/*      */     }
/*      */     
/*      */     @Deprecated
/*      */     public static Settings copyShallow(AbstractBlock block) {
/*      */       Settings settings = new Settings();
/*      */       Settings settings2 = block.settings;
/*      */       settings.hardness = settings2.hardness;
/*      */       settings.resistance = settings2.resistance;
/*      */       settings.collidable = settings2.collidable;
/*      */       settings.randomTicks = settings2.randomTicks;
/*      */       settings.luminance = settings2.luminance;
/*      */       settings.mapColorProvider = settings2.mapColorProvider;
/*      */       settings.soundGroup = settings2.soundGroup;
/*      */       settings.slipperiness = settings2.slipperiness;
/*      */       settings.velocityMultiplier = settings2.velocityMultiplier;
/*      */       settings.dynamicBounds = settings2.dynamicBounds;
/*      */       settings.opaque = settings2.opaque;
/*      */       settings.isAir = settings2.isAir;
/*      */       settings.burnable = settings2.burnable;
/*      */       settings.liquid = settings2.liquid;
/*      */       settings.forceNotSolid = settings2.forceNotSolid;
/*      */       settings.forceSolid = settings2.forceSolid;
/*      */       settings.pistonBehavior = settings2.pistonBehavior;
/*      */       settings.toolRequired = settings2.toolRequired;
/*      */       settings.offsetter = settings2.offsetter;
/*      */       settings.blockBreakParticles = settings2.blockBreakParticles;
/*      */       settings.requiredFeatures = settings2.requiredFeatures;
/*      */       settings.emissiveLightingPredicate = settings2.emissiveLightingPredicate;
/*      */       settings.instrument = settings2.instrument;
/*      */       settings.replaceable = settings2.replaceable;
/*      */       return settings;
/*      */     }
/*      */     
/*      */     public Settings mapColor(DyeColor color) {
/*      */       this.mapColorProvider = (state -> dyeColor.getMapColor());
/*      */       return this;
/*      */     }
/*      */     
/*      */     public Settings mapColor(MapColor color) {
/*      */       this.mapColorProvider = (state -> mapColor);
/*      */       return this;
/*      */     }
/*      */     
/*      */     public Settings mapColor(Function<BlockState, MapColor> mapColorProvider) {
/*      */       this.mapColorProvider = mapColorProvider;
/*      */       return this;
/*      */     }
/*      */     
/*      */     public Settings noCollision() {
/*      */       this.collidable = false;
/*      */       this.opaque = false;
/*      */       return this;
/*      */     }
/*      */     
/*      */     public Settings nonOpaque() {
/*      */       this.opaque = false;
/*      */       return this;
/*      */     }
/*      */     
/*      */     public Settings slipperiness(float slipperiness) {
/*      */       this.slipperiness = slipperiness;
/*      */       return this;
/*      */     }
/*      */     
/*      */     public Settings velocityMultiplier(float velocityMultiplier) {
/*      */       this.velocityMultiplier = velocityMultiplier;
/*      */       return this;
/*      */     }
/*      */     
/*      */     public Settings jumpVelocityMultiplier(float jumpVelocityMultiplier) {
/*      */       this.jumpVelocityMultiplier = jumpVelocityMultiplier;
/*      */       return this;
/*      */     }
/*      */     
/*      */     public Settings sounds(BlockSoundGroup soundGroup) {
/*      */       this.soundGroup = soundGroup;
/*      */       return this;
/*      */     }
/*      */     
/*      */     public Settings luminance(ToIntFunction<BlockState> luminance) {
/*      */       this.luminance = luminance;
/*      */       return this;
/*      */     }
/*      */     
/*      */     public Settings strength(float hardness, float resistance) {
/*      */       return hardness(hardness).resistance(resistance);
/*      */     }
/*      */     
/*      */     public Settings breakInstantly() {
/*      */       return strength(0.0F);
/*      */     }
/*      */     
/*      */     public Settings strength(float strength) {
/*      */       strength(strength, strength);
/*      */       return this;
/*      */     }
/*      */     
/*      */     public Settings ticksRandomly() {
/*      */       this.randomTicks = true;
/*      */       return this;
/*      */     }
/*      */     
/*      */     public Settings dynamicBounds() {
/*      */       this.dynamicBounds = true;
/*      */       return this;
/*      */     }
/*      */     
/*      */     public Settings dropsNothing() {
/*      */       this.lootTable = RegistryKeyedValue.fixed(Optional.empty());
/*      */       return this;
/*      */     }
/*      */     
/*      */     public Settings lootTable(Optional<RegistryKey<LootTable>> lootTableKey) {
/*      */       this.lootTable = RegistryKeyedValue.fixed(lootTableKey);
/*      */       return this;
/*      */     }
/*      */     
/*      */     protected Optional<RegistryKey<LootTable>> getLootTableKey() {
/*      */       return (Optional<RegistryKey<LootTable>>)this.lootTable.get(Objects.<RegistryKey>requireNonNull(this.registryKey, "Block id not set"));
/*      */     }
/*      */     
/*      */     public Settings burnable() {
/*      */       this.burnable = true;
/*      */       return this;
/*      */     }
/*      */     
/*      */     public Settings liquid() {
/*      */       this.liquid = true;
/*      */       return this;
/*      */     }
/*      */     
/*      */     public Settings solid() {
/*      */       this.forceSolid = true;
/*      */       return this;
/*      */     }
/*      */     
/*      */     @Deprecated
/*      */     public Settings notSolid() {
/*      */       this.forceNotSolid = true;
/*      */       return this;
/*      */     }
/*      */     
/*      */     public Settings pistonBehavior(PistonBehavior pistonBehavior) {
/*      */       this.pistonBehavior = pistonBehavior;
/*      */       return this;
/*      */     }
/*      */     
/*      */     public Settings air() {
/*      */       this.isAir = true;
/*      */       return this;
/*      */     }
/*      */     
/*      */     public Settings allowsSpawning(AbstractBlock.TypedContextPredicate<EntityType<?>> predicate) {
/*      */       this.allowsSpawningPredicate = predicate;
/*      */       return this;
/*      */     }
/*      */     
/*      */     public Settings solidBlock(AbstractBlock.ContextPredicate predicate) {
/*      */       this.solidBlockPredicate = predicate;
/*      */       return this;
/*      */     }
/*      */     
/*      */     public Settings suffocates(AbstractBlock.ContextPredicate predicate) {
/*      */       this.suffocationPredicate = predicate;
/*      */       return this;
/*      */     }
/*      */     
/*      */     public Settings blockVision(AbstractBlock.ContextPredicate predicate) {
/*      */       this.blockVisionPredicate = predicate;
/*      */       return this;
/*      */     }
/*      */     
/*      */     public Settings postProcess(AbstractBlock.ContextPredicate predicate) {
/*      */       this.postProcessPredicate = predicate;
/*      */       return this;
/*      */     }
/*      */     
/*      */     public Settings emissiveLighting(AbstractBlock.ContextPredicate predicate) {
/*      */       this.emissiveLightingPredicate = predicate;
/*      */       return this;
/*      */     }
/*      */     
/*      */     public Settings requiresTool() {
/*      */       this.toolRequired = true;
/*      */       return this;
/*      */     }
/*      */     
/*      */     public Settings hardness(float hardness) {
/*      */       this.hardness = hardness;
/*      */       return this;
/*      */     }
/*      */     
/*      */     public Settings resistance(float resistance) {
/*      */       this.resistance = Math.max(0.0F, resistance);
/*      */       return this;
/*      */     }
/*      */     
/*      */     public Settings offset(AbstractBlock.OffsetType offsetType) {
/*      */       switch (offsetType.ordinal()) {
/*      */         default:
/*      */           throw new MatchException(null, null);
/*      */         case 0:
/*      */         
/*      */         case 2:
/*      */         
/*      */         case 1:
/*      */           break;
/*      */       } 
/*      */       this.offsetter = ((state, pos) -> {
/*      */           Block block = state.getBlock();
/*      */           long l = MathHelper.hashCode(pos.getX(), 0, pos.getZ());
/*      */           float f = block.getMaxHorizontalModelOffset();
/*      */           double d = MathHelper.clamp((((float)(l & 0xFL) / 15.0F) - 0.5D) * 0.5D, -f, f);
/*      */           double e = MathHelper.clamp((((float)(l >> 8L & 0xFL) / 15.0F) - 0.5D) * 0.5D, -f, f);
/*      */           return new Vec3d(d, 0.0D, e);
/*      */         });
/*      */       return this;
/*      */     }
/*      */     
/*      */     public Settings noBlockBreakParticles() {
/*      */       this.blockBreakParticles = false;
/*      */       return this;
/*      */     }
/*      */     
/*      */     public Settings requires(FeatureFlag... features) {
/*      */       this.requiredFeatures = FeatureFlags.FEATURE_MANAGER.featureSetOf(features);
/*      */       return this;
/*      */     }
/*      */     
/*      */     public Settings instrument(NoteBlockInstrument instrument) {
/*      */       this.instrument = instrument;
/*      */       return this;
/*      */     }
/*      */     
/*      */     public Settings replaceable() {
/*      */       this.replaceable = true;
/*      */       return this;
/*      */     }
/*      */     
/*      */     public Settings registryKey(RegistryKey<Block> registryKey) {
/*      */       this.registryKey = registryKey;
/*      */       return this;
/*      */     }
/*      */     
/*      */     public Settings overrideTranslationKey(String translationKey) {
/*      */       this.translationKey = RegistryKeyedValue.fixed(translationKey);
/*      */       return this;
/*      */     } }
/*      */ 
/*      */   
/*      */   @FunctionalInterface
/*      */   public static interface TypedContextPredicate<A> {
/*      */     boolean test(BlockState param1BlockState, BlockView param1BlockView, BlockPos param1BlockPos, A param1A);
/*      */   }
/*      */   
/*      */   @FunctionalInterface
/*      */   public static interface Offsetter {
/*      */     Vec3d evaluate(BlockState param1BlockState, BlockPos param1BlockPos);
/*      */   }
/*      */   
/*      */   @FunctionalInterface
/*      */   public static interface ContextPredicate {
/*      */     boolean test(BlockState param1BlockState, BlockView param1BlockView, BlockPos param1BlockPos);
/*      */   }
/*      */   
/*      */   public enum OffsetType {
/*      */     NONE, XZ, XYZ;
/*      */   }
/*      */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\AbstractBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
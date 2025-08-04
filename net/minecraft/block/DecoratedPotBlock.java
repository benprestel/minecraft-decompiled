/*     */ package net.minecraft.block;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.List;
/*     */ import java.util.function.Consumer;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.entity.DecoratedPotBlockEntity;
/*     */ import net.minecraft.block.entity.Sherds;
/*     */ import net.minecraft.enchantment.EnchantmentHelper;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.projectile.ProjectileEntity;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.fluid.Fluids;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.loot.context.LootContextParameters;
/*     */ import net.minecraft.loot.context.LootWorldContext;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.EnchantmentTags;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.BlockSoundGroup;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.stat.Stats;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.BlockMirror;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.ItemScatterer;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class DecoratedPotBlock extends BlockWithEntity implements Waterloggable {
/*     */   public static final MapCodec<DecoratedPotBlock> CODEC = createCodec(DecoratedPotBlock::new);
/*     */   public static final Identifier SHERDS_DYNAMIC_DROP_ID = Identifier.ofVanilla("sherds");
/*     */   public static final EnumProperty<Direction> FACING = Properties.HORIZONTAL_FACING;
/*     */   public static final BooleanProperty CRACKED = Properties.CRACKED;
/*     */   public static final BooleanProperty WATERLOGGED = Properties.WATERLOGGED;
/*     */   private static final VoxelShape SHAPE = Block.createColumnShape(14.0D, 0.0D, 16.0D);
/*     */   
/*     */   public MapCodec<DecoratedPotBlock> getCodec() {
/*  60 */     return CODEC;
/*     */   }
/*     */   
/*     */   public DecoratedPotBlock(AbstractBlock.Settings settings) {
/*  64 */     super(settings);
/*  65 */     setDefaultState((BlockState)((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)FACING, (Comparable)Direction.NORTH)).with((Property)WATERLOGGED, Boolean.valueOf(false))).with((Property)CRACKED, Boolean.valueOf(false)));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) {
/*  79 */     if (((Boolean)state.get((Property)WATERLOGGED)).booleanValue()) {
/*  80 */       tickView.scheduleFluidTick(pos, (Fluid)Fluids.WATER, Fluids.WATER.getTickRate(world));
/*     */     }
/*     */     
/*  83 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/*  88 */     FluidState fluidState = ctx.getWorld().getFluidState(ctx.getBlockPos());
/*  89 */     return (BlockState)((BlockState)((BlockState)getDefaultState().with((Property)FACING, (Comparable)ctx.getHorizontalPlayerFacing())).with((Property)WATERLOGGED, Boolean.valueOf((fluidState.getFluid() == Fluids.WATER)))).with((Property)CRACKED, Boolean.valueOf(false));
/*     */   }
/*     */   
/*     */   protected ActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
/*     */     DecoratedPotBlockEntity decoratedPotBlockEntity;
/*  94 */     BlockEntity blockEntity = world.getBlockEntity(pos); if (blockEntity instanceof DecoratedPotBlockEntity) { decoratedPotBlockEntity = (DecoratedPotBlockEntity)blockEntity;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */        }
/*     */     
/*     */     else
/*     */     
/*     */     { 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 125 */       return (ActionResult)ActionResult.PASS; }
/*     */      if (world.isClient)
/*     */       return (ActionResult)ActionResult.SUCCESS;  ItemStack itemStack = decoratedPotBlockEntity.getStack(); if (!stack.isEmpty() && (itemStack.isEmpty() || (ItemStack.areItemsAndComponentsEqual(itemStack, stack) && itemStack.getCount() < itemStack.getMaxCount()))) { float f; decoratedPotBlockEntity.wobble(DecoratedPotBlockEntity.WobbleType.POSITIVE); player.incrementStat(Stats.USED.getOrCreateStat(stack.getItem())); ItemStack itemStack2 = stack.splitUnlessCreative(1, (LivingEntity)player); if (decoratedPotBlockEntity.isEmpty()) { decoratedPotBlockEntity.setStack(itemStack2); f = itemStack2.getCount() / itemStack2.getMaxCount(); }
/*     */       else { itemStack.increment(1); f = itemStack.getCount() / itemStack.getMaxCount(); }
/*     */        world.playSound(null, pos, SoundEvents.BLOCK_DECORATED_POT_INSERT, SoundCategory.BLOCKS, 1.0F, 0.7F + 0.5F * f); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; serverWorld.spawnParticles((ParticleEffect)ParticleTypes.DUST_PLUME, pos.getX() + 0.5D, pos.getY() + 1.2D, pos.getZ() + 0.5D, 7, 0.0D, 0.0D, 0.0D, 0.0D); }
/*     */        decoratedPotBlockEntity.markDirty(); world.emitGameEvent((Entity)player, (RegistryEntry)GameEvent.BLOCK_CHANGE, pos); return (ActionResult)ActionResult.SUCCESS; }
/* 131 */      return (ActionResult)ActionResult.PASS_TO_DEFAULT_BLOCK_ACTION; } protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) { DecoratedPotBlockEntity decoratedPotBlockEntity; BlockEntity blockEntity = world.getBlockEntity(pos); if (blockEntity instanceof DecoratedPotBlockEntity) { decoratedPotBlockEntity = (DecoratedPotBlockEntity)blockEntity;
/*     */        }
/*     */     
/*     */     else
/*     */     
/*     */     { 
/* 137 */       return (ActionResult)ActionResult.PASS; }
/*     */     
/*     */     world.playSound(null, pos, SoundEvents.BLOCK_DECORATED_POT_INSERT_FAIL, SoundCategory.BLOCKS, 1.0F, 1.0F);
/*     */     decoratedPotBlockEntity.wobble(DecoratedPotBlockEntity.WobbleType.NEGATIVE);
/*     */     world.emitGameEvent((Entity)player, (RegistryEntry)GameEvent.BLOCK_CHANGE, pos);
/*     */     return (ActionResult)ActionResult.SUCCESS; } protected boolean canPathfindThrough(BlockState state, NavigationType type) {
/* 143 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 148 */     return SHAPE;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 153 */     builder.add(new Property[] { (Property)FACING, (Property)WATERLOGGED, (Property)CRACKED });
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
/* 159 */     return (BlockEntity)new DecoratedPotBlockEntity(pos, state);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onStateReplaced(BlockState state, ServerWorld world, BlockPos pos, boolean moved) {
/* 164 */     ItemScatterer.onStateReplaced(state, (World)world, pos);
/*     */   }
/*     */ 
/*     */   
/*     */   protected List<ItemStack> getDroppedStacks(BlockState state, LootWorldContext.Builder builder) {
/* 169 */     BlockEntity blockEntity = (BlockEntity)builder.getOptional(LootContextParameters.BLOCK_ENTITY);
/* 170 */     if (blockEntity instanceof DecoratedPotBlockEntity) { DecoratedPotBlockEntity decoratedPotBlockEntity = (DecoratedPotBlockEntity)blockEntity;
/* 171 */       builder.addDynamicDrop(SHERDS_DYNAMIC_DROP_ID, lootConsumer -> {
/*     */             for (Item item : decoratedPotBlockEntity.getSherds().toList()) {
/*     */               lootConsumer.accept(item.getDefaultStack());
/*     */             }
/*     */           }); }
/*     */ 
/*     */     
/* 178 */     return super.getDroppedStacks(state, builder);
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState onBreak(World world, BlockPos pos, BlockState state, PlayerEntity player) {
/* 183 */     ItemStack itemStack = player.getMainHandStack();
/* 184 */     BlockState blockState = state;
/* 185 */     if (itemStack.isIn(ItemTags.BREAKS_DECORATED_POTS) && !EnchantmentHelper.hasAnyEnchantmentsIn(itemStack, EnchantmentTags.PREVENTS_DECORATED_POT_SHATTERING)) {
/* 186 */       blockState = (BlockState)state.with((Property)CRACKED, Boolean.valueOf(true));
/* 187 */       world.setBlockState(pos, blockState, 260);
/*     */     } 
/*     */     
/* 190 */     return super.onBreak(world, pos, blockState, player);
/*     */   }
/*     */ 
/*     */   
/*     */   protected FluidState getFluidState(BlockState state) {
/* 195 */     return ((Boolean)state.get((Property)WATERLOGGED)).booleanValue() ? Fluids.WATER.getStill(false) : super.getFluidState(state);
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockSoundGroup getSoundGroup(BlockState state) {
/* 200 */     return ((Boolean)state.get((Property)CRACKED)).booleanValue() ? BlockSoundGroup.DECORATED_POT_SHATTER : BlockSoundGroup.DECORATED_POT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onProjectileHit(World world, BlockState state, BlockHitResult hit, ProjectileEntity projectile) {
/* 205 */     BlockPos blockPos = hit.getBlockPos();
/* 206 */     if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; if (projectile.canModifyAt(serverWorld, blockPos) && projectile.canBreakBlocks(serverWorld)) {
/* 207 */         world.setBlockState(blockPos, (BlockState)state.with((Property)CRACKED, Boolean.valueOf(true)), 260);
/* 208 */         world.breakBlock(blockPos, true, (Entity)projectile);
/*     */       }  }
/*     */   
/*     */   }
/*     */   
/*     */   protected ItemStack getPickStack(WorldView world, BlockPos pos, BlockState state, boolean includeData) {
/* 214 */     BlockEntity blockEntity = world.getBlockEntity(pos); if (blockEntity instanceof DecoratedPotBlockEntity) { DecoratedPotBlockEntity decoratedPotBlockEntity = (DecoratedPotBlockEntity)blockEntity;
/* 215 */       Sherds sherds = decoratedPotBlockEntity.getSherds();
/* 216 */       return DecoratedPotBlockEntity.getStackWith(sherds); }
/*     */     
/* 218 */     return super.getPickStack(world, pos, state, includeData);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean hasComparatorOutput(BlockState state) {
/* 224 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getComparatorOutput(BlockState state, World world, BlockPos pos) {
/* 229 */     return ScreenHandler.calculateComparatorOutput(world.getBlockEntity(pos));
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState rotate(BlockState state, BlockRotation rotation) {
/* 234 */     return (BlockState)state.with((Property)FACING, (Comparable)rotation.rotate((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState mirror(BlockState state, BlockMirror mirror) {
/* 239 */     return state.rotate(mirror.getRotation((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\DecoratedPotBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
/*     */ package net.minecraft.block;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityCollisionHandler;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.fluid.Fluid;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.fluid.Fluids;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class BubbleColumnBlock extends Block implements FluidDrainable {
/*     */   public static final MapCodec<BubbleColumnBlock> CODEC = createCodec(BubbleColumnBlock::new);
/*     */   
/*     */   public MapCodec<BubbleColumnBlock> getCodec() {
/*  39 */     return CODEC;
/*     */   }
/*     */   public static final BooleanProperty DRAG = Properties.DRAG; private static final int SCHEDULED_TICK_DELAY = 5;
/*     */   public BubbleColumnBlock(AbstractBlock.Settings settings) {
/*  43 */     super(settings);
/*  44 */     setDefaultState((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)DRAG, Boolean.valueOf(true)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity, EntityCollisionHandler handler) {
/*  49 */     BlockState blockState = world.getBlockState(pos.up());
/*  50 */     boolean bl = (blockState.getCollisionShape((BlockView)world, pos).isEmpty() && blockState.getFluidState().isEmpty());
/*  51 */     if (bl) {
/*  52 */       entity.onBubbleColumnSurfaceCollision(((Boolean)state.get((Property)DRAG)).booleanValue(), pos);
/*     */     } else {
/*  54 */       entity.onBubbleColumnCollision(((Boolean)state.get((Property)DRAG)).booleanValue());
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/*  60 */     update((WorldAccess)world, pos, state, world.getBlockState(pos.down()));
/*     */   }
/*     */ 
/*     */   
/*     */   protected FluidState getFluidState(BlockState state) {
/*  65 */     return Fluids.WATER.getStill(false);
/*     */   }
/*     */   
/*     */   public static void update(WorldAccess world, BlockPos pos, BlockState state) {
/*  69 */     update(world, pos, world.getBlockState(pos), state);
/*     */   }
/*     */   
/*     */   public static void update(WorldAccess world, BlockPos pos, BlockState water, BlockState bubbleSource) {
/*  73 */     if (!isStillWater(water))
/*  74 */       return;  BlockState blockState = getBubbleState(bubbleSource);
/*  75 */     world.setBlockState(pos, blockState, 2);
/*  76 */     BlockPos.Mutable mutable = pos.mutableCopy().move(Direction.UP);
/*     */     
/*  78 */     while (isStillWater(world.getBlockState((BlockPos)mutable))) {
/*  79 */       if (!world.setBlockState((BlockPos)mutable, blockState, 2)) {
/*     */         return;
/*     */       }
/*     */       
/*  83 */       mutable.move(Direction.UP);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static boolean isStillWater(BlockState state) {
/*  89 */     return (state.isOf(Blocks.BUBBLE_COLUMN) || (state.isOf(Blocks.WATER) && state.getFluidState().getLevel() >= 8 && state.getFluidState().isStill()));
/*     */   }
/*     */   
/*     */   private static BlockState getBubbleState(BlockState state) {
/*  93 */     if (state.isOf(Blocks.BUBBLE_COLUMN))
/*  94 */       return state; 
/*  95 */     if (state.isOf(Blocks.SOUL_SAND)) {
/*  96 */       return (BlockState)Blocks.BUBBLE_COLUMN.getDefaultState().with((Property)DRAG, Boolean.valueOf(false));
/*     */     }
/*  98 */     return state.isOf(Blocks.MAGMA_BLOCK) ? (BlockState)Blocks.BUBBLE_COLUMN.getDefaultState().with((Property)DRAG, Boolean.valueOf(true)) : Blocks.WATER.getDefaultState();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
/* 104 */     double d = pos.getX();
/* 105 */     double e = pos.getY();
/* 106 */     double f = pos.getZ();
/* 107 */     if (((Boolean)state.get((Property)DRAG)).booleanValue()) {
/* 108 */       world.addImportantParticleClient((ParticleEffect)ParticleTypes.CURRENT_DOWN, d + 0.5D, e + 0.8D, f, 0.0D, 0.0D, 0.0D);
/* 109 */       if (random.nextInt(200) == 0) {
/* 110 */         world.playSoundClient(d, e, f, SoundEvents.BLOCK_BUBBLE_COLUMN_WHIRLPOOL_AMBIENT, SoundCategory.BLOCKS, 0.2F + random.nextFloat() * 0.2F, 0.9F + random.nextFloat() * 0.15F, false);
/*     */ 
/*     */ 
/*     */       
/*     */       }
/*     */ 
/*     */     
/*     */     }
/*     */     else {
/*     */ 
/*     */ 
/*     */       
/* 122 */       world.addImportantParticleClient((ParticleEffect)ParticleTypes.BUBBLE_COLUMN_UP, d + 0.5D, e, f + 0.5D, 0.0D, 0.04D, 0.0D);
/* 123 */       world.addImportantParticleClient((ParticleEffect)ParticleTypes.BUBBLE_COLUMN_UP, d + random.nextFloat(), e + random.nextFloat(), f + random.nextFloat(), 0.0D, 0.04D, 0.0D);
/* 124 */       if (random.nextInt(200) == 0) {
/* 125 */         world.playSoundClient(d, e, f, SoundEvents.BLOCK_BUBBLE_COLUMN_UPWARDS_AMBIENT, SoundCategory.BLOCKS, 0.2F + random.nextFloat() * 0.2F, 0.9F + random.nextFloat() * 0.15F, false);
/*     */       }
/*     */     } 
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
/*     */ 
/*     */   
/*     */   protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) {
/* 143 */     tickView.scheduleFluidTick(pos, (Fluid)Fluids.WATER, Fluids.WATER.getTickRate(world));
/* 144 */     if (!state.canPlaceAt(world, pos) || direction == Direction.DOWN || (direction == Direction.UP && 
/*     */       
/* 146 */       !neighborState.isOf(Blocks.BUBBLE_COLUMN) && isStillWater(neighborState))) {
/* 147 */       tickView.scheduleBlockTick(pos, this, 5);
/*     */     }
/*     */     
/* 150 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/* 155 */     BlockState blockState = world.getBlockState(pos.down());
/* 156 */     return (blockState.isOf(Blocks.BUBBLE_COLUMN) || blockState.isOf(Blocks.MAGMA_BLOCK) || blockState.isOf(Blocks.SOUL_SAND));
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 161 */     return VoxelShapes.empty();
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockRenderType getRenderType(BlockState state) {
/* 166 */     return BlockRenderType.INVISIBLE;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 171 */     builder.add(new Property[] { (Property)DRAG });
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack tryDrainFluid(@Nullable LivingEntity drainer, WorldAccess world, BlockPos pos, BlockState state) {
/* 176 */     world.setBlockState(pos, Blocks.AIR.getDefaultState(), 11);
/* 177 */     return new ItemStack((ItemConvertible)Items.WATER_BUCKET);
/*     */   }
/*     */ 
/*     */   
/*     */   public Optional<SoundEvent> getBucketFillSound() {
/* 182 */     return Fluids.WATER.getBucketFillSound();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\BubbleColumnBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
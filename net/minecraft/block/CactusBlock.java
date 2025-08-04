/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityCollisionHandler;
/*     */ import net.minecraft.entity.ai.pathing.NavigationType;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.registry.tag.FluidTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.IntProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CactusBlock
/*     */   extends Block
/*     */ {
/*     */   public static final MapCodec<CactusBlock> CODEC = createCodec(CactusBlock::new);
/*     */   public static final IntProperty AGE = Properties.AGE_15;
/*     */   public static final int MAX_AGE = 15;
/*     */   private static final VoxelShape OUTLINE_SHAPE = Block.createColumnShape(14.0D, 0.0D, 16.0D);
/*     */   
/*     */   public MapCodec<CactusBlock> getCodec() {
/*  35 */     return CODEC;
/*     */   }
/*     */   private static final VoxelShape COLLISION_SHAPE = Block.createColumnShape(14.0D, 0.0D, 15.0D); private static final int TALL_THRESHOLD = 3; private static final int FLOWER_GROWTH_AGE = 8; private static final double FLOWER_CHANCE_WHEN_SHORT = 0.1D; private static final double FLOWER_CHANCE_WHEN_TALL = 0.25D;
/*     */   public CactusBlock(AbstractBlock.Settings settings) {
/*  39 */     super(settings);
/*  40 */     setDefaultState((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)AGE, Integer.valueOf(0)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/*  45 */     if (!state.canPlaceAt((WorldView)world, pos)) {
/*  46 */       world.breakBlock(pos, true);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/*  52 */     BlockPos blockPos = pos.up();
/*  53 */     if (!world.isAir(blockPos))
/*  54 */       return;  int i = 1;
/*  55 */     int j = ((Integer)state.get((Property)AGE)).intValue();
/*     */     
/*  57 */     while (world.getBlockState(pos.down(i)).isOf(this)) {
/*  58 */       if (++i == 3 && j == 15) {
/*     */         return;
/*     */       }
/*     */     } 
/*     */     
/*  63 */     if (j == 8 && canPlaceAt(getDefaultState(), (WorldView)world, pos.up())) {
/*  64 */       double d = (i >= 3) ? 0.25D : 0.1D;
/*  65 */       if (random.nextDouble() <= d) {
/*  66 */         world.setBlockState(blockPos, Blocks.CACTUS_FLOWER.getDefaultState());
/*     */       }
/*  68 */     } else if (j == 15 && i < 3) {
/*  69 */       world.setBlockState(blockPos, getDefaultState());
/*  70 */       BlockState blockState = (BlockState)state.with((Property)AGE, Integer.valueOf(0));
/*  71 */       world.setBlockState(pos, blockState, 260);
/*  72 */       world.updateNeighbor(blockState, blockPos, this, null, false);
/*     */     } 
/*     */     
/*  75 */     if (j < 15) {
/*  76 */       world.setBlockState(pos, (BlockState)state.with((Property)AGE, Integer.valueOf(j + 1)), 260);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected VoxelShape getCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  83 */     return COLLISION_SHAPE;
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  88 */     return OUTLINE_SHAPE;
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
/* 102 */     if (!state.canPlaceAt(world, pos)) {
/* 103 */       tickView.scheduleBlockTick(pos, this, 1);
/*     */     }
/*     */     
/* 106 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/* 111 */     for (Direction direction : Direction.Type.HORIZONTAL) {
/* 112 */       BlockState blockState = world.getBlockState(pos.offset(direction));
/* 113 */       if (blockState.isSolid() || world.getFluidState(pos.offset(direction)).isIn(FluidTags.LAVA)) {
/* 114 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 118 */     BlockState blockState2 = world.getBlockState(pos.down());
/* 119 */     return ((blockState2.isOf(Blocks.CACTUS) || blockState2.isIn(BlockTags.SAND)) && !world.getBlockState(pos.up()).isLiquid());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity, EntityCollisionHandler handler) {
/* 124 */     entity.serverDamage(world.getDamageSources().cactus(), 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 129 */     builder.add(new Property[] { (Property)AGE });
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPathfindThrough(BlockState state, NavigationType type) {
/* 134 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\CactusBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
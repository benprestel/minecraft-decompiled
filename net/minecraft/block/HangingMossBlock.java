/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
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
/*     */ public class HangingMossBlock
/*     */   extends Block implements Fertilizable {
/*     */   public static final MapCodec<HangingMossBlock> CODEC = createCodec(HangingMossBlock::new);
/*     */   private static final VoxelShape SHAPE = Block.createColumnShape(14.0D, 0.0D, 16.0D);
/*     */   
/*     */   public MapCodec<HangingMossBlock> getCodec() {
/*  28 */     return CODEC;
/*     */   }
/*     */   private static final VoxelShape TIP_SHAPE = Block.createColumnShape(14.0D, 2.0D, 16.0D); public static final BooleanProperty TIP = Properties.TIP;
/*     */   public HangingMossBlock(AbstractBlock.Settings settings) {
/*  32 */     super(settings);
/*  33 */     setDefaultState((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)TIP, Boolean.valueOf(true)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  38 */     return ((Boolean)state.get((Property)TIP)).booleanValue() ? TIP_SHAPE : SHAPE;
/*     */   }
/*     */ 
/*     */   
/*     */   public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
/*  43 */     if (random.nextInt(500) == 0) {
/*  44 */       BlockState blockState = world.getBlockState(pos.up());
/*  45 */       if (blockState.isIn(BlockTags.PALE_OAK_LOGS) || blockState.isOf(Blocks.PALE_OAK_LEAVES)) {
/*  46 */         world.playSoundClient(pos.getX(), pos.getY(), pos.getZ(), SoundEvents.BLOCK_PALE_HANGING_MOSS_IDLE, SoundCategory.AMBIENT, 1.0F, 1.0F, false);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean isTransparent(BlockState state) {
/*  53 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/*  58 */     return canPlaceAt((BlockView)world, pos);
/*     */   }
/*     */   
/*     */   private boolean canPlaceAt(BlockView world, BlockPos pos) {
/*  62 */     BlockPos blockPos = pos.offset(Direction.UP);
/*  63 */     BlockState blockState = world.getBlockState(blockPos);
/*  64 */     return (MultifaceBlock.canGrowOn(world, Direction.UP, blockPos, blockState) || blockState.isOf(Blocks.PALE_HANGING_MOSS));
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
/*  78 */     if (!canPlaceAt((BlockView)world, pos)) {
/*  79 */       tickView.scheduleBlockTick(pos, this, 1);
/*     */     }
/*     */     
/*  82 */     return (BlockState)state.with((Property)TIP, Boolean.valueOf(!world.getBlockState(pos.down()).isOf(this)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/*  87 */     if (!canPlaceAt((BlockView)world, pos)) {
/*  88 */       world.breakBlock(pos, true);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/*  94 */     builder.add(new Property[] { (Property)TIP });
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) {
/*  99 */     return canGrowInto(world.getBlockState(getTipPos((BlockView)world, pos).down()));
/*     */   }
/*     */   
/*     */   private boolean canGrowInto(BlockState state) {
/* 103 */     return state.isAir();
/*     */   }
/*     */   public BlockPos getTipPos(BlockView world, BlockPos pos) {
/*     */     BlockState blockState;
/* 107 */     BlockPos.Mutable mutable = pos.mutableCopy();
/*     */ 
/*     */     
/*     */     do {
/* 111 */       mutable.move(Direction.DOWN);
/* 112 */       blockState = world.getBlockState((BlockPos)mutable);
/* 113 */     } while (blockState.isOf(this));
/*     */     
/* 115 */     return mutable.offset(Direction.UP).toImmutable();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) {
/* 120 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) {
/* 125 */     BlockPos blockPos = getTipPos((BlockView)world, pos).down();
/* 126 */     if (!canGrowInto(world.getBlockState(blockPos)))
/* 127 */       return;  world.setBlockState(blockPos, (BlockState)state.with((Property)TIP, Boolean.valueOf(true)));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\HangingMossBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
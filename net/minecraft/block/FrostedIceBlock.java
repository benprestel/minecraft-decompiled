/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.IntProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.block.WireOrientation;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class FrostedIceBlock
/*     */   extends IceBlock {
/*     */   public static final MapCodec<FrostedIceBlock> CODEC = createCodec(FrostedIceBlock::new);
/*     */   public static final int MAX_AGE = 3;
/*     */   
/*     */   public MapCodec<FrostedIceBlock> getCodec() {
/*  28 */     return CODEC;
/*     */   }
/*     */   public static final IntProperty AGE = Properties.AGE_3; private static final int NEIGHBORS_CHECKED_ON_SCHEDULED_TICK = 4; private static final int NEIGHBORS_CHECKED_ON_NEIGHBOR_UPDATE = 2;
/*     */   public FrostedIceBlock(AbstractBlock.Settings settings) {
/*  32 */     super(settings);
/*  33 */     setDefaultState((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)AGE, Integer.valueOf(0)));
/*     */   }
/*     */ 
/*     */   
/*     */   public void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) {
/*  38 */     world.scheduleBlockTick(pos, this, MathHelper.nextInt(world.getRandom(), 60, 120));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/*  43 */     if ((random.nextInt(3) == 0 || canMelt((BlockView)world, pos, 4)) && world.getLightLevel(pos) > 11 - ((Integer)state.get((Property)AGE)).intValue() - state.getOpacity())
/*     */     {
/*  45 */       if (increaseAge(state, (World)world, pos)) {
/*  46 */         BlockPos.Mutable mutable = new BlockPos.Mutable();
/*     */         
/*  48 */         for (Direction direction : Direction.values()) {
/*  49 */           mutable.set((Vec3i)pos, direction);
/*  50 */           BlockState blockState = world.getBlockState((BlockPos)mutable);
/*  51 */           if (blockState.isOf(this) && !increaseAge(blockState, (World)world, (BlockPos)mutable))
/*  52 */             world.scheduleBlockTick((BlockPos)mutable, this, MathHelper.nextInt(random, 20, 40)); 
/*     */         } 
/*     */         return;
/*     */       }  } 
/*  56 */     world.scheduleBlockTick(pos, this, MathHelper.nextInt(random, 20, 40));
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean increaseAge(BlockState state, World world, BlockPos pos) {
/*  61 */     int i = ((Integer)state.get((Property)AGE)).intValue();
/*  62 */     if (i < 3) {
/*  63 */       world.setBlockState(pos, (BlockState)state.with((Property)AGE, Integer.valueOf(i + 1)), 2);
/*  64 */       return false;
/*     */     } 
/*  66 */     melt(state, world, pos);
/*  67 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, @Nullable WireOrientation wireOrientation, boolean notify) {
/*  73 */     if (sourceBlock.getDefaultState().isOf(this) && canMelt((BlockView)world, pos, 2)) {
/*  74 */       melt(state, world, pos);
/*     */     }
/*     */     
/*  77 */     super.neighborUpdate(state, world, pos, sourceBlock, wireOrientation, notify);
/*     */   }
/*     */   
/*     */   private boolean canMelt(BlockView world, BlockPos pos, int maxNeighbors) {
/*  81 */     int i = 0;
/*  82 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*     */     
/*  84 */     for (Direction direction : Direction.values()) {
/*  85 */       mutable.set((Vec3i)pos, direction);
/*  86 */       if (world.getBlockState((BlockPos)mutable).isOf(this) && 
/*  87 */         ++i >= maxNeighbors) {
/*  88 */         return false;
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/*  93 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/*  98 */     builder.add(new Property[] { (Property)AGE });
/*     */   }
/*     */ 
/*     */   
/*     */   protected ItemStack getPickStack(WorldView world, BlockPos pos, BlockState state, boolean includeData) {
/* 103 */     return ItemStack.EMPTY;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\FrostedIceBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
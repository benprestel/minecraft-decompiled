/*     */ package net.minecraft.block;
/*     */ import com.google.common.collect.Lists;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.WeakHashMap;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.particle.DustParticleEffect;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.block.OrientationHelper;
/*     */ import net.minecraft.world.block.WireOrientation;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class RedstoneTorchBlock extends AbstractTorchBlock {
/*     */   public static final MapCodec<RedstoneTorchBlock> CODEC = createCodec(RedstoneTorchBlock::new);
/*     */   public static final BooleanProperty LIT = Properties.LIT;
/*     */   private static final Map<BlockView, List<BurnoutEntry>> BURNOUT_MAP = new WeakHashMap<>();
/*     */   public static final int field_31227 = 60;
/*     */   public static final int field_31228 = 8;
/*     */   public static final int field_31229 = 160;
/*     */   private static final int SCHEDULED_TICK_DELAY = 2;
/*     */   
/*     */   public MapCodec<? extends RedstoneTorchBlock> getCodec() {
/*  34 */     return CODEC;
/*     */   }
/*     */   
/*     */   public RedstoneTorchBlock(AbstractBlock.Settings settings) {
/*  38 */     super(settings);
/*  39 */     setDefaultState((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)LIT, Boolean.valueOf(true)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) {
/*  44 */     update(world, pos, state);
/*     */   }
/*     */   
/*     */   private void update(World world, BlockPos pos, BlockState state) {
/*  48 */     WireOrientation wireOrientation = getEmissionOrientation(world, state);
/*     */     
/*  50 */     for (Direction direction : Direction.values()) {
/*  51 */       world.updateNeighborsAlways(pos.offset(direction), this, OrientationHelper.withFrontNullable(wireOrientation, direction));
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onStateReplaced(BlockState state, ServerWorld world, BlockPos pos, boolean moved) {
/*  57 */     if (!moved) {
/*  58 */       update((World)world, pos, state);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getWeakRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) {
/*  64 */     return (((Boolean)state.get((Property)LIT)).booleanValue() && Direction.UP != direction) ? 15 : 0;
/*     */   }
/*     */   
/*     */   protected boolean shouldUnpower(World world, BlockPos pos, BlockState state) {
/*  68 */     return world.isEmittingRedstonePower(pos.down(), Direction.DOWN);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/*  73 */     boolean bl = shouldUnpower((World)world, pos, state);
/*  74 */     List<BurnoutEntry> list = BURNOUT_MAP.get(world);
/*     */     
/*  76 */     while (list != null && !list.isEmpty() && world.getTime() - ((BurnoutEntry)list.get(0)).time > 60L) {
/*  77 */       list.remove(0);
/*     */     }
/*     */     
/*  80 */     if (((Boolean)state.get((Property)LIT)).booleanValue()) {
/*  81 */       if (bl) {
/*  82 */         world.setBlockState(pos, (BlockState)state.with((Property)LIT, Boolean.valueOf(false)), 3);
/*  83 */         if (isBurnedOut((World)world, pos, true)) {
/*  84 */           world.syncWorldEvent(1502, pos, 0);
/*  85 */           world.scheduleBlockTick(pos, world.getBlockState(pos).getBlock(), 160);
/*     */         } 
/*     */       } 
/*  88 */     } else if (!bl && !isBurnedOut((World)world, pos, false)) {
/*  89 */       world.setBlockState(pos, (BlockState)state.with((Property)LIT, Boolean.valueOf(true)), 3);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, @Nullable WireOrientation wireOrientation, boolean notify) {
/*  95 */     if (((Boolean)state.get((Property)LIT)).booleanValue() == shouldUnpower(world, pos, state) && !world.getBlockTickScheduler().isTicking(pos, this)) {
/*  96 */       world.scheduleBlockTick(pos, this, 2);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getStrongRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) {
/* 102 */     return (direction == Direction.DOWN) ? state.getWeakRedstonePower(world, pos, direction) : 0;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean emitsRedstonePower(BlockState state) {
/* 107 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
/* 112 */     if (!((Boolean)state.get((Property)LIT)).booleanValue())
/* 113 */       return;  double d = pos.getX() + 0.5D + (random.nextDouble() - 0.5D) * 0.2D;
/* 114 */     double e = pos.getY() + 0.7D + (random.nextDouble() - 0.5D) * 0.2D;
/* 115 */     double f = pos.getZ() + 0.5D + (random.nextDouble() - 0.5D) * 0.2D;
/* 116 */     world.addParticleClient((ParticleEffect)DustParticleEffect.DEFAULT, d, e, f, 0.0D, 0.0D, 0.0D);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 122 */     builder.add(new Property[] { (Property)LIT });
/*     */   }
/*     */   
/*     */   private static boolean isBurnedOut(World world, BlockPos pos, boolean addNew) {
/* 126 */     List<BurnoutEntry> list = BURNOUT_MAP.computeIfAbsent(world, worldx -> Lists.newArrayList());
/* 127 */     if (addNew) {
/* 128 */       list.add(new BurnoutEntry(pos.toImmutable(), world.getTime()));
/*     */     }
/*     */     
/* 131 */     int i = 0;
/*     */     
/* 133 */     for (BurnoutEntry burnoutEntry : list) {
/* 134 */       if (burnoutEntry.pos.equals(pos) && 
/* 135 */         ++i >= 8) {
/* 136 */         return true;
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 141 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static class BurnoutEntry
/*     */   {
/*     */     final BlockPos pos;
/*     */     
/*     */     final long time;
/*     */ 
/*     */     
/*     */     public BurnoutEntry(BlockPos pos, long time) {
/* 154 */       this.pos = pos;
/* 155 */       this.time = time; } } @Nullable
/* 156 */   protected WireOrientation getEmissionOrientation(World world, BlockState state) { return OrientationHelper.getEmissionOrientation(world, null, Direction.UP); }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\RedstoneTorchBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
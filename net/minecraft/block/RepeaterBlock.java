/*     */ package net.minecraft.block;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.particle.DustParticleEffect;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.IntProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.RedstoneView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ 
/*     */ public class RepeaterBlock extends AbstractRedstoneGateBlock {
/*     */   public static final MapCodec<RepeaterBlock> CODEC = createCodec(RepeaterBlock::new);
/*     */   
/*     */   public MapCodec<RepeaterBlock> getCodec() {
/*  27 */     return CODEC;
/*     */   }
/*     */   public static final BooleanProperty LOCKED = Properties.LOCKED; public static final IntProperty DELAY = Properties.DELAY;
/*     */   public RepeaterBlock(AbstractBlock.Settings settings) {
/*  31 */     super(settings);
/*  32 */     setDefaultState((BlockState)((BlockState)((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)FACING, (Comparable)Direction.NORTH)).with((Property)DELAY, Integer.valueOf(1))).with((Property)LOCKED, Boolean.valueOf(false))).with((Property)POWERED, Boolean.valueOf(false)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
/*  37 */     if (!(player.getAbilities()).allowModifyWorld) {
/*  38 */       return (ActionResult)ActionResult.PASS;
/*     */     }
/*  40 */     world.setBlockState(pos, (BlockState)state.cycle((Property)DELAY), 3);
/*  41 */     return (ActionResult)ActionResult.SUCCESS;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected int getUpdateDelayInternal(BlockState state) {
/*  47 */     return ((Integer)state.get((Property)DELAY)).intValue() * 2;
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/*  52 */     BlockState blockState = super.getPlacementState(ctx);
/*  53 */     return (BlockState)blockState.with((Property)LOCKED, Boolean.valueOf(isLocked((WorldView)ctx.getWorld(), ctx.getBlockPos(), blockState)));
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
/*  67 */     if (direction == Direction.DOWN && !canPlaceAbove(world, neighborPos, neighborState)) {
/*  68 */       return Blocks.AIR.getDefaultState();
/*     */     }
/*  70 */     if (!world.isClient() && direction.getAxis() != ((Direction)state.get((Property)FACING)).getAxis())
/*  71 */       return (BlockState)state.with((Property)LOCKED, Boolean.valueOf(isLocked(world, pos, state))); 
/*  72 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isLocked(WorldView world, BlockPos pos, BlockState state) {
/*  78 */     return (getMaxInputLevelSides((RedstoneView)world, pos, state) > 0);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean getSideInputFromGatesOnly() {
/*  83 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
/*  88 */     if (!((Boolean)state.get((Property)POWERED)).booleanValue())
/*  89 */       return;  Direction direction = (Direction)state.get((Property)FACING);
/*  90 */     double d = pos.getX() + 0.5D + (random.nextDouble() - 0.5D) * 0.2D;
/*  91 */     double e = pos.getY() + 0.4D + (random.nextDouble() - 0.5D) * 0.2D;
/*  92 */     double f = pos.getZ() + 0.5D + (random.nextDouble() - 0.5D) * 0.2D;
/*  93 */     float g = -5.0F;
/*  94 */     if (random.nextBoolean()) {
/*  95 */       g = (((Integer)state.get((Property)DELAY)).intValue() * 2 - 1);
/*     */     }
/*     */     
/*  98 */     g /= 16.0F;
/*  99 */     double h = (g * direction.getOffsetX());
/* 100 */     double i = (g * direction.getOffsetZ());
/* 101 */     world.addParticleClient((ParticleEffect)DustParticleEffect.DEFAULT, d + h, e, f + i, 0.0D, 0.0D, 0.0D);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 107 */     builder.add(new Property[] { (Property)FACING, (Property)DELAY, (Property)LOCKED, (Property)POWERED });
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\RepeaterBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.advancement.criterion.Criteria;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.projectile.ProjectileEntity;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.stat.Stats;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.IntProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ 
/*     */ public class TargetBlock extends Block {
/*     */   public static final MapCodec<TargetBlock> CODEC = createCodec(TargetBlock::new);
/*     */   private static final IntProperty POWER = Properties.POWER;
/*     */   private static final int RECOVERABLE_POWER_DELAY = 20;
/*     */   private static final int REGULAR_POWER_DELAY = 8;
/*     */   
/*     */   public MapCodec<TargetBlock> getCodec() {
/*  32 */     return CODEC;
/*     */   }
/*     */   
/*     */   public TargetBlock(AbstractBlock.Settings settings) {
/*  36 */     super(settings);
/*  37 */     setDefaultState((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)POWER, Integer.valueOf(0)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onProjectileHit(World world, BlockState state, BlockHitResult hit, ProjectileEntity projectile) {
/*  42 */     int i = trigger((WorldAccess)world, state, hit, (Entity)projectile);
/*  43 */     Entity entity = projectile.getOwner(); if (entity instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)entity;
/*  44 */       serverPlayerEntity.incrementStat(Stats.TARGET_HIT);
/*  45 */       Criteria.TARGET_HIT.trigger(serverPlayerEntity, (Entity)projectile, hit.getPos(), i); }
/*     */   
/*     */   }
/*     */   
/*     */   private static int trigger(WorldAccess world, BlockState state, BlockHitResult hitResult, Entity entity) {
/*  50 */     int i = calculatePower(hitResult, hitResult.getPos());
/*  51 */     int j = (entity instanceof net.minecraft.entity.projectile.PersistentProjectileEntity) ? 20 : 8;
/*  52 */     if (!world.getBlockTickScheduler().isQueued(hitResult.getBlockPos(), state.getBlock())) {
/*  53 */       setPower(world, state, i, hitResult.getBlockPos(), j);
/*     */     }
/*     */     
/*  56 */     return i;
/*     */   }
/*     */   private static int calculatePower(BlockHitResult hitResult, Vec3d pos) {
/*     */     double g;
/*  60 */     Direction direction = hitResult.getSide();
/*  61 */     double d = Math.abs(MathHelper.fractionalPart(pos.x) - 0.5D);
/*  62 */     double e = Math.abs(MathHelper.fractionalPart(pos.y) - 0.5D);
/*  63 */     double f = Math.abs(MathHelper.fractionalPart(pos.z) - 0.5D);
/*  64 */     Direction.Axis axis = direction.getAxis();
/*     */     
/*  66 */     if (axis == Direction.Axis.Y) {
/*  67 */       g = Math.max(d, f);
/*  68 */     } else if (axis == Direction.Axis.Z) {
/*  69 */       g = Math.max(d, e);
/*     */     } else {
/*  71 */       g = Math.max(e, f);
/*     */     } 
/*     */     
/*  74 */     return Math.max(1, MathHelper.ceil(15.0D * MathHelper.clamp((0.5D - g) / 0.5D, 0.0D, 1.0D)));
/*     */   }
/*     */   
/*     */   private static void setPower(WorldAccess world, BlockState state, int power, BlockPos pos, int delay) {
/*  78 */     world.setBlockState(pos, (BlockState)state.with((Property)POWER, Integer.valueOf(power)), 3);
/*  79 */     world.scheduleBlockTick(pos, state.getBlock(), delay);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/*  84 */     if (((Integer)state.get((Property)POWER)).intValue() != 0) {
/*  85 */       world.setBlockState(pos, (BlockState)state.with((Property)POWER, Integer.valueOf(0)), 3);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getWeakRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) {
/*  91 */     return ((Integer)state.get((Property)POWER)).intValue();
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean emitsRedstonePower(BlockState state) {
/*  96 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 101 */     builder.add(new Property[] { (Property)POWER });
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) {
/* 106 */     if (world.isClient() || state.isOf(oldState.getBlock()))
/* 107 */       return;  if (((Integer)state.get((Property)POWER)).intValue() > 0 && !world.getBlockTickScheduler().isQueued(pos, this))
/* 108 */       world.setBlockState(pos, (BlockState)state.with((Property)POWER, Integer.valueOf(0)), 18); 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\TargetBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
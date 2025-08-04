/*     */ package net.minecraft.particle;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.intprovider.IntProvider;
/*     */ import net.minecraft.util.math.intprovider.UniformIntProvider;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ 
/*     */ public class ParticleUtil {
/*     */   public static void spawnParticle(World world, BlockPos pos, ParticleEffect effect, IntProvider count) {
/*  17 */     for (Direction direction : Direction.values()) {
/*  18 */       spawnParticles(world, pos, effect, count, direction, () -> getRandomVelocity(world.random), 0.55D);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void spawnParticles(World world, BlockPos pos, ParticleEffect effect, IntProvider count, Direction direction, Supplier<Vec3d> velocity, double offsetMultiplier) {
/*  25 */     int i = count.get(world.random);
/*     */     
/*  27 */     for (int j = 0; j < i; j++) {
/*  28 */       spawnParticle(world, pos, direction, effect, velocity.get(), offsetMultiplier);
/*     */     }
/*     */   }
/*     */   
/*     */   private static Vec3d getRandomVelocity(Random random) {
/*  33 */     return new Vec3d(MathHelper.nextDouble(random, -0.5D, 0.5D), MathHelper.nextDouble(random, -0.5D, 0.5D), MathHelper.nextDouble(random, -0.5D, 0.5D));
/*     */   }
/*     */   
/*     */   public static void spawnParticle(Direction.Axis axis, World world, BlockPos pos, double variance, ParticleEffect effect, UniformIntProvider range) {
/*  37 */     Vec3d vec3d = Vec3d.ofCenter((Vec3i)pos);
/*  38 */     boolean bl = (axis == Direction.Axis.X);
/*  39 */     boolean bl2 = (axis == Direction.Axis.Y);
/*  40 */     boolean bl3 = (axis == Direction.Axis.Z);
/*  41 */     int i = range.get(world.random);
/*     */     
/*  43 */     for (int j = 0; j < i; j++) {
/*  44 */       double d = vec3d.x + MathHelper.nextDouble(world.random, -1.0D, 1.0D) * (bl ? 0.5D : variance);
/*  45 */       double e = vec3d.y + MathHelper.nextDouble(world.random, -1.0D, 1.0D) * (bl2 ? 0.5D : variance);
/*  46 */       double f = vec3d.z + MathHelper.nextDouble(world.random, -1.0D, 1.0D) * (bl3 ? 0.5D : variance);
/*  47 */       double g = bl ? MathHelper.nextDouble(world.random, -1.0D, 1.0D) : 0.0D;
/*  48 */       double h = bl2 ? MathHelper.nextDouble(world.random, -1.0D, 1.0D) : 0.0D;
/*  49 */       double k = bl3 ? MathHelper.nextDouble(world.random, -1.0D, 1.0D) : 0.0D;
/*  50 */       world.addParticleClient(effect, d, e, f, g, h, k);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void spawnParticle(World world, BlockPos pos, Direction direction, ParticleEffect effect, Vec3d velocity, double offsetMultiplier) {
/*  55 */     Vec3d vec3d = Vec3d.ofCenter((Vec3i)pos);
/*  56 */     int i = direction.getOffsetX();
/*  57 */     int j = direction.getOffsetY();
/*  58 */     int k = direction.getOffsetZ();
/*  59 */     double d = vec3d.x + ((i == 0) ? MathHelper.nextDouble(world.random, -0.5D, 0.5D) : (i * offsetMultiplier));
/*  60 */     double e = vec3d.y + ((j == 0) ? MathHelper.nextDouble(world.random, -0.5D, 0.5D) : (j * offsetMultiplier));
/*  61 */     double f = vec3d.z + ((k == 0) ? MathHelper.nextDouble(world.random, -0.5D, 0.5D) : (k * offsetMultiplier));
/*  62 */     double g = (i == 0) ? velocity.getX() : 0.0D;
/*  63 */     double h = (j == 0) ? velocity.getY() : 0.0D;
/*  64 */     double l = (k == 0) ? velocity.getZ() : 0.0D;
/*  65 */     world.addParticleClient(effect, d, e, f, g, h, l);
/*     */   }
/*     */   
/*     */   public static void spawnParticle(World world, BlockPos pos, Random random, ParticleEffect effect) {
/*  69 */     double d = pos.getX() + random.nextDouble();
/*  70 */     double e = pos.getY() - 0.05D;
/*  71 */     double f = pos.getZ() + random.nextDouble();
/*  72 */     world.addParticleClient(effect, d, e, f, 0.0D, 0.0D, 0.0D);
/*     */   }
/*     */   
/*     */   public static void spawnParticlesAround(WorldAccess world, BlockPos pos, int count, ParticleEffect effect) {
/*  76 */     double d = 0.5D;
/*  77 */     BlockState blockState = world.getBlockState(pos);
/*  78 */     double e = blockState.isAir() ? 1.0D : blockState.getOutlineShape((BlockView)world, pos).getMax(Direction.Axis.Y);
/*  79 */     spawnParticlesAround(world, pos, count, 0.5D, e, true, effect);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void spawnParticlesAround(WorldAccess world, BlockPos pos, int count, double horizontalOffset, double verticalOffset, boolean force, ParticleEffect effect) {
/*  85 */     Random random = world.getRandom();
/*     */     
/*  87 */     for (int i = 0; i < count; i++) {
/*  88 */       double d = random.nextGaussian() * 0.02D;
/*  89 */       double e = random.nextGaussian() * 0.02D;
/*  90 */       double f = random.nextGaussian() * 0.02D;
/*  91 */       double g = 0.5D - horizontalOffset;
/*  92 */       double h = pos.getX() + g + random.nextDouble() * horizontalOffset * 2.0D;
/*  93 */       double j = pos.getY() + random.nextDouble() * verticalOffset;
/*  94 */       double k = pos.getZ() + g + random.nextDouble() * horizontalOffset * 2.0D;
/*  95 */       if (force || !world.getBlockState(BlockPos.ofFloored(h, j, k).down()).isAir()) {
/*  96 */         world.addParticleClient(effect, h, j, k, d, e, f);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void spawnSmashAttackParticles(WorldAccess world, BlockPos pos, int count) {
/* 102 */     Vec3d vec3d = pos.toCenterPos().add(0.0D, 0.5D, 0.0D);
/* 103 */     BlockStateParticleEffect blockStateParticleEffect = new BlockStateParticleEffect(ParticleTypes.DUST_PILLAR, world.getBlockState(pos));
/*     */     int i;
/* 105 */     for (i = 0; i < count / 3.0F; i++) {
/* 106 */       double d = vec3d.x + world.getRandom().nextGaussian() / 2.0D;
/* 107 */       double e = vec3d.y;
/* 108 */       double f = vec3d.z + world.getRandom().nextGaussian() / 2.0D;
/* 109 */       double g = world.getRandom().nextGaussian() * 0.20000000298023224D;
/* 110 */       double h = world.getRandom().nextGaussian() * 0.20000000298023224D;
/* 111 */       double j = world.getRandom().nextGaussian() * 0.20000000298023224D;
/* 112 */       world.addParticleClient(blockStateParticleEffect, d, e, f, g, h, j);
/*     */     } 
/*     */     
/* 115 */     for (i = 0; i < count / 1.5F; i++) {
/* 116 */       double d = vec3d.x + 3.5D * Math.cos(i) + world.getRandom().nextGaussian() / 2.0D;
/* 117 */       double e = vec3d.y;
/* 118 */       double f = vec3d.z + 3.5D * Math.sin(i) + world.getRandom().nextGaussian() / 2.0D;
/* 119 */       double g = world.getRandom().nextGaussian() * 0.05000000074505806D;
/* 120 */       double h = world.getRandom().nextGaussian() * 0.05000000074505806D;
/* 121 */       double j = world.getRandom().nextGaussian() * 0.05000000074505806D;
/* 122 */       world.addParticleClient(blockStateParticleEffect, d, e, f, g, h, j);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\particle\ParticleUtil.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
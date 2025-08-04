/*     */ package net.minecraft.entity.ai.goal;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.entity.mob.PathAwareEntity;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.particle.ItemStackParticleEffect;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkSectionPos;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.GameRules;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.chunk.Chunk;
/*     */ import net.minecraft.world.chunk.ChunkStatus;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class StepAndDestroyBlockGoal extends MoveToTargetPosGoal {
/*     */   private final Block targetBlock;
/*     */   private final MobEntity stepAndDestroyMob;
/*     */   
/*     */   public StepAndDestroyBlockGoal(Block targetBlock, PathAwareEntity mob, double speed, int maxYDifference) {
/*  31 */     super(mob, speed, 24, maxYDifference);
/*  32 */     this.targetBlock = targetBlock;
/*  33 */     this.stepAndDestroyMob = (MobEntity)mob;
/*     */   }
/*     */   private int counter; private static final int MAX_COOLDOWN = 20;
/*     */   
/*     */   public boolean canStart() {
/*  38 */     if (!getServerWorld((Entity)this.stepAndDestroyMob).getGameRules().getBoolean(GameRules.DO_MOB_GRIEFING))
/*  39 */       return false; 
/*  40 */     if (this.cooldown > 0) {
/*  41 */       this.cooldown--;
/*  42 */       return false;
/*  43 */     }  if (findTargetPos()) {
/*  44 */       this.cooldown = toGoalTicks(20);
/*  45 */       return true;
/*     */     } 
/*  47 */     this.cooldown = getInterval(this.mob);
/*  48 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void stop() {
/*  54 */     super.stop();
/*  55 */     this.stepAndDestroyMob.fallDistance = 1.0D;
/*     */   }
/*     */ 
/*     */   
/*     */   public void start() {
/*  60 */     super.start();
/*  61 */     this.counter = 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public void tickStepping(WorldAccess world, BlockPos pos) {}
/*     */ 
/*     */   
/*     */   public void onDestroyBlock(World world, BlockPos pos) {}
/*     */ 
/*     */   
/*     */   public void tick() {
/*  72 */     super.tick();
/*  73 */     World world = this.stepAndDestroyMob.getWorld();
/*  74 */     BlockPos blockPos = this.stepAndDestroyMob.getBlockPos();
/*  75 */     BlockPos blockPos2 = tweakToProperPos(blockPos, (BlockView)world);
/*  76 */     Random random = this.stepAndDestroyMob.getRandom();
/*  77 */     if (hasReached() && blockPos2 != null) {
/*  78 */       if (this.counter > 0) {
/*  79 */         Vec3d vec3d = this.stepAndDestroyMob.getVelocity();
/*  80 */         this.stepAndDestroyMob.setVelocity(vec3d.x, 0.3D, vec3d.z);
/*  81 */         if (!world.isClient) {
/*  82 */           double d = 0.08D;
/*     */           
/*  84 */           ((ServerWorld)world).spawnParticles((ParticleEffect)new ItemStackParticleEffect(ParticleTypes.ITEM, new ItemStack((ItemConvertible)Items.EGG)), blockPos2
/*     */               
/*  86 */               .getX() + 0.5D, blockPos2
/*  87 */               .getY() + 0.7D, blockPos2
/*  88 */               .getZ() + 0.5D, 3, (random
/*     */               
/*  90 */               .nextFloat() - 0.5D) * 0.08D, (random
/*  91 */               .nextFloat() - 0.5D) * 0.08D, (random
/*  92 */               .nextFloat() - 0.5D) * 0.08D, 0.15000000596046448D);
/*     */         } 
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/*  98 */       if (this.counter % 2 == 0) {
/*  99 */         Vec3d vec3d = this.stepAndDestroyMob.getVelocity();
/* 100 */         this.stepAndDestroyMob.setVelocity(vec3d.x, -0.3D, vec3d.z);
/* 101 */         if (this.counter % 6 == 0) {
/* 102 */           tickStepping((WorldAccess)world, this.targetPos);
/*     */         }
/*     */       } 
/*     */       
/* 106 */       if (this.counter > 60) {
/* 107 */         world.removeBlock(blockPos2, false);
/* 108 */         if (!world.isClient) {
/* 109 */           for (int i = 0; i < 20; i++) {
/* 110 */             double d = random.nextGaussian() * 0.02D;
/* 111 */             double e = random.nextGaussian() * 0.02D;
/* 112 */             double f = random.nextGaussian() * 0.02D;
/* 113 */             ((ServerWorld)world).spawnParticles((ParticleEffect)ParticleTypes.POOF, blockPos2.getX() + 0.5D, blockPos2.getY(), blockPos2.getZ() + 0.5D, 1, d, e, f, 0.15000000596046448D);
/*     */           } 
/*     */           
/* 116 */           onDestroyBlock(world, blockPos2);
/*     */         } 
/*     */       } 
/*     */       
/* 120 */       this.counter++;
/*     */     } 
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private BlockPos tweakToProperPos(BlockPos pos, BlockView world) {
/* 126 */     if (world.getBlockState(pos).isOf(this.targetBlock)) {
/* 127 */       return pos;
/*     */     }
/* 129 */     BlockPos[] blockPoss = { pos.down(), pos.west(), pos.east(), pos.north(), pos.south(), pos.down().down() };
/*     */     
/* 131 */     for (BlockPos blockPos : blockPoss) {
/* 132 */       if (world.getBlockState(blockPos).isOf(this.targetBlock)) {
/* 133 */         return blockPos;
/*     */       }
/*     */     } 
/*     */     
/* 137 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean isTargetPos(WorldView world, BlockPos pos) {
/* 143 */     Chunk chunk = world.getChunk(ChunkSectionPos.getSectionCoord(pos.getX()), ChunkSectionPos.getSectionCoord(pos.getZ()), ChunkStatus.FULL, false);
/* 144 */     if (chunk != null)
/*     */     {
/* 146 */       return (chunk.getBlockState(pos).isOf(this.targetBlock) && chunk.getBlockState(pos.up()).isAir() && chunk.getBlockState(pos.up(2)).isAir()); }  return false;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\StepAndDestroyBlockGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
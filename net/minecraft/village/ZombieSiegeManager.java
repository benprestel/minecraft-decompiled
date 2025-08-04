/*     */ package net.minecraft.village;
/*     */ 
/*     */ import com.mojang.logging.LogUtils;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.mob.ZombieEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.registry.tag.BiomeTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.spawner.SpecialSpawner;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class ZombieSiegeManager implements SpecialSpawner {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private boolean spawned;
/*     */   private State state = State.SIEGE_DONE;
/*     */   private int remaining;
/*     */   private int countdown;
/*     */   private int startX;
/*     */   private int startY;
/*     */   private int startZ;
/*     */   
/*  31 */   public void spawn(ServerWorld world, boolean spawnMonsters, boolean spawnAnimals) { if (world.isDay() || !spawnMonsters)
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
/*  59 */       this.state = State.SIEGE_DONE;
/*  60 */       this.spawned = false; return; }  float f = world.getSkyAngle(0.0F); if (f == 0.5D)
/*     */       this.state = (world.random.nextInt(10) == 0) ? State.SIEGE_TONIGHT : State.SIEGE_DONE;  if (this.state == State.SIEGE_DONE)
/*     */       return;  if (!this.spawned)
/*     */       if (spawn(world)) { this.spawned = true; } else { return; }   if (this.countdown > 0) { this.countdown--; return; }  this.countdown = 2; if (this.remaining > 0) { trySpawnZombie(world); this.remaining--; }
/*     */     else { this.state = State.SIEGE_DONE; }
/*  65 */      } private boolean spawn(ServerWorld world) { for (PlayerEntity playerEntity : world.getPlayers()) {
/*  66 */       if (!playerEntity.isSpectator()) {
/*  67 */         BlockPos blockPos = playerEntity.getBlockPos();
/*  68 */         if (!world.isNearOccupiedPointOfInterest(blockPos) || world.getBiome(blockPos).isIn(BiomeTags.WITHOUT_ZOMBIE_SIEGES))
/*  69 */           continue;  for (int i = 0; i < 10; i++) {
/*  70 */           float f = world.random.nextFloat() * 6.2831855F;
/*  71 */           this.startX = blockPos.getX() + MathHelper.floor(MathHelper.cos(f) * 32.0F);
/*  72 */           this.startY = blockPos.getY();
/*  73 */           this.startZ = blockPos.getZ() + MathHelper.floor(MathHelper.sin(f) * 32.0F);
/*  74 */           if (getSpawnVector(world, new BlockPos(this.startX, this.startY, this.startZ)) != null) {
/*  75 */             this.countdown = 0;
/*  76 */             this.remaining = 20;
/*     */             
/*     */             break;
/*     */           } 
/*     */         } 
/*  81 */         return true;
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/*  86 */     return false; }
/*     */   
/*     */   private void trySpawnZombie(ServerWorld world) {
/*     */     ZombieEntity zombieEntity;
/*  90 */     Vec3d vec3d = getSpawnVector(world, new BlockPos(this.startX, this.startY, this.startZ));
/*  91 */     if (vec3d == null)
/*     */       return; 
/*     */     try {
/*  94 */       zombieEntity = new ZombieEntity((World)world);
/*  95 */       zombieEntity.initialize((ServerWorldAccess)world, world.getLocalDifficulty(zombieEntity.getBlockPos()), SpawnReason.EVENT, null);
/*  96 */     } catch (Exception exception) {
/*  97 */       LOGGER.warn("Failed to create zombie for village siege at {}", vec3d, exception);
/*     */       
/*     */       return;
/*     */     } 
/* 101 */     zombieEntity.refreshPositionAndAngles(vec3d.x, vec3d.y, vec3d.z, world.random.nextFloat() * 360.0F, 0.0F);
/* 102 */     world.spawnEntityAndPassengers((Entity)zombieEntity);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private Vec3d getSpawnVector(ServerWorld world, BlockPos pos) {
/* 108 */     for (int i = 0; i < 10; i++) {
/* 109 */       int j = pos.getX() + world.random.nextInt(16) - 8;
/* 110 */       int k = pos.getZ() + world.random.nextInt(16) - 8;
/* 111 */       int l = world.getTopY(Heightmap.Type.WORLD_SURFACE, j, k);
/* 112 */       BlockPos blockPos = new BlockPos(j, l, k);
/* 113 */       if (world.isNearOccupiedPointOfInterest(blockPos) && HostileEntity.canSpawnInDark(EntityType.ZOMBIE, (ServerWorldAccess)world, SpawnReason.EVENT, blockPos, world.random)) {
/* 114 */         return Vec3d.ofBottomCenter((Vec3i)blockPos);
/*     */       }
/*     */     } 
/*     */     
/* 118 */     return null;
/*     */   }
/*     */   
/*     */   private enum State {
/*     */     SIEGE_CAN_ACTIVATE, SIEGE_TONIGHT, SIEGE_DONE;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\village\ZombieSiegeManager.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
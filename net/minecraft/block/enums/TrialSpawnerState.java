/*     */ package net.minecraft.block.enums;
/*     */ 
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.UUID;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.block.ShapeContext;
/*     */ import net.minecraft.block.spawner.MobSpawnerEntry;
/*     */ import net.minecraft.block.spawner.TrialSpawnerConfig;
/*     */ import net.minecraft.block.spawner.TrialSpawnerData;
/*     */ import net.minecraft.block.spawner.TrialSpawnerLogic;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.OminousItemSpawnerEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.particle.SimpleParticleType;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.RaycastContext;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public enum TrialSpawnerState
/*     */   implements StringIdentifiable
/*     */ {
/*     */   INACTIVE("inactive", 0, ParticleEmitter.NONE, -1.0D, false),
/*     */   WAITING_FOR_PLAYERS("waiting_for_players", 4, ParticleEmitter.WAITING, 200.0D, true),
/*     */   ACTIVE("active", 8, ParticleEmitter.ACTIVE, 1000.0D, true),
/*     */   WAITING_FOR_REWARD_EJECTION("waiting_for_reward_ejection", 8, ParticleEmitter.WAITING, -1.0D, false),
/*     */   EJECTING_REWARD("ejecting_reward", 8, ParticleEmitter.WAITING, -1.0D, false),
/*     */   COOLDOWN("cooldown", 0, ParticleEmitter.COOLDOWN, -1.0D, false);
/*     */   private static final float START_EJECTING_REWARDS_COOLDOWN = 40.0F;
/*     */   private static final int BETWEEN_EJECTING_REWARDS_COOLDOWN;
/*     */   private final String id;
/*     */   
/*     */   TrialSpawnerState(String id, int luminance, ParticleEmitter particleEmitter, double displayRotationSpeed, boolean playsSound) {
/*  53 */     this.id = id;
/*  54 */     this.luminance = luminance;
/*  55 */     this.particleEmitter = particleEmitter;
/*  56 */     this.displayRotationSpeed = displayRotationSpeed;
/*  57 */     this.playsSound = playsSound;
/*     */   } private final int luminance; private final double displayRotationSpeed; private final ParticleEmitter particleEmitter; private final boolean playsSound;
/*     */   TrialSpawnerState tick(BlockPos pos, TrialSpawnerLogic logic, ServerWorld world) {
/*     */     int i;
/*  61 */     TrialSpawnerData trialSpawnerData = logic.getData();
/*  62 */     TrialSpawnerConfig trialSpawnerConfig = logic.getConfig();
/*     */     
/*  64 */     switch (ordinal()) { default: throw new MatchException(null, null);case 0: return 
/*  65 */           (trialSpawnerData.setDisplayEntity(logic, (World)world, WAITING_FOR_PLAYERS) == null) ? this : WAITING_FOR_PLAYERS;
/*     */       
/*     */       case 1:
/*  68 */         trialSpawnerData.deactivate();
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  73 */         trialSpawnerData.updatePlayers(world, pos, logic);
/*  74 */         return !logic.canActivate(world) ? this : (!trialSpawnerData.hasSpawnData(logic, world.random) ? INACTIVE : (trialSpawnerData.players.isEmpty() ? this : ACTIVE));
/*     */ 
/*     */ 
/*     */       
/*     */       case 2:
/*  79 */         trialSpawnerData.deactivate();
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  84 */         i = trialSpawnerData.getAdditionalPlayers(pos);
/*  85 */         trialSpawnerData.updatePlayers(world, pos, logic);
/*  86 */         if (logic.isOminous()) {
/*  87 */           spawnOminousItemSpawner(world, pos, logic);
/*     */         }
/*     */         
/*  90 */         if (trialSpawnerData.hasSpawnedAllMobs(trialSpawnerConfig, i)) {
/*  91 */           if (trialSpawnerData.areMobsDead()) {
/*  92 */             trialSpawnerData.cooldownEnd = world.getTime() + logic.getCooldownLength();
/*  93 */             trialSpawnerData.totalSpawnedMobs = 0;
/*  94 */             trialSpawnerData.nextMobSpawnsAt = 0L;
/*     */           }
/*     */         
/*  97 */         } else if (trialSpawnerData.canSpawnMore(world, trialSpawnerConfig, i)) {
/*  98 */           logic.trySpawnMob(world, pos).ifPresent(uuid -> {
/*     */                 trialSpawnerData.spawnedMobsAlive.add(uuid);
/*     */                 
/*     */                 trialSpawnerData.totalSpawnedMobs++;
/*     */                 
/*     */                 trialSpawnerData.nextMobSpawnsAt = serverWorld.getTime() + trialSpawnerConfig.ticksBetweenSpawn();
/*     */                 
/*     */                 trialSpawnerConfig.spawnPotentials().getOrEmpty(serverWorld.getRandom()).ifPresent(());
/*     */               });
/*     */         } 
/*     */         
/* 109 */         return !logic.canActivate(world) ? WAITING_FOR_PLAYERS : (!trialSpawnerData.hasSpawnData(logic, world.random) ? INACTIVE : this);
/*     */ 
/*     */ 
/*     */       
/*     */       case 3:
/* 114 */         world.playSound(null, pos, SoundEvents.BLOCK_TRIAL_SPAWNER_OPEN_SHUTTER, SoundCategory.BLOCKS);
/* 115 */         return trialSpawnerData.isCooldownPast(world, 40.0F, logic.getCooldownLength()) ? EJECTING_REWARD : 
/*     */           
/* 117 */           this;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       case 4:
/* 124 */         world.playSound(null, pos, SoundEvents.BLOCK_TRIAL_SPAWNER_CLOSE_SHUTTER, SoundCategory.BLOCKS);
/* 125 */         trialSpawnerData.rewardLootTable = Optional.empty();
/*     */ 
/*     */         
/* 128 */         if (trialSpawnerData.rewardLootTable.isEmpty()) {
/* 129 */           trialSpawnerData.rewardLootTable = trialSpawnerConfig.lootTablesToEject().getOrEmpty(world.getRandom());
/*     */         }
/*     */         
/* 132 */         trialSpawnerData.rewardLootTable.ifPresent(lootTable -> trialSpawnerLogic.ejectLootTable(serverWorld, blockPos, lootTable));
/* 133 */         trialSpawnerData.players.remove(trialSpawnerData.players.iterator().next());
/* 134 */         return !trialSpawnerData.isCooldownAtRepeating(world, BETWEEN_EJECTING_REWARDS_COOLDOWN, logic.getCooldownLength()) ? this : (trialSpawnerData.players.isEmpty() ? COOLDOWN : this);
/*     */       case 5:
/*     */         break; }
/*     */     
/* 138 */     trialSpawnerData.updatePlayers(world, pos, logic);
/*     */     
/* 140 */     trialSpawnerData.totalSpawnedMobs = 0;
/* 141 */     trialSpawnerData.nextMobSpawnsAt = 0L;
/*     */ 
/*     */     
/* 144 */     logic.setNotOminous(world, pos);
/* 145 */     trialSpawnerData.reset();
/* 146 */     return !trialSpawnerData.players.isEmpty() ? ACTIVE : (trialSpawnerData.isCooldownOver(world) ? WAITING_FOR_PLAYERS : 
/*     */       
/* 148 */       this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void spawnOminousItemSpawner(ServerWorld world, BlockPos pos, TrialSpawnerLogic logic) {
/* 155 */     TrialSpawnerData trialSpawnerData = logic.getData();
/* 156 */     TrialSpawnerConfig trialSpawnerConfig = logic.getConfig();
/* 157 */     ItemStack itemStack = trialSpawnerData.getItemsToDropWhenOminous(world, trialSpawnerConfig, pos).getOrEmpty(world.random).orElse(ItemStack.EMPTY);
/* 158 */     if (itemStack.isEmpty())
/* 159 */       return;  if (shouldCooldownEnd(world, trialSpawnerData)) {
/* 160 */       getPosToSpawnItemSpawner(world, pos, logic, trialSpawnerData).ifPresent(pos -> {
/*     */             OminousItemSpawnerEntity ominousItemSpawnerEntity = OminousItemSpawnerEntity.create((World)serverWorld, itemStack);
/*     */             ominousItemSpawnerEntity.refreshPositionAfterTeleport(pos);
/*     */             serverWorld.spawnEntity((Entity)ominousItemSpawnerEntity);
/*     */             float f = (serverWorld.getRandom().nextFloat() - serverWorld.getRandom().nextFloat()) * 0.2F + 1.0F;
/*     */             serverWorld.playSound(null, BlockPos.ofFloored((Position)pos), SoundEvents.BLOCK_TRIAL_SPAWNER_SPAWN_ITEM_BEGIN, SoundCategory.BLOCKS, 1.0F, f);
/*     */             trialSpawnerData.cooldownEnd = serverWorld.getTime() + trialSpawnerLogic.getOminousConfig().getCooldownLength();
/*     */           });
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static Optional<Vec3d> getPosToSpawnItemSpawner(ServerWorld world, BlockPos pos, TrialSpawnerLogic logic, TrialSpawnerData data) {
/* 175 */     Objects.requireNonNull(world);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 183 */     List<PlayerEntity> list = data.players.stream().map(world::getPlayerByUuid).filter(Objects::nonNull).filter(player -> (!player.isCreative() && !player.isSpectator() && player.isAlive() && player.squaredDistanceTo(blockPos.toCenterPos()) <= MathHelper.square(trialSpawnerLogic.getDetectionRadius()))).toList();
/* 184 */     if (list.isEmpty()) {
/* 185 */       return Optional.empty();
/*     */     }
/* 187 */     Entity entity = getRandomEntity(list, data.spawnedMobsAlive, logic, pos, world);
/* 188 */     return (entity == null) ? Optional.empty() : getPosAbove(entity, world);
/*     */   }
/*     */ 
/*     */   
/*     */   private static Optional<Vec3d> getPosAbove(Entity entity, ServerWorld world) {
/* 193 */     Vec3d vec3d = entity.getPos();
/* 194 */     Vec3d vec3d2 = vec3d.offset(Direction.UP, (entity.getHeight() + 2.0F + world.random.nextInt(4)));
/* 195 */     BlockHitResult blockHitResult = world.raycast(new RaycastContext(vec3d, vec3d2, RaycastContext.ShapeType.VISUAL, RaycastContext.FluidHandling.NONE, ShapeContext.absent()));
/*     */ 
/*     */     
/* 198 */     Vec3d vec3d3 = blockHitResult.getBlockPos().toCenterPos().offset(Direction.DOWN, 1.0D);
/* 199 */     BlockPos blockPos = BlockPos.ofFloored((Position)vec3d3);
/* 200 */     return !world.getBlockState(blockPos).getCollisionShape((BlockView)world, blockPos).isEmpty() ? Optional.empty() : Optional.of(vec3d3);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private static Entity getRandomEntity(List<PlayerEntity> players, Set<UUID> entityUuids, TrialSpawnerLogic logic, BlockPos pos, ServerWorld world) {
/* 206 */     Objects.requireNonNull(world);
/*     */     
/* 208 */     Stream<Entity> stream = entityUuids.stream().map(world::getEntity).filter(Objects::nonNull).filter(entity -> (entity.isAlive() && entity.squaredDistanceTo(blockPos.toCenterPos()) <= MathHelper.square(trialSpawnerLogic.getDetectionRadius())));
/* 209 */     List<? extends Entity> list = world.random.nextBoolean() ? stream.toList() : (List)players;
/* 210 */     if (list.isEmpty()) {
/* 211 */       return null;
/*     */     }
/* 213 */     return (list.size() == 1) ? (Entity)list.getFirst() : (Entity)Util.getRandom(list, world.random);
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean shouldCooldownEnd(ServerWorld world, TrialSpawnerData data) {
/* 218 */     return (world.getTime() >= data.cooldownEnd);
/*     */   }
/*     */   
/*     */   public int getLuminance() {
/* 222 */     return this.luminance;
/*     */   }
/*     */   
/*     */   public double getDisplayRotationSpeed() {
/* 226 */     return this.displayRotationSpeed;
/*     */   }
/*     */   
/*     */   public boolean doesDisplayRotate() {
/* 230 */     return (this.displayRotationSpeed >= 0.0D);
/*     */   }
/*     */   
/*     */   public boolean playsSound() {
/* 234 */     return this.playsSound;
/*     */   }
/*     */   
/*     */   public void emitParticles(World world, BlockPos pos, boolean ominous) {
/* 238 */     this.particleEmitter.emit(world, world.getRandom(), pos, ominous);
/*     */   }
/*     */ 
/*     */   
/*     */   public String asString() {
/* 243 */     return this.id;
/*     */   }
/*     */   static {
/*     */     BETWEEN_EJECTING_REWARDS_COOLDOWN = MathHelper.floor(30.0F);
/*     */   }
/*     */   
/*     */   private static class DisplayRotationSpeed {
/*     */     private static final double NONE = -1.0D;
/*     */     private static final double SLOW = 200.0D;
/*     */     private static final double FAST = 1000.0D; }
/*     */   
/*     */   private static class Luminance {
/*     */     private static final int NONE = 0;
/*     */     private static final int LOW = 4;
/*     */     private static final int HIGH = 8; }
/*     */   
/*     */   private static interface ParticleEmitter { public static final ParticleEmitter NONE = (world, random, pos, ominous) -> {
/*     */       
/*     */       };
/*     */     public static final ParticleEmitter WAITING;
/*     */     public static final ParticleEmitter ACTIVE;
/*     */     public static final ParticleEmitter COOLDOWN;
/*     */     
/*     */     static {
/*     */       WAITING = ((world, random, pos, ominous) -> {
/*     */           if (random.nextInt(2) == 0) {
/*     */             Vec3d vec3d = pos.toCenterPos().addRandom(random, 0.9F);
/*     */             emitParticle(ominous ? ParticleTypes.SOUL_FIRE_FLAME : ParticleTypes.SMALL_FLAME, vec3d, world);
/*     */           } 
/*     */         });
/*     */       ACTIVE = ((world, random, pos, ominous) -> {
/*     */           Vec3d vec3d = pos.toCenterPos().addRandom(random, 1.0F);
/*     */           emitParticle(ParticleTypes.SMOKE, vec3d, world);
/*     */           emitParticle(ominous ? ParticleTypes.SOUL_FIRE_FLAME : ParticleTypes.FLAME, vec3d, world);
/*     */         });
/*     */       COOLDOWN = ((world, random, pos, ominous) -> {
/*     */           Vec3d vec3d = pos.toCenterPos().addRandom(random, 0.9F);
/*     */           if (random.nextInt(3) == 0)
/*     */             emitParticle(ParticleTypes.SMOKE, vec3d, world); 
/*     */           if (world.getTime() % 20L == 0L) {
/*     */             Vec3d vec3d2 = pos.toCenterPos().add(0.0D, 0.5D, 0.0D);
/*     */             int i = world.getRandom().nextInt(4) + 20;
/*     */             for (int j = 0; j < i; j++)
/*     */               emitParticle(ParticleTypes.SMOKE, vec3d2, world); 
/*     */           } 
/*     */         });
/*     */     }
/*     */     
/*     */     void emit(World param1World, Random param1Random, BlockPos param1BlockPos, boolean param1Boolean);
/*     */     
/*     */     private static void emitParticle(SimpleParticleType type, Vec3d pos, World world) {
/* 294 */       world.addParticleClient((ParticleEffect)type, pos.getX(), pos.getY(), pos.getZ(), 0.0D, 0.0D, 0.0D);
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\enums\TrialSpawnerState.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
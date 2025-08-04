/*     */ package net.minecraft.block.entity;
/*     */ import com.mojang.datafixers.util.Either;
/*     */ import java.util.Optional;
/*     */ import java.util.UUID;
/*     */ import java.util.function.Consumer;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.CreakingHeartBlock;
/*     */ import net.minecraft.block.MultifaceBlock;
/*     */ import net.minecraft.block.enums.CreakingHeartState;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LargeEntitySpawnHelper;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.mob.CreakingEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
/*     */ import net.minecraft.particle.TrailParticleEffect;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.Uuids;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import org.apache.commons.lang3.mutable.Mutable;
/*     */ import org.apache.commons.lang3.mutable.MutableObject;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class CreakingHeartBlockEntity extends BlockEntity {
/*     */   private static final int field_54776 = 32;
/*     */   public static final int field_54775 = 32;
/*     */   private static final int field_54777 = 34;
/*     */   private static final int field_54778 = 16;
/*     */   private static final int field_54779 = 8;
/*     */   private static final int field_54780 = 5;
/*     */   private static final int field_54781 = 20;
/*     */   private static final int field_55498 = 5;
/*     */   private static final int field_54782 = 100;
/*     */   private static final int field_54783 = 10;
/*     */   private static final int field_54784 = 10;
/*     */   private static final int field_54785 = 50;
/*     */   private static final int field_55085 = 2;
/*     */   private static final int field_55086 = 64;
/*     */   private static final int field_55499 = 30;
/*     */   private static final Optional<CreakingEntity> DEFAULT_CREAKING_PUPPET = Optional.empty();
/*     */   @Nullable
/*     */   private Either<CreakingEntity, UUID> creakingPuppet;
/*     */   private long ticks;
/*     */   private int creakingUpdateTimer;
/*     */   private int trailParticlesSpawnTimer;
/*     */   @Nullable
/*     */   private Vec3d lastCreakingPuppetPos;
/*     */   private int comparatorOutput;
/*     */   
/*     */   public CreakingHeartBlockEntity(BlockPos pos, BlockState state) {
/*  72 */     super(BlockEntityType.CREAKING_HEART, pos, state);
/*     */   }
/*     */   
/*     */   public static void tick(World world, BlockPos pos, BlockState state, CreakingHeartBlockEntity blockEntity) { ServerWorld serverWorld;
/*  76 */     blockEntity.ticks++;
/*  77 */     if (world instanceof ServerWorld) { serverWorld = (ServerWorld)world; } else { return; }
/*  78 */      int i = blockEntity.calcComparatorOutput();
/*  79 */     if (blockEntity.comparatorOutput != i) {
/*  80 */       blockEntity.comparatorOutput = i;
/*  81 */       world.updateComparators(pos, Blocks.CREAKING_HEART);
/*     */     } 
/*     */     
/*  84 */     if (blockEntity.trailParticlesSpawnTimer > 0) {
/*  85 */       if (blockEntity.trailParticlesSpawnTimer > 50) {
/*  86 */         blockEntity.spawnTrailParticles(serverWorld, 1, true);
/*  87 */         blockEntity.spawnTrailParticles(serverWorld, 1, false);
/*     */       } 
/*     */       
/*  90 */       if (blockEntity.trailParticlesSpawnTimer % 10 == 0 && blockEntity.lastCreakingPuppetPos != null) {
/*  91 */         blockEntity.getCreakingPuppet().ifPresent(creaking -> creakingHeartBlockEntity.lastCreakingPuppetPos = creaking.getBoundingBox().getCenter());
/*  92 */         Vec3d vec3d = Vec3d.ofCenter((Vec3i)pos);
/*  93 */         float f = 0.2F + 0.8F * (100 - blockEntity.trailParticlesSpawnTimer) / 100.0F;
/*  94 */         Vec3d vec3d2 = vec3d.subtract(blockEntity.lastCreakingPuppetPos).multiply(f).add(blockEntity.lastCreakingPuppetPos);
/*  95 */         BlockPos blockPos = BlockPos.ofFloored((Position)vec3d2);
/*  96 */         float g = blockEntity.trailParticlesSpawnTimer / 2.0F / 100.0F + 0.5F;
/*  97 */         serverWorld.playSound(null, blockPos, SoundEvents.BLOCK_CREAKING_HEART_HURT, SoundCategory.BLOCKS, g, 1.0F);
/*     */       } 
/*     */       
/* 100 */       blockEntity.trailParticlesSpawnTimer--;
/*     */     } 
/*     */     
/* 103 */     if (blockEntity.creakingUpdateTimer-- >= 0)
/* 104 */       return;  blockEntity.creakingUpdateTimer = (blockEntity.world == null) ? 20 : (blockEntity.world.random.nextInt(5) + 20);
/* 105 */     BlockState blockState = getBlockState(world, state, pos, blockEntity);
/* 106 */     if (blockState != state) {
/* 107 */       world.setBlockState(pos, blockState, 3);
/* 108 */       if (blockState.get((Property)CreakingHeartBlock.ACTIVE) == CreakingHeartState.UPROOTED) {
/*     */         return;
/*     */       }
/*     */     } 
/*     */     
/* 113 */     if (blockEntity.creakingPuppet != null) {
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
/* 130 */       Optional<CreakingEntity> optional = blockEntity.getCreakingPuppet();
/* 131 */       if (optional.isPresent()) {
/* 132 */         CreakingEntity creakingEntity = optional.get();
/* 133 */         if ((!CreakingHeartBlock.isNightAndNatural(world) && !creakingEntity.isPersistent()) || blockEntity.getDistanceToPuppet() > 34.0D || creakingEntity.isStuckWithPlayer())
/*     */         {
/*     */           
/* 136 */           blockEntity.killPuppet((DamageSource)null); } 
/*     */       }  return;
/*     */     }  if (blockState.get((Property)CreakingHeartBlock.ACTIVE) != CreakingHeartState.AWAKE)
/*     */       return;  if (world.getDifficulty() == Difficulty.PEACEFUL)
/*     */       return;  if (!serverWorld.getGameRules().getBoolean(GameRules.DO_MOB_SPAWNING))
/*     */       return;  PlayerEntity playerEntity = world.getClosestPlayer(pos.getX(), pos.getY(), pos.getZ(), 32.0D, false); if (playerEntity != null) {
/*     */       CreakingEntity creakingEntity = spawnCreakingPuppet(serverWorld, blockEntity); if (creakingEntity != null) {
/*     */         blockEntity.setCreakingPuppet(creakingEntity); creakingEntity.playSound(SoundEvents.ENTITY_CREAKING_SPAWN); world.playSound(null, blockEntity.getPos(), SoundEvents.BLOCK_CREAKING_HEART_SPAWN, SoundCategory.BLOCKS, 1.0F, 1.0F);
/*     */       } 
/* 145 */     }  } private static BlockState getBlockState(World world, BlockState state, BlockPos pos, CreakingHeartBlockEntity creakingHeart) { if (!CreakingHeartBlock.shouldBeEnabled(state, (WorldView)world, pos) && creakingHeart.creakingPuppet == null) {
/* 146 */       return (BlockState)state.with((Property)CreakingHeartBlock.ACTIVE, (Comparable)CreakingHeartState.UPROOTED);
/*     */     }
/* 148 */     boolean bl = CreakingHeartBlock.isNightAndNatural(world);
/* 149 */     return (BlockState)state.with((Property)CreakingHeartBlock.ACTIVE, bl ? (Comparable)CreakingHeartState.AWAKE : (Comparable)CreakingHeartState.DORMANT); }
/*     */ 
/*     */ 
/*     */   
/*     */   private double getDistanceToPuppet() {
/* 154 */     return ((Double)getCreakingPuppet().<Double>map(creaking -> Double.valueOf(Math.sqrt(creaking.squaredDistanceTo(Vec3d.ofBottomCenter((Vec3i)getPos()))))).orElse(Double.valueOf(0.0D))).doubleValue();
/*     */   }
/*     */   
/*     */   private void clearCreakingPuppet() {
/* 158 */     this.creakingPuppet = null;
/* 159 */     markDirty();
/*     */   }
/*     */   
/*     */   public void setCreakingPuppet(CreakingEntity creakingPuppet) {
/* 163 */     this.creakingPuppet = Either.left(creakingPuppet);
/* 164 */     markDirty();
/*     */   }
/*     */   
/*     */   public void setCreakingPuppetFromUuid(UUID creakingPuppetUuid) {
/* 168 */     this.creakingPuppet = Either.right(creakingPuppetUuid);
/* 169 */     this.ticks = 0L;
/* 170 */     markDirty();
/*     */   }
/*     */   
/*     */   private Optional<CreakingEntity> getCreakingPuppet() {
/* 174 */     if (this.creakingPuppet == null) {
/* 175 */       return DEFAULT_CREAKING_PUPPET;
/*     */     }
/* 177 */     if (this.creakingPuppet.left().isPresent()) {
/* 178 */       CreakingEntity creakingEntity = this.creakingPuppet.left().get();
/* 179 */       if (!creakingEntity.isRemoved()) {
/* 180 */         return Optional.of(creakingEntity);
/*     */       }
/*     */       
/* 183 */       setCreakingPuppetFromUuid(creakingEntity.getUuid());
/*     */     } 
/*     */     
/* 186 */     World world = this.world; if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; if (this.creakingPuppet.right().isPresent()) {
/* 187 */         UUID uUID = this.creakingPuppet.right().get();
/* 188 */         Entity entity = serverWorld.getEntity(uUID); if (entity instanceof CreakingEntity) { CreakingEntity creakingEntity2 = (CreakingEntity)entity;
/* 189 */           setCreakingPuppet(creakingEntity2);
/* 190 */           return Optional.of(creakingEntity2); }
/*     */         
/* 192 */         if (this.ticks >= 30L) {
/* 193 */           clearCreakingPuppet();
/*     */         }
/*     */         
/* 196 */         return DEFAULT_CREAKING_PUPPET;
/*     */       }  }
/*     */     
/* 199 */     return DEFAULT_CREAKING_PUPPET;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private static CreakingEntity spawnCreakingPuppet(ServerWorld world, CreakingHeartBlockEntity blockEntity) {
/* 206 */     BlockPos blockPos = blockEntity.getPos();
/*     */     
/* 208 */     Optional<CreakingEntity> optional = LargeEntitySpawnHelper.trySpawnAt(EntityType.CREAKING, SpawnReason.SPAWNER, world, blockPos, 5, 16, 8, LargeEntitySpawnHelper.Requirements.CREAKING, true);
/*     */     
/* 210 */     if (optional.isEmpty()) {
/* 211 */       return null;
/*     */     }
/* 213 */     CreakingEntity creakingEntity = optional.get();
/* 214 */     world.emitGameEvent((Entity)creakingEntity, (RegistryEntry)GameEvent.ENTITY_PLACE, creakingEntity.getPos());
/* 215 */     world.sendEntityStatus((Entity)creakingEntity, (byte)60);
/* 216 */     creakingEntity.initHomePos(blockPos);
/* 217 */     return creakingEntity;
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockEntityUpdateS2CPacket toUpdatePacket() {
/* 222 */     return BlockEntityUpdateS2CPacket.create(this);
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtCompound toInitialChunkDataNbt(RegistryWrapper.WrapperLookup registries) {
/* 227 */     return createComponentlessNbt(registries);
/*     */   } public void onPuppetDamage() {
/*     */     CreakingEntity creakingEntity;
/*     */     ServerWorld serverWorld;
/* 231 */     CreakingEntity creakingEntity1 = (CreakingEntity)getCreakingPuppet().orElse(null); if (creakingEntity1 instanceof CreakingEntity) { creakingEntity = creakingEntity1; } else { return; }
/* 232 */      World world = this.world; if (world instanceof ServerWorld) { serverWorld = (ServerWorld)world; } else { return; }
/* 233 */      if (this.trailParticlesSpawnTimer > 0)
/* 234 */       return;  spawnTrailParticles(serverWorld, 20, false);
/* 235 */     if (getCachedState().get((Property)CreakingHeartBlock.ACTIVE) == CreakingHeartState.AWAKE) {
/* 236 */       int i = this.world.getRandom().nextBetween(2, 3);
/*     */       
/* 238 */       for (int j = 0; j < i; j++) {
/* 239 */         findResinGenerationPos().ifPresent(pos -> {
/*     */               this.world.playSound(null, pos, SoundEvents.BLOCK_RESIN_PLACE, SoundCategory.BLOCKS, 1.0F, 1.0F);
/*     */               
/*     */               this.world.emitGameEvent((RegistryEntry)GameEvent.BLOCK_PLACE, pos, GameEvent.Emitter.of(getCachedState()));
/*     */             });
/*     */       } 
/*     */     } 
/* 246 */     this.trailParticlesSpawnTimer = 100;
/* 247 */     this.lastCreakingPuppetPos = creakingEntity.getBoundingBox().getCenter();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private Optional<BlockPos> findResinGenerationPos() {
/* 254 */     MutableObject mutableObject = new MutableObject(null);
/* 255 */     BlockPos.iterateRecursively(this.pos, 2, 64, (pos, consumer) -> {
/*     */           for (Direction direction : Util.copyShuffled((Object[])Direction.values(), this.world.random)) {
/*     */             BlockPos blockPos = pos.offset(direction);
/*     */             
/*     */             if (this.world.getBlockState(blockPos).isIn(BlockTags.PALE_OAK_LOGS)) {
/*     */               consumer.accept(blockPos);
/*     */             }
/*     */           } 
/*     */         }pos -> {
/*     */           if (!this.world.getBlockState(pos).isIn(BlockTags.PALE_OAK_LOGS)) {
/*     */             return BlockPos.IterationState.ACCEPT;
/*     */           }
/*     */           
/*     */           for (Direction direction : Util.copyShuffled((Object[])Direction.values(), this.world.random)) {
/*     */             BlockPos blockPos = pos.offset(direction);
/*     */             
/*     */             BlockState blockState = this.world.getBlockState(blockPos);
/*     */             Direction direction2 = direction.getOpposite();
/*     */             if (blockState.isAir()) {
/*     */               blockState = Blocks.RESIN_CLUMP.getDefaultState();
/*     */             } else if (blockState.isOf(Blocks.WATER) && blockState.getFluidState().isStill()) {
/*     */               blockState = (BlockState)Blocks.RESIN_CLUMP.getDefaultState().with((Property)MultifaceBlock.WATERLOGGED, Boolean.valueOf(true));
/*     */             } 
/*     */             if (blockState.isOf(Blocks.RESIN_CLUMP) && !MultifaceBlock.hasDirection(blockState, direction2)) {
/*     */               this.world.setBlockState(blockPos, (BlockState)blockState.with((Property)MultifaceBlock.getProperty(direction2), Boolean.valueOf(true)), 3);
/*     */               mutable.setValue(blockPos);
/*     */               return BlockPos.IterationState.STOP;
/*     */             } 
/*     */           } 
/*     */           return BlockPos.IterationState.ACCEPT;
/*     */         });
/* 286 */     return Optional.ofNullable((BlockPos)mutableObject.getValue());
/*     */   }
/*     */   
/*     */   private void spawnTrailParticles(ServerWorld world, int count, boolean towardsPuppet) {
/* 290 */     CreakingEntity creakingEntity, creakingEntity1 = (CreakingEntity)getCreakingPuppet().orElse(null); if (creakingEntity1 instanceof CreakingEntity) { creakingEntity = creakingEntity1; } else { return; }
/* 291 */      int i = towardsPuppet ? 16545810 : 6250335;
/* 292 */     Random random = world.random;
/*     */     double d;
/* 294 */     for (d = 0.0D; d < count; d++) {
/* 295 */       Box box = creakingEntity.getBoundingBox();
/* 296 */       Vec3d vec3d = box.getMinPos().add(random.nextDouble() * box.getLengthX(), random.nextDouble() * box.getLengthY(), random.nextDouble() * box.getLengthZ());
/* 297 */       Vec3d vec3d2 = Vec3d.of((Vec3i)getPos()).add(random.nextDouble(), random.nextDouble(), random.nextDouble());
/* 298 */       if (towardsPuppet) {
/* 299 */         Vec3d vec3d3 = vec3d;
/* 300 */         vec3d = vec3d2;
/* 301 */         vec3d2 = vec3d3;
/*     */       } 
/*     */       
/* 304 */       TrailParticleEffect trailParticleEffect = new TrailParticleEffect(vec3d2, i, random.nextInt(40) + 10);
/* 305 */       world.spawnParticles((ParticleEffect)trailParticleEffect, true, true, vec3d.x, vec3d.y, vec3d.z, 1, 0.0D, 0.0D, 0.0D, 0.0D);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void onBlockReplaced(BlockPos pos, BlockState oldState) {
/* 312 */     killPuppet((DamageSource)null);
/*     */   }
/*     */   
/*     */   public void killPuppet(@Nullable DamageSource damageSource) {
/* 316 */     CreakingEntity creakingEntity = (CreakingEntity)getCreakingPuppet().orElse(null); if (creakingEntity instanceof CreakingEntity) { CreakingEntity creakingEntity1 = creakingEntity;
/* 317 */       if (damageSource == null) {
/* 318 */         creakingEntity1.finishCrumbling();
/*     */       } else {
/* 320 */         creakingEntity1.killFromHeart(damageSource);
/* 321 */         creakingEntity1.setCrumbling();
/* 322 */         creakingEntity1.setHealth(0.0F);
/*     */       } 
/*     */       
/* 325 */       clearCreakingPuppet(); }
/*     */   
/*     */   }
/*     */   
/*     */   public boolean isPuppet(CreakingEntity creaking) {
/* 330 */     return ((Boolean)getCreakingPuppet().<Boolean>map(puppet -> Boolean.valueOf((puppet == creakingEntity))).orElse(Boolean.valueOf(false))).booleanValue();
/*     */   }
/*     */   
/*     */   public int getComparatorOutput() {
/* 334 */     return this.comparatorOutput;
/*     */   }
/*     */   
/*     */   public int calcComparatorOutput() {
/* 338 */     if (this.creakingPuppet == null || getCreakingPuppet().isEmpty())
/*     */     {
/*     */ 
/*     */ 
/*     */       
/* 343 */       return 0; } 
/*     */     double d = getDistanceToPuppet();
/*     */     double e = Math.clamp(d, 0.0D, 32.0D) / 32.0D;
/*     */     return 15 - (int)Math.floor(e * 15.0D);
/*     */   }
/*     */   protected void readData(ReadView view) {
/* 349 */     super.readData(view);
/* 350 */     view.read("creaking", Uuids.INT_STREAM_CODEC).ifPresentOrElse(this::setCreakingPuppetFromUuid, this::clearCreakingPuppet);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeData(WriteView view) {
/* 355 */     super.writeData(view);
/* 356 */     if (this.creakingPuppet != null)
/* 357 */       view.put("creaking", Uuids.INT_STREAM_CODEC, this.creakingPuppet.map(Entity::getUuid, uuid -> uuid)); 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\CreakingHeartBlockEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
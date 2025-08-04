/*     */ package net.minecraft.entity.mob;
/*     */ import java.util.Objects;
/*     */ import java.util.UUID;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.Uuids;
/*     */ import net.minecraft.world.GameRules;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public interface Angerable {
/*     */   public static final String ANGER_TIME_KEY = "AngerTime";
/*     */   public static final String ANGRY_AT_KEY = "AngryAt";
/*     */   
/*     */   int getAngerTime();
/*     */   
/*     */   void setAngerTime(int paramInt);
/*     */   
/*     */   @Nullable
/*     */   UUID getAngryAt();
/*     */   
/*     */   void setAngryAt(@Nullable UUID paramUUID);
/*     */   
/*     */   void chooseRandomAngerTime();
/*     */   
/*     */   default void writeAngerToData(WriteView view) {
/*  32 */     view.putInt("AngerTime", getAngerTime());
/*  33 */     view.putNullable("AngryAt", Uuids.INT_STREAM_CODEC, getAngryAt());
/*     */   }
/*     */   default void readAngerFromData(World world, ReadView view) {
/*     */     ServerWorld serverWorld;
/*  37 */     setAngerTime(view.getInt("AngerTime", 0));
/*  38 */     if (world instanceof ServerWorld) { serverWorld = (ServerWorld)world; } else { return; }
/*  39 */      UUID uUID = view.read("AngryAt", Uuids.INT_STREAM_CODEC).orElse(null);
/*  40 */     setAngryAt(uUID);
/*  41 */     Entity entity = (uUID != null) ? serverWorld.getEntity(uUID) : null; if (entity instanceof LivingEntity) { LivingEntity livingEntity = (LivingEntity)entity;
/*  42 */       setTarget(livingEntity); }
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default void tickAngerLogic(ServerWorld world, boolean angerPersistent) {
/*  51 */     LivingEntity livingEntity = getTarget();
/*  52 */     UUID uUID = getAngryAt();
/*  53 */     if ((livingEntity == null || livingEntity.isDead()) && uUID != null && world.getEntity(uUID) instanceof MobEntity) {
/*  54 */       stopAnger(); return;
/*     */     } 
/*  56 */     if (livingEntity != null && !Objects.equals(uUID, livingEntity.getUuid())) {
/*  57 */       setAngryAt(livingEntity.getUuid());
/*  58 */       chooseRandomAngerTime();
/*     */     } 
/*     */     
/*  61 */     if (getAngerTime() > 0 && (livingEntity == null || livingEntity.getType() != EntityType.PLAYER || !angerPersistent)) {
/*  62 */       setAngerTime(getAngerTime() - 1);
/*  63 */       if (getAngerTime() == 0) {
/*  64 */         stopAnger();
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   default boolean shouldAngerAt(LivingEntity entity, ServerWorld world) {
/*  71 */     if (!canTarget(entity)) {
/*  72 */       return false;
/*     */     }
/*  74 */     return (entity.getType() == EntityType.PLAYER && isUniversallyAngry(world)) ? true : entity.getUuid().equals(getAngryAt());
/*     */   }
/*     */ 
/*     */   
/*     */   default boolean isUniversallyAngry(ServerWorld world) {
/*  79 */     return (world.getGameRules().getBoolean(GameRules.UNIVERSAL_ANGER) && hasAngerTime() && getAngryAt() == null);
/*     */   }
/*     */   
/*     */   default boolean hasAngerTime() {
/*  83 */     return (getAngerTime() > 0);
/*     */   }
/*     */   
/*     */   default void forgive(ServerWorld world, PlayerEntity player) {
/*  87 */     if (!world.getGameRules().getBoolean(GameRules.FORGIVE_DEAD_PLAYERS))
/*  88 */       return;  if (!player.getUuid().equals(getAngryAt()))
/*  89 */       return;  stopAnger();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   default void universallyAnger() {
/*  95 */     stopAnger();
/*  96 */     chooseRandomAngerTime();
/*     */   }
/*     */   
/*     */   default void stopAnger() {
/* 100 */     setAttacker(null);
/* 101 */     setAngryAt(null);
/* 102 */     setTarget(null);
/* 103 */     setAngerTime(0);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   LivingEntity getAttacker();
/*     */   
/*     */   void setAttacker(@Nullable LivingEntity paramLivingEntity);
/*     */   
/*     */   void setTarget(@Nullable LivingEntity paramLivingEntity);
/*     */   
/*     */   boolean canTarget(LivingEntity paramLivingEntity);
/*     */   
/*     */   @Nullable
/*     */   LivingEntity getTarget();
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\Angerable.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
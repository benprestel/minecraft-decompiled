/*     */ package net.minecraft.entity.passive;
/*     */ import java.util.List;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityData;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.ai.goal.FollowGroupLeaderGoal;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.world.LocalDifficulty;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public abstract class SchoolingFishEntity extends FishEntity {
/*     */   @Nullable
/*     */   private SchoolingFishEntity leader;
/*     */   
/*     */   public SchoolingFishEntity(EntityType<? extends SchoolingFishEntity> entityType, World world) {
/*  20 */     super((EntityType)entityType, world); this.groupSize = 1;
/*     */   }
/*     */   private int groupSize;
/*     */   
/*     */   protected void initGoals() {
/*  25 */     super.initGoals();
/*  26 */     this.goalSelector.add(5, (Goal)new FollowGroupLeaderGoal(this));
/*     */   }
/*     */ 
/*     */   
/*     */   public int getLimitPerChunk() {
/*  31 */     return getMaxGroupSize();
/*     */   }
/*     */   
/*     */   public int getMaxGroupSize() {
/*  35 */     return super.getLimitPerChunk();
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean hasSelfControl() {
/*  40 */     return !hasLeader();
/*     */   }
/*     */   
/*     */   public boolean hasLeader() {
/*  44 */     return (this.leader != null && this.leader.isAlive());
/*     */   }
/*     */   
/*     */   public SchoolingFishEntity joinGroupOf(SchoolingFishEntity groupLeader) {
/*  48 */     this.leader = groupLeader;
/*  49 */     groupLeader.increaseGroupSize();
/*  50 */     return groupLeader;
/*     */   }
/*     */   
/*     */   public void leaveGroup() {
/*  54 */     this.leader.decreaseGroupSize();
/*  55 */     this.leader = null;
/*     */   }
/*     */   
/*     */   private void increaseGroupSize() {
/*  59 */     this.groupSize++;
/*     */   }
/*     */   
/*     */   private void decreaseGroupSize() {
/*  63 */     this.groupSize--;
/*     */   }
/*     */   
/*     */   public boolean canHaveMoreFishInGroup() {
/*  67 */     return (hasOtherFishInGroup() && this.groupSize < getMaxGroupSize());
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/*  72 */     super.tick();
/*  73 */     if (hasOtherFishInGroup() && (getWorld()).random.nextInt(200) == 1) {
/*  74 */       List<? extends FishEntity> list = getWorld().getNonSpectatingEntities(getClass(), getBoundingBox().expand(8.0D, 8.0D, 8.0D));
/*  75 */       if (list.size() <= 1) {
/*  76 */         this.groupSize = 1;
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public boolean hasOtherFishInGroup() {
/*  82 */     return (this.groupSize > 1);
/*     */   }
/*     */   
/*     */   public boolean isCloseEnoughToLeader() {
/*  86 */     return (squaredDistanceTo((Entity)this.leader) <= 121.0D);
/*     */   }
/*     */   
/*     */   public void moveTowardLeader() {
/*  90 */     if (hasLeader()) {
/*  91 */       getNavigation().startMovingTo((Entity)this.leader, 1.0D);
/*     */     }
/*     */   }
/*     */   
/*     */   public void pullInOtherFish(Stream<? extends SchoolingFishEntity> fish) {
/*  96 */     fish.limit((getMaxGroupSize() - this.groupSize)).filter(fishx -> (fishx != this)).forEach(fishx -> fishx.joinGroupOf(this));
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
/* 102 */     super.initialize(world, difficulty, spawnReason, entityData);
/* 103 */     if (entityData == null) {
/* 104 */       entityData = new FishData(this);
/*     */     } else {
/* 106 */       joinGroupOf(((FishData)entityData).leader);
/*     */     } 
/*     */     
/* 109 */     return entityData;
/*     */   }
/*     */   
/*     */   public static class FishData implements EntityData {
/*     */     public final SchoolingFishEntity leader;
/*     */     
/*     */     public FishData(SchoolingFishEntity leader) {
/* 116 */       this.leader = leader;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\SchoolingFishEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
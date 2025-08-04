/*     */ package net.minecraft.entity.mob;
/*     */ 
/*     */ import java.util.EnumSet;
/*     */ import java.util.List;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.ai.pathing.EntityNavigation;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.Heightmap;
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
/*     */ public class PatrolGoal<T extends PatrolEntity>
/*     */   extends Goal
/*     */ {
/*     */   private static final int field_30474 = 200;
/*     */   private final T entity;
/*     */   private final double leaderSpeed;
/*     */   private final double followSpeed;
/*     */   private long nextPatrolSearchTime;
/*     */   
/*     */   public PatrolGoal(T entity, double leaderSpeed, double followSpeed) {
/* 146 */     this.entity = entity;
/* 147 */     this.leaderSpeed = leaderSpeed;
/* 148 */     this.followSpeed = followSpeed;
/* 149 */     this.nextPatrolSearchTime = -1L;
/* 150 */     setControls(EnumSet.of(Goal.Control.MOVE));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canStart() {
/* 155 */     boolean bl = (this.entity.getWorld().getTime() < this.nextPatrolSearchTime);
/* 156 */     return (this.entity.isRaidCenterSet() && this.entity.getTarget() == null && !this.entity.hasControllingPassenger() && this.entity.hasPatrolTarget() && !bl);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void start() {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void stop() {}
/*     */ 
/*     */   
/*     */   public void tick() {
/* 169 */     boolean bl = this.entity.isPatrolLeader();
/* 170 */     EntityNavigation entityNavigation = this.entity.getNavigation();
/* 171 */     if (entityNavigation.isIdle()) {
/* 172 */       List<PatrolEntity> list = findPatrolTargets();
/* 173 */       if (this.entity.isRaidCenterSet() && list.isEmpty()) {
/* 174 */         this.entity.setPatrolling(false);
/* 175 */       } else if (!bl || !this.entity.getPatrolTarget().isWithinDistance((Position)this.entity.getPos(), 10.0D)) {
/*     */ 
/*     */         
/* 178 */         Vec3d vec3d = Vec3d.ofBottomCenter((Vec3i)this.entity.getPatrolTarget());
/* 179 */         Vec3d vec3d2 = this.entity.getPos();
/* 180 */         Vec3d vec3d3 = vec3d2.subtract(vec3d);
/* 181 */         vec3d = vec3d3.rotateY(90.0F).multiply(0.4D).add(vec3d);
/* 182 */         Vec3d vec3d4 = vec3d.subtract(vec3d2).normalize().multiply(10.0D).add(vec3d2);
/* 183 */         BlockPos blockPos = BlockPos.ofFloored((Position)vec3d4);
/* 184 */         blockPos = this.entity.getWorld().getTopPosition(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, blockPos);
/* 185 */         if (!entityNavigation.startMovingTo(blockPos.getX(), blockPos.getY(), blockPos.getZ(), bl ? this.followSpeed : this.leaderSpeed)) {
/* 186 */           wander();
/* 187 */           this.nextPatrolSearchTime = this.entity.getWorld().getTime() + 200L;
/* 188 */         } else if (bl) {
/* 189 */           for (PatrolEntity patrolEntity : list) {
/* 190 */             patrolEntity.setPatrolTarget(blockPos);
/*     */           }
/*     */         } 
/*     */       } else {
/*     */         this.entity.setRandomPatrolTarget();
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private List<PatrolEntity> findPatrolTargets() {
/* 201 */     return this.entity.getWorld().getEntitiesByClass(PatrolEntity.class, this.entity.getBoundingBox().expand(16.0D), patrolEntity -> (patrolEntity.hasNoRaid() && !patrolEntity.isPartOf((Entity)this.entity)));
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean wander() {
/* 206 */     Random random = this.entity.getRandom();
/* 207 */     BlockPos blockPos = this.entity.getWorld().getTopPosition(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, this.entity.getBlockPos().add(-8 + random.nextInt(16), 0, -8 + random.nextInt(16)));
/*     */ 
/*     */     
/* 210 */     return this.entity.getNavigation().startMovingTo(blockPos.getX(), blockPos.getY(), blockPos.getZ(), this.leaderSpeed);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\PatrolEntity$PatrolGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
/*     */ package net.minecraft.entity.ai.goal;
/*     */ 
/*     */ import java.util.EnumSet;
/*     */ import java.util.List;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.passive.LlamaEntity;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ 
/*     */ public class FormCaravanGoal
/*     */   extends Goal {
/*     */   public final LlamaEntity llama;
/*     */   private double speed;
/*     */   private static final int MAX_CARAVAN_LENGTH = 8;
/*     */   private int counter;
/*     */   
/*     */   public FormCaravanGoal(LlamaEntity llama, double speed) {
/*  18 */     this.llama = llama;
/*  19 */     this.speed = speed;
/*  20 */     setControls(EnumSet.of(Goal.Control.MOVE));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canStart() {
/*  25 */     if (this.llama.isLeashed() || this.llama.isFollowing())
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
/*  68 */       return false; }  List<Entity> list = this.llama.getWorld().getOtherEntities((Entity)this.llama, this.llama.getBoundingBox().expand(9.0D, 4.0D, 9.0D), entity -> { EntityType<?> entityType = entity.getType(); return (entityType == EntityType.LLAMA || entityType == EntityType.TRADER_LLAMA); }); LlamaEntity llamaEntity = null; double d = Double.MAX_VALUE; for (Entity entity : list) { LlamaEntity llamaEntity2 = (LlamaEntity)entity; if (!llamaEntity2.isFollowing() || llamaEntity2.hasFollower()) continue;  double e = this.llama.squaredDistanceTo((Entity)llamaEntity2); if (e > d) continue;  d = e; llamaEntity = llamaEntity2; }  if (llamaEntity == null)
/*     */       for (Entity entity : list) { LlamaEntity llamaEntity2 = (LlamaEntity)entity; if (!llamaEntity2.isLeashed() || llamaEntity2.hasFollower())
/*     */           continue;  double e = this.llama.squaredDistanceTo((Entity)llamaEntity2); if (e > d)
/*     */           continue;  d = e; llamaEntity = llamaEntity2; }   if (llamaEntity == null)
/*     */       return false;  if (d < 4.0D)
/*     */       return false;  if (!llamaEntity.isLeashed() && !canFollow(llamaEntity, 1))
/*  74 */       return false;  this.llama.follow(llamaEntity); return true; } public boolean shouldContinue() { if (!this.llama.isFollowing() || !this.llama.getFollowing().isAlive() || !canFollow(this.llama, 0))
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
/*  94 */       return false; }  double d = this.llama.squaredDistanceTo((Entity)this.llama.getFollowing()); if (d > 676.0D) {
/*     */       if (this.speed <= 3.0D) {
/*     */         this.speed *= 1.2D; this.counter = toGoalTicks(40); return true;
/*     */       }  if (this.counter == 0)
/*     */         return false; 
/*     */     }  if (this.counter > 0)
/* 100 */       this.counter--;  return true; } public void stop() { this.llama.stopFollowing();
/* 101 */     this.speed = 2.1D; }
/*     */ 
/*     */ 
/*     */   
/*     */   public void tick() {
/* 106 */     if (!this.llama.isFollowing())
/* 107 */       return;  if (this.llama.getLeashHolder() instanceof net.minecraft.entity.decoration.LeashKnotEntity)
/* 108 */       return;  LlamaEntity llamaEntity = this.llama.getFollowing();
/* 109 */     double d = this.llama.distanceTo((Entity)llamaEntity);
/* 110 */     float f = 2.0F;
/* 111 */     Vec3d vec3d = (new Vec3d(llamaEntity.getX() - this.llama.getX(), llamaEntity.getY() - this.llama.getY(), llamaEntity.getZ() - this.llama.getZ())).normalize().multiply(Math.max(d - 2.0D, 0.0D));
/*     */ 
/*     */     
/* 114 */     this.llama.getNavigation().startMovingTo(this.llama.getX() + vec3d.x, this.llama.getY() + vec3d.y, this.llama.getZ() + vec3d.z, this.speed);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean canFollow(LlamaEntity llama, int length) {
/* 120 */     if (length > 8)
/* 121 */       return false; 
/* 122 */     if (llama.isFollowing()) {
/* 123 */       return llama.getFollowing().isLeashed() ? true : canFollow(llama.getFollowing(), ++length);
/*     */     }
/* 125 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\FormCaravanGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
/*     */ package net.minecraft.entity.mob;
/*     */ 
/*     */ import java.util.EnumSet;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.projectile.SmallFireballEntity;
/*     */ import net.minecraft.util.math.Vec3d;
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
/*     */ class ShootFireballGoal
/*     */   extends Goal
/*     */ {
/*     */   private final BlazeEntity blaze;
/*     */   private int fireballsFired;
/*     */   private int fireballCooldown;
/*     */   private int targetNotVisibleTicks;
/*     */   
/*     */   public ShootFireballGoal(BlazeEntity blaze) {
/* 171 */     this.blaze = blaze;
/* 172 */     setControls(EnumSet.of(Goal.Control.MOVE, Goal.Control.LOOK));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canStart() {
/* 177 */     LivingEntity livingEntity = this.blaze.getTarget();
/* 178 */     return (livingEntity != null && livingEntity.isAlive() && this.blaze.canTarget(livingEntity));
/*     */   }
/*     */ 
/*     */   
/*     */   public void start() {
/* 183 */     this.fireballsFired = 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public void stop() {
/* 188 */     this.blaze.setFireActive(false);
/* 189 */     this.targetNotVisibleTicks = 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldRunEveryTick() {
/* 194 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 199 */     this.fireballCooldown--;
/* 200 */     LivingEntity livingEntity = this.blaze.getTarget();
/* 201 */     if (livingEntity == null)
/* 202 */       return;  boolean bl = this.blaze.getVisibilityCache().canSee((Entity)livingEntity);
/* 203 */     if (bl) {
/* 204 */       this.targetNotVisibleTicks = 0;
/*     */     } else {
/* 206 */       this.targetNotVisibleTicks++;
/*     */     } 
/*     */     
/* 209 */     double d = this.blaze.squaredDistanceTo((Entity)livingEntity);
/* 210 */     if (d < 4.0D) {
/* 211 */       if (!bl) {
/*     */         return;
/*     */       }
/*     */       
/* 215 */       if (this.fireballCooldown <= 0) {
/* 216 */         this.fireballCooldown = 20;
/* 217 */         this.blaze.tryAttack(getServerWorld((Entity)this.blaze), (Entity)livingEntity);
/*     */       } 
/*     */       
/* 220 */       this.blaze.getMoveControl().moveTo(livingEntity.getX(), livingEntity.getY(), livingEntity.getZ(), 1.0D);
/* 221 */     } else if (d < getFollowRange() * getFollowRange() && bl) {
/* 222 */       double e = livingEntity.getX() - this.blaze.getX();
/* 223 */       double f = livingEntity.getBodyY(0.5D) - this.blaze.getBodyY(0.5D);
/* 224 */       double g = livingEntity.getZ() - this.blaze.getZ();
/* 225 */       if (this.fireballCooldown <= 0) {
/* 226 */         this.fireballsFired++;
/* 227 */         if (this.fireballsFired == 1) {
/* 228 */           this.fireballCooldown = 60;
/* 229 */           this.blaze.setFireActive(true);
/* 230 */         } else if (this.fireballsFired <= 4) {
/* 231 */           this.fireballCooldown = 6;
/*     */         } else {
/* 233 */           this.fireballCooldown = 100;
/* 234 */           this.fireballsFired = 0;
/* 235 */           this.blaze.setFireActive(false);
/*     */         } 
/*     */         
/* 238 */         if (this.fireballsFired > 1) {
/* 239 */           double h = Math.sqrt(Math.sqrt(d)) * 0.5D;
/* 240 */           if (!this.blaze.isSilent()) {
/* 241 */             this.blaze.getWorld().syncWorldEvent(null, 1018, this.blaze.getBlockPos(), 0);
/*     */           }
/*     */           
/* 244 */           for (int i = 0; i < 1; i++) {
/* 245 */             Vec3d vec3d = new Vec3d(this.blaze.getRandom().nextTriangular(e, 2.297D * h), f, this.blaze.getRandom().nextTriangular(g, 2.297D * h));
/* 246 */             SmallFireballEntity smallFireballEntity = new SmallFireballEntity(this.blaze.getWorld(), this.blaze, vec3d.normalize());
/* 247 */             smallFireballEntity.setPosition(smallFireballEntity.getX(), this.blaze.getBodyY(0.5D) + 0.5D, smallFireballEntity.getZ());
/* 248 */             this.blaze.getWorld().spawnEntity((Entity)smallFireballEntity);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 253 */       this.blaze.getLookControl().lookAt((Entity)livingEntity, 10.0F, 10.0F);
/* 254 */     } else if (this.targetNotVisibleTicks < 5) {
/* 255 */       this.blaze.getMoveControl().moveTo(livingEntity.getX(), livingEntity.getY(), livingEntity.getZ(), 1.0D);
/*     */     } 
/*     */     
/* 258 */     super.tick();
/*     */   }
/*     */ 
/*     */   
/*     */   private double getFollowRange() {
/* 263 */     return this.blaze.getAttributeValue(EntityAttributes.FOLLOW_RANGE);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\BlazeEntity$ShootFireballGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
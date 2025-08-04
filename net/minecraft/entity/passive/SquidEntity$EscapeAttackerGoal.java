/*     */ package net.minecraft.entity.passive;
/*     */ 
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.registry.tag.FluidTags;
/*     */ import net.minecraft.util.math.BlockPos;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class EscapeAttackerGoal
/*     */   extends Goal
/*     */ {
/*     */   private static final float field_30375 = 3.0F;
/*     */   private static final float field_30376 = 5.0F;
/*     */   private static final float field_30377 = 10.0F;
/*     */   private int timer;
/*     */   
/*     */   EscapeAttackerGoal(SquidEntity squidEntity) {}
/*     */   
/*     */   public boolean canStart() {
/* 249 */     LivingEntity livingEntity = this.field_6914.getAttacker();
/* 250 */     return (this.field_6914.isTouchingWater() && livingEntity != null) ? ((this.field_6914.squaredDistanceTo((Entity)livingEntity) < 100.0D)) : false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void start() {
/* 255 */     this.timer = 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldRunEveryTick() {
/* 260 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 265 */     this.timer++;
/* 266 */     LivingEntity livingEntity = this.field_6914.getAttacker();
/* 267 */     if (livingEntity == null)
/*     */       return; 
/* 269 */     Vec3d vec3d = new Vec3d(this.field_6914.getX() - livingEntity.getX(), this.field_6914.getY() - livingEntity.getY(), this.field_6914.getZ() - livingEntity.getZ());
/*     */     
/* 271 */     BlockState blockState = this.field_6914.getWorld().getBlockState(BlockPos.ofFloored(this.field_6914.getX() + vec3d.x, this.field_6914.getY() + vec3d.y, this.field_6914.getZ() + vec3d.z));
/*     */     
/* 273 */     FluidState fluidState = this.field_6914.getWorld().getFluidState(BlockPos.ofFloored(this.field_6914.getX() + vec3d.x, this.field_6914.getY() + vec3d.y, this.field_6914.getZ() + vec3d.z));
/*     */     
/* 275 */     if (fluidState.isIn(FluidTags.WATER) || blockState.isAir()) {
/* 276 */       double d = vec3d.length();
/* 277 */       if (d > 0.0D) {
/* 278 */         vec3d.normalize();
/* 279 */         double e = 3.0D;
/* 280 */         if (d > 5.0D) {
/* 281 */           e -= (d - 5.0D) / 5.0D;
/*     */         }
/*     */         
/* 284 */         if (e > 0.0D) {
/* 285 */           vec3d = vec3d.multiply(e);
/*     */         }
/*     */       } 
/*     */       
/* 289 */       if (blockState.isAir()) {
/* 290 */         vec3d = vec3d.subtract(0.0D, vec3d.y, 0.0D);
/*     */       }
/*     */       
/* 293 */       this.field_6914.swimVec = new Vec3d(vec3d.x / 20.0D, vec3d.y / 20.0D, vec3d.z / 20.0D);
/*     */     } 
/*     */     
/* 296 */     if (this.timer % 10 == 5)
/* 297 */       this.field_6914.getWorld().addParticleClient((ParticleEffect)ParticleTypes.BUBBLE, this.field_6914.getX(), this.field_6914.getY(), this.field_6914.getZ(), 0.0D, 0.0D, 0.0D); 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\SquidEntity$EscapeAttackerGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
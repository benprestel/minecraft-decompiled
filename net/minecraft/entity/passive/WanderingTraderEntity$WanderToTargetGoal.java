/*     */ package net.minecraft.entity.passive;
/*     */ 
/*     */ import java.util.EnumSet;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Position;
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
/*     */ class WanderToTargetGoal
/*     */   extends Goal
/*     */ {
/*     */   final WanderingTraderEntity trader;
/*     */   final double proximityDistance;
/*     */   final double speed;
/*     */   
/*     */   WanderToTargetGoal(WanderingTraderEntity wanderingTraderEntity, WanderingTraderEntity trader, double proximityDistance, double speed) {
/* 238 */     this.trader = trader;
/* 239 */     this.proximityDistance = proximityDistance;
/* 240 */     this.speed = speed;
/* 241 */     setControls(EnumSet.of(Goal.Control.MOVE));
/*     */   }
/*     */ 
/*     */   
/*     */   public void stop() {
/* 246 */     this.trader.setWanderTarget((BlockPos)null);
/* 247 */     WanderingTraderEntity.method_18061(this.field_17762).stop();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canStart() {
/* 252 */     BlockPos blockPos = this.trader.getWanderTarget();
/* 253 */     return (blockPos != null && isTooFarFrom(blockPos, this.proximityDistance));
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 258 */     BlockPos blockPos = this.trader.getWanderTarget();
/* 259 */     if (blockPos != null && WanderingTraderEntity.method_18066(this.field_17762).isIdle()) {
/* 260 */       if (isTooFarFrom(blockPos, 10.0D)) {
/* 261 */         Vec3d vec3d = (new Vec3d(blockPos.getX() - this.trader.getX(), blockPos.getY() - this.trader.getY(), blockPos.getZ() - this.trader.getZ())).normalize();
/* 262 */         Vec3d vec3d2 = vec3d.multiply(10.0D).add(this.trader.getX(), this.trader.getY(), this.trader.getZ());
/* 263 */         WanderingTraderEntity.method_18063(this.field_17762).startMovingTo(vec3d2.x, vec3d2.y, vec3d2.z, this.speed);
/*     */       } else {
/* 265 */         WanderingTraderEntity.method_18064(this.field_17762).startMovingTo(blockPos.getX(), blockPos.getY(), blockPos.getZ(), this.speed);
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   private boolean isTooFarFrom(BlockPos pos, double proximityDistance) {
/* 271 */     return !pos.isWithinDistance((Position)this.trader.getPos(), proximityDistance);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\WanderingTraderEntity$WanderToTargetGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
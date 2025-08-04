/*     */ package net.minecraft.world.border;
/*     */ 
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.function.BooleanBiFunction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class MovingArea
/*     */   implements WorldBorder.Area
/*     */ {
/*     */   private final double oldSize;
/*     */   private final double newSize;
/*     */   private final long timeEnd;
/*     */   private final long timeStart;
/*     */   private final double timeDuration;
/*     */   
/*     */   MovingArea(WorldBorder worldBorder, double oldSize, double newSize, long timeDuration) {
/* 373 */     this.oldSize = oldSize;
/* 374 */     this.newSize = newSize;
/* 375 */     this.timeDuration = timeDuration;
/* 376 */     this.timeStart = Util.getMeasuringTimeMs();
/* 377 */     this.timeEnd = this.timeStart + timeDuration;
/*     */   }
/*     */ 
/*     */   
/*     */   public double getBoundWest() {
/* 382 */     return MathHelper.clamp(this.field_12743.getCenterX() - getSize() / 2.0D, -this.field_12743.maxRadius, this.field_12743.maxRadius);
/*     */   }
/*     */ 
/*     */   
/*     */   public double getBoundNorth() {
/* 387 */     return MathHelper.clamp(this.field_12743.getCenterZ() - getSize() / 2.0D, -this.field_12743.maxRadius, this.field_12743.maxRadius);
/*     */   }
/*     */ 
/*     */   
/*     */   public double getBoundEast() {
/* 392 */     return MathHelper.clamp(this.field_12743.getCenterX() + getSize() / 2.0D, -this.field_12743.maxRadius, this.field_12743.maxRadius);
/*     */   }
/*     */ 
/*     */   
/*     */   public double getBoundSouth() {
/* 397 */     return MathHelper.clamp(this.field_12743.getCenterZ() + getSize() / 2.0D, -this.field_12743.maxRadius, this.field_12743.maxRadius);
/*     */   }
/*     */ 
/*     */   
/*     */   public double getSize() {
/* 402 */     double d = (Util.getMeasuringTimeMs() - this.timeStart) / this.timeDuration;
/* 403 */     return (d < 1.0D) ? MathHelper.lerp(d, this.oldSize, this.newSize) : this.newSize;
/*     */   }
/*     */ 
/*     */   
/*     */   public double getShrinkingSpeed() {
/* 408 */     return Math.abs(this.oldSize - this.newSize) / (this.timeEnd - this.timeStart);
/*     */   }
/*     */ 
/*     */   
/*     */   public long getSizeLerpTime() {
/* 413 */     return this.timeEnd - Util.getMeasuringTimeMs();
/*     */   }
/*     */ 
/*     */   
/*     */   public double getSizeLerpTarget() {
/* 418 */     return this.newSize;
/*     */   }
/*     */ 
/*     */   
/*     */   public WorldBorderStage getStage() {
/* 423 */     return (this.newSize < this.oldSize) ? WorldBorderStage.SHRINKING : WorldBorderStage.GROWING;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void onCenterChanged() {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void onMaxRadiusChanged() {}
/*     */ 
/*     */   
/*     */   public WorldBorder.Area getAreaInstance() {
/* 436 */     return (WorldBorder.Area)((getSizeLerpTime() <= 0L) ? new WorldBorder.StaticArea(this.field_12743, this.newSize) : this);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public VoxelShape asVoxelShape() {
/* 443 */     return VoxelShapes.combineAndSimplify(VoxelShapes.UNBOUNDED, VoxelShapes.cuboid(
/* 444 */           Math.floor(getBoundWest()), Double.NEGATIVE_INFINITY, Math.floor(getBoundNorth()), 
/*     */ 
/*     */           
/* 447 */           Math.ceil(getBoundEast()), Double.POSITIVE_INFINITY, Math.ceil(getBoundSouth())), BooleanBiFunction.ONLY_FIRST);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\border\WorldBorder$MovingArea.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
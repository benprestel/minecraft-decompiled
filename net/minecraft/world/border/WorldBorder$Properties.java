/*     */ package net.minecraft.world.border;
/*     */ 
/*     */ import com.mojang.serialization.DynamicLike;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Properties
/*     */ {
/*     */   private final double centerX;
/*     */   private final double centerZ;
/*     */   private final double damagePerBlock;
/*     */   private final double safeZone;
/*     */   private final int warningBlocks;
/*     */   private final int warningTime;
/*     */   private final double size;
/*     */   private final long sizeLerpTime;
/*     */   private final double sizeLerpTarget;
/*     */   
/*     */   Properties(double centerX, double centerZ, double damagePerBlock, double safeZone, int warningBlocks, int warningTime, double size, long sizeLerpTime, double sizeLerpTarget) {
/* 478 */     this.centerX = centerX;
/* 479 */     this.centerZ = centerZ;
/* 480 */     this.damagePerBlock = damagePerBlock;
/* 481 */     this.safeZone = safeZone;
/* 482 */     this.warningBlocks = warningBlocks;
/* 483 */     this.warningTime = warningTime;
/* 484 */     this.size = size;
/* 485 */     this.sizeLerpTime = sizeLerpTime;
/* 486 */     this.sizeLerpTarget = sizeLerpTarget;
/*     */   }
/*     */   
/*     */   Properties(WorldBorder worldBorder) {
/* 490 */     this.centerX = worldBorder.getCenterX();
/* 491 */     this.centerZ = worldBorder.getCenterZ();
/* 492 */     this.damagePerBlock = worldBorder.getDamagePerBlock();
/* 493 */     this.safeZone = worldBorder.getSafeZone();
/* 494 */     this.warningBlocks = worldBorder.getWarningBlocks();
/* 495 */     this.warningTime = worldBorder.getWarningTime();
/* 496 */     this.size = worldBorder.getSize();
/* 497 */     this.sizeLerpTime = worldBorder.getSizeLerpTime();
/* 498 */     this.sizeLerpTarget = worldBorder.getSizeLerpTarget();
/*     */   }
/*     */   
/*     */   public double getCenterX() {
/* 502 */     return this.centerX;
/*     */   }
/*     */   
/*     */   public double getCenterZ() {
/* 506 */     return this.centerZ;
/*     */   }
/*     */   
/*     */   public double getDamagePerBlock() {
/* 510 */     return this.damagePerBlock;
/*     */   }
/*     */   
/*     */   public double getSafeZone() {
/* 514 */     return this.safeZone;
/*     */   }
/*     */   
/*     */   public int getWarningBlocks() {
/* 518 */     return this.warningBlocks;
/*     */   }
/*     */   
/*     */   public int getWarningTime() {
/* 522 */     return this.warningTime;
/*     */   }
/*     */   
/*     */   public double getSize() {
/* 526 */     return this.size;
/*     */   }
/*     */   
/*     */   public long getSizeLerpTime() {
/* 530 */     return this.sizeLerpTime;
/*     */   }
/*     */   
/*     */   public double getSizeLerpTarget() {
/* 534 */     return this.sizeLerpTarget;
/*     */   }
/*     */   
/*     */   public static Properties fromDynamic(DynamicLike<?> dynamic, Properties properties) {
/* 538 */     double d = MathHelper.clamp(dynamic.get("BorderCenterX").asDouble(properties.centerX), -2.9999984E7D, 2.9999984E7D);
/* 539 */     double e = MathHelper.clamp(dynamic.get("BorderCenterZ").asDouble(properties.centerZ), -2.9999984E7D, 2.9999984E7D);
/* 540 */     double f = dynamic.get("BorderSize").asDouble(properties.size);
/* 541 */     long l = dynamic.get("BorderSizeLerpTime").asLong(properties.sizeLerpTime);
/* 542 */     double g = dynamic.get("BorderSizeLerpTarget").asDouble(properties.sizeLerpTarget);
/* 543 */     double h = dynamic.get("BorderSafeZone").asDouble(properties.safeZone);
/* 544 */     double i = dynamic.get("BorderDamagePerBlock").asDouble(properties.damagePerBlock);
/* 545 */     int j = dynamic.get("BorderWarningBlocks").asInt(properties.warningBlocks);
/* 546 */     int k = dynamic.get("BorderWarningTime").asInt(properties.warningTime);
/* 547 */     return new Properties(d, e, i, h, j, k, f, l, g);
/*     */   }
/*     */   
/*     */   public void writeNbt(NbtCompound nbt) {
/* 551 */     nbt.putDouble("BorderCenterX", this.centerX);
/* 552 */     nbt.putDouble("BorderCenterZ", this.centerZ);
/* 553 */     nbt.putDouble("BorderSize", this.size);
/* 554 */     nbt.putLong("BorderSizeLerpTime", this.sizeLerpTime);
/* 555 */     nbt.putDouble("BorderSafeZone", this.safeZone);
/* 556 */     nbt.putDouble("BorderDamagePerBlock", this.damagePerBlock);
/* 557 */     nbt.putDouble("BorderSizeLerpTarget", this.sizeLerpTarget);
/* 558 */     nbt.putDouble("BorderWarningBlocks", this.warningBlocks);
/* 559 */     nbt.putDouble("BorderWarningTime", this.warningTime);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\border\WorldBorder$Properties.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
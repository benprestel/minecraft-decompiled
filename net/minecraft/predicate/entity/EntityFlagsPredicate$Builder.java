/*     */ package net.minecraft.predicate.entity;
/*     */ 
/*     */ import java.util.Optional;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Builder
/*     */ {
/*     */   private Optional<Boolean> isOnGround = Optional.empty();
/*     */   private Optional<Boolean> isOnFire = Optional.empty();
/*     */   private Optional<Boolean> isSneaking = Optional.empty();
/*     */   private Optional<Boolean> isSprinting = Optional.empty();
/*     */   private Optional<Boolean> isSwimming = Optional.empty();
/*     */   private Optional<Boolean> isFlying = Optional.empty();
/*     */   private Optional<Boolean> isBaby = Optional.empty();
/*     */   
/*     */   public static Builder create() {
/*  66 */     return new Builder();
/*     */   }
/*     */   
/*     */   public Builder onGround(Boolean onGround) {
/*  70 */     this.isOnGround = Optional.of(onGround);
/*  71 */     return this;
/*     */   }
/*     */   
/*     */   public Builder onFire(Boolean onFire) {
/*  75 */     this.isOnFire = Optional.of(onFire);
/*  76 */     return this;
/*     */   }
/*     */   
/*     */   public Builder sneaking(Boolean sneaking) {
/*  80 */     this.isSneaking = Optional.of(sneaking);
/*  81 */     return this;
/*     */   }
/*     */   
/*     */   public Builder sprinting(Boolean sprinting) {
/*  85 */     this.isSprinting = Optional.of(sprinting);
/*  86 */     return this;
/*     */   }
/*     */   
/*     */   public Builder swimming(Boolean swimming) {
/*  90 */     this.isSwimming = Optional.of(swimming);
/*  91 */     return this;
/*     */   }
/*     */   
/*     */   public Builder flying(Boolean flying) {
/*  95 */     this.isFlying = Optional.of(flying);
/*  96 */     return this;
/*     */   }
/*     */   
/*     */   public Builder isBaby(Boolean isBaby) {
/* 100 */     this.isBaby = Optional.of(isBaby);
/* 101 */     return this;
/*     */   }
/*     */   
/*     */   public EntityFlagsPredicate build() {
/* 105 */     return new EntityFlagsPredicate(this.isOnGround, this.isOnFire, this.isSneaking, this.isSprinting, this.isSwimming, this.isFlying, this.isBaby);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\predicate\entity\EntityFlagsPredicate$Builder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
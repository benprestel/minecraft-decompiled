/*     */ package net.minecraft.entity.mob;
/*     */ 
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class CircleMovementGoal
/*     */   extends PhantomEntity.MovementGoal
/*     */ {
/*     */   private float angle;
/*     */   private float radius;
/*     */   private float yOffset;
/*     */   private float circlingDirection;
/*     */   
/*     */   CircleMovementGoal(PhantomEntity phantomEntity) {
/*     */     super(phantomEntity);
/*     */   }
/*     */   
/*     */   public boolean canStart() {
/* 242 */     return (this.field_7325.getTarget() == null || this.field_7325.movementType == PhantomEntity.PhantomMovementType.CIRCLE);
/*     */   }
/*     */ 
/*     */   
/*     */   public void start() {
/* 247 */     this.radius = 5.0F + PhantomEntity.method_36649(this.field_7325).nextFloat() * 10.0F;
/* 248 */     this.yOffset = -4.0F + PhantomEntity.method_36650(this.field_7325).nextFloat() * 9.0F;
/* 249 */     this.circlingDirection = PhantomEntity.method_36651(this.field_7325).nextBoolean() ? 1.0F : -1.0F;
/* 250 */     adjustDirection();
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 255 */     if (PhantomEntity.method_7090(this.field_7325).nextInt(getTickCount(350)) == 0) {
/* 256 */       this.yOffset = -4.0F + PhantomEntity.method_7086(this.field_7325).nextFloat() * 9.0F;
/*     */     }
/*     */     
/* 259 */     if (PhantomEntity.method_36652(this.field_7325).nextInt(getTickCount(250)) == 0) {
/* 260 */       this.radius++;
/* 261 */       if (this.radius > 15.0F) {
/* 262 */         this.radius = 5.0F;
/* 263 */         this.circlingDirection = -this.circlingDirection;
/*     */       } 
/*     */     } 
/*     */     
/* 267 */     if (PhantomEntity.method_7080(this.field_7325).nextInt(getTickCount(450)) == 0) {
/* 268 */       this.angle = PhantomEntity.method_7098(this.field_7325).nextFloat() * 2.0F * 3.1415927F;
/* 269 */       adjustDirection();
/*     */     } 
/*     */     
/* 272 */     if (isNearTarget()) {
/* 273 */       adjustDirection();
/*     */     }
/*     */     
/* 276 */     if (this.field_7325.targetPosition.y < this.field_7325.getY() && !this.field_7325.getWorld().isAir(this.field_7325.getBlockPos().down(1))) {
/* 277 */       this.yOffset = Math.max(1.0F, this.yOffset);
/* 278 */       adjustDirection();
/*     */     } 
/*     */     
/* 281 */     if (this.field_7325.targetPosition.y > this.field_7325.getY() && !this.field_7325.getWorld().isAir(this.field_7325.getBlockPos().up(1))) {
/* 282 */       this.yOffset = Math.min(-1.0F, this.yOffset);
/* 283 */       adjustDirection();
/*     */     } 
/*     */   }
/*     */   
/*     */   private void adjustDirection() {
/* 288 */     if (this.field_7325.circlingCenter == null) {
/* 289 */       this.field_7325.circlingCenter = this.field_7325.getBlockPos();
/*     */     }
/*     */     
/* 292 */     this.angle += this.circlingDirection * 15.0F * 0.017453292F;
/* 293 */     this.field_7325.targetPosition = Vec3d.of((Vec3i)this.field_7325.circlingCenter).add((this.radius * MathHelper.cos(this.angle)), (-4.0F + this.yOffset), (this.radius * MathHelper.sin(this.angle)));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\PhantomEntity$CircleMovementGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
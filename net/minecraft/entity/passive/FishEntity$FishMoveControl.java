/*     */ package net.minecraft.entity.passive;
/*     */ 
/*     */ import net.minecraft.entity.ai.control.MoveControl;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.registry.tag.FluidTags;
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
/*     */ class FishMoveControl
/*     */   extends MoveControl
/*     */ {
/*     */   private final FishEntity fish;
/*     */   
/*     */   FishMoveControl(FishEntity owner) {
/* 170 */     super((MobEntity)owner);
/* 171 */     this.fish = owner;
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 176 */     if (this.fish.isSubmergedIn(FluidTags.WATER)) {
/* 177 */       this.fish.setVelocity(this.fish.getVelocity().add(0.0D, 0.005D, 0.0D));
/*     */     }
/*     */     
/* 180 */     if (this.state != MoveControl.State.MOVE_TO || this.fish.getNavigation().isIdle()) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 197 */       this.fish.setMovementSpeed(0.0F);
/*     */       return;
/*     */     } 
/*     */     float f = (float)(this.speed * this.fish.getAttributeValue(EntityAttributes.MOVEMENT_SPEED));
/*     */     this.fish.setMovementSpeed(MathHelper.lerp(0.125F, this.fish.getMovementSpeed(), f));
/*     */     double d = this.targetX - this.fish.getX();
/*     */     double e = this.targetY - this.fish.getY();
/*     */     double g = this.targetZ - this.fish.getZ();
/*     */     if (e != 0.0D) {
/*     */       double h = Math.sqrt(d * d + e * e + g * g);
/*     */       this.fish.setVelocity(this.fish.getVelocity().add(0.0D, this.fish.getMovementSpeed() * e / h * 0.1D, 0.0D));
/*     */     } 
/*     */     if (d != 0.0D || g != 0.0D) {
/*     */       float i = (float)(MathHelper.atan2(g, d) * 57.2957763671875D) - 90.0F;
/*     */       this.fish.setYaw(wrapDegrees(this.fish.getYaw(), i, 90.0F));
/*     */       this.fish.bodyYaw = this.fish.getYaw();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\FishEntity$FishMoveControl.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
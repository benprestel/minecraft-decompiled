/*    */ package net.minecraft.entity.ai.control;
/*    */ 
/*    */ import net.minecraft.entity.attribute.EntityAttributes;
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ 
/*    */ public class FlightMoveControl extends MoveControl {
/*    */   private final int maxPitchChange;
/*    */   private final boolean noGravity;
/*    */   
/*    */   public FlightMoveControl(MobEntity entity, int maxPitchChange, boolean noGravity) {
/* 12 */     super(entity);
/* 13 */     this.maxPitchChange = maxPitchChange;
/* 14 */     this.noGravity = noGravity;
/*    */   }
/*    */ 
/*    */   
/*    */   public void tick() {
/* 19 */     if (this.state == MoveControl.State.MOVE_TO) {
/* 20 */       float i; this.state = MoveControl.State.WAIT;
/* 21 */       this.entity.setNoGravity(true);
/* 22 */       double d = this.targetX - this.entity.getX();
/* 23 */       double e = this.targetY - this.entity.getY();
/* 24 */       double f = this.targetZ - this.entity.getZ();
/* 25 */       double g = d * d + e * e + f * f;
/* 26 */       if (g < 2.500000277905201E-7D) {
/* 27 */         this.entity.setUpwardSpeed(0.0F);
/* 28 */         this.entity.setForwardSpeed(0.0F);
/*    */         
/*    */         return;
/*    */       } 
/* 32 */       float h = (float)(MathHelper.atan2(f, d) * 57.2957763671875D) - 90.0F;
/* 33 */       this.entity.setYaw(wrapDegrees(this.entity.getYaw(), h, 90.0F));
/*    */       
/* 35 */       if (this.entity.isOnGround()) {
/* 36 */         i = (float)(this.speed * this.entity.getAttributeValue(EntityAttributes.MOVEMENT_SPEED));
/*    */       } else {
/* 38 */         i = (float)(this.speed * this.entity.getAttributeValue(EntityAttributes.FLYING_SPEED));
/*    */       } 
/*    */       
/* 41 */       this.entity.setMovementSpeed(i);
/* 42 */       double j = Math.sqrt(d * d + f * f);
/* 43 */       if (Math.abs(e) > 9.999999747378752E-6D || Math.abs(j) > 9.999999747378752E-6D) {
/* 44 */         float k = (float)-(MathHelper.atan2(e, j) * 57.2957763671875D);
/* 45 */         this.entity.setPitch(wrapDegrees(this.entity.getPitch(), k, this.maxPitchChange));
/* 46 */         this.entity.setUpwardSpeed((e > 0.0D) ? i : -i);
/*    */       } 
/*    */     } else {
/* 49 */       if (!this.noGravity) {
/* 50 */         this.entity.setNoGravity(false);
/*    */       }
/*    */       
/* 53 */       this.entity.setUpwardSpeed(0.0F);
/* 54 */       this.entity.setForwardSpeed(0.0F);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\control\FlightMoveControl.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
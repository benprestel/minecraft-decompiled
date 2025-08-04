/*    */ package net.minecraft.entity.ai.goal;
/*    */ 
/*    */ import net.minecraft.entity.passive.DolphinEntity;
/*    */ import net.minecraft.fluid.FluidState;
/*    */ import net.minecraft.registry.tag.FluidTags;
/*    */ import net.minecraft.sound.SoundEvents;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ 
/*    */ public class DolphinJumpGoal extends DiveJumpingGoal {
/*    */   private static final int[] OFFSET_MULTIPLIERS = new int[] { 0, 1, 4, 5, 6, 7 };
/*    */   private final DolphinEntity dolphin;
/*    */   private final int chance;
/*    */   private boolean inWater;
/*    */   
/*    */   public DolphinJumpGoal(DolphinEntity dolphin, int chance) {
/* 19 */     this.dolphin = dolphin;
/* 20 */     this.chance = toGoalTicks(chance);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canStart() {
/* 25 */     if (this.dolphin.getRandom().nextInt(this.chance) != 0) {
/* 26 */       return false;
/*    */     }
/* 28 */     Direction direction = this.dolphin.getMovementDirection();
/* 29 */     int i = direction.getOffsetX();
/* 30 */     int j = direction.getOffsetZ();
/* 31 */     BlockPos blockPos = this.dolphin.getBlockPos();
/*    */     
/* 33 */     for (int k : OFFSET_MULTIPLIERS) {
/* 34 */       if (!isWater(blockPos, i, j, k) || !isAirAbove(blockPos, i, j, k)) {
/* 35 */         return false;
/*    */       }
/*    */     } 
/*    */     
/* 39 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   private boolean isWater(BlockPos pos, int offsetX, int offsetZ, int multiplier) {
/* 44 */     BlockPos blockPos = pos.add(offsetX * multiplier, 0, offsetZ * multiplier);
/* 45 */     return (this.dolphin.getWorld().getFluidState(blockPos).isIn(FluidTags.WATER) && !this.dolphin.getWorld().getBlockState(blockPos).blocksMovement());
/*    */   }
/*    */   
/*    */   private boolean isAirAbove(BlockPos pos, int offsetX, int offsetZ, int multiplier) {
/* 49 */     return (this.dolphin.getWorld().getBlockState(pos.add(offsetX * multiplier, 1, offsetZ * multiplier)).isAir() && this.dolphin
/* 50 */       .getWorld().getBlockState(pos.add(offsetX * multiplier, 2, offsetZ * multiplier)).isAir());
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean shouldContinue() {
/* 55 */     double d = (this.dolphin.getVelocity()).y;
/* 56 */     return ((d * d >= 0.029999999329447746D || this.dolphin.getPitch() == 0.0F || Math.abs(this.dolphin.getPitch()) >= 10.0F || !this.dolphin.isTouchingWater()) && !this.dolphin.isOnGround());
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean canStop() {
/* 62 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public void start() {
/* 67 */     Direction direction = this.dolphin.getMovementDirection();
/* 68 */     this.dolphin.setVelocity(this.dolphin.getVelocity().add(direction.getOffsetX() * 0.6D, 0.7D, direction.getOffsetZ() * 0.6D));
/* 69 */     this.dolphin.getNavigation().stop();
/*    */   }
/*    */ 
/*    */   
/*    */   public void stop() {
/* 74 */     this.dolphin.setPitch(0.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   public void tick() {
/* 79 */     boolean bl = this.inWater;
/* 80 */     if (!bl) {
/* 81 */       FluidState fluidState = this.dolphin.getWorld().getFluidState(this.dolphin.getBlockPos());
/* 82 */       this.inWater = fluidState.isIn(FluidTags.WATER);
/*    */     } 
/*    */     
/* 85 */     if (this.inWater && !bl) {
/* 86 */       this.dolphin.playSound(SoundEvents.ENTITY_DOLPHIN_JUMP, 1.0F, 1.0F);
/*    */     }
/*    */     
/* 89 */     Vec3d vec3d = this.dolphin.getVelocity();
/* 90 */     if (vec3d.y * vec3d.y < 0.029999999329447746D && this.dolphin.getPitch() != 0.0F) {
/* 91 */       this.dolphin.setPitch(MathHelper.lerpAngleDegrees(0.2F, this.dolphin.getPitch(), 0.0F));
/* 92 */     } else if (vec3d.length() > 9.999999747378752E-6D) {
/* 93 */       double d = vec3d.horizontalLength();
/* 94 */       double e = Math.atan2(-vec3d.y, d) * 57.2957763671875D;
/* 95 */       this.dolphin.setPitch((float)e);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\DolphinJumpGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
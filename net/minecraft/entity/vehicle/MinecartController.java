/*    */ package net.minecraft.entity.vehicle;
/*    */ 
/*    */ import net.minecraft.block.enums.RailShape;
/*    */ import net.minecraft.entity.PositionInterpolator;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public abstract class MinecartController {
/*    */   protected final AbstractMinecartEntity minecart;
/*    */   
/*    */   protected MinecartController(AbstractMinecartEntity minecart) {
/* 15 */     this.minecart = minecart;
/*    */   }
/*    */   
/*    */   public PositionInterpolator getInterpolator() {
/* 19 */     return null;
/*    */   }
/*    */   
/*    */   public void setLerpTargetVelocity(double x, double y, double z) {
/* 23 */     setVelocity(x, y, z);
/*    */   }
/*    */   
/*    */   public abstract void tick();
/*    */   
/*    */   public World getWorld() {
/* 29 */     return this.minecart.getWorld();
/*    */   }
/*    */   
/*    */   public abstract void moveOnRail(ServerWorld paramServerWorld);
/*    */   
/*    */   public abstract double moveAlongTrack(BlockPos paramBlockPos, RailShape paramRailShape, double paramDouble);
/*    */   
/*    */   public abstract boolean handleCollision();
/*    */   
/*    */   public Vec3d getVelocity() {
/* 39 */     return this.minecart.getVelocity();
/*    */   }
/*    */   
/*    */   public void setVelocity(Vec3d velocity) {
/* 43 */     this.minecart.setVelocity(velocity);
/*    */   }
/*    */   
/*    */   public void setVelocity(double x, double y, double z) {
/* 47 */     this.minecart.setVelocity(x, y, z);
/*    */   }
/*    */   
/*    */   public Vec3d getPos() {
/* 51 */     return this.minecart.getPos();
/*    */   }
/*    */   
/*    */   public double getX() {
/* 55 */     return this.minecart.getX();
/*    */   }
/*    */   
/*    */   public double getY() {
/* 59 */     return this.minecart.getY();
/*    */   }
/*    */   
/*    */   public double getZ() {
/* 63 */     return this.minecart.getZ();
/*    */   }
/*    */   
/*    */   public void setPos(Vec3d pos) {
/* 67 */     this.minecart.setPosition(pos);
/*    */   }
/*    */   
/*    */   public void setPos(double x, double y, double z) {
/* 71 */     this.minecart.setPosition(x, y, z);
/*    */   }
/*    */   
/*    */   public float getPitch() {
/* 75 */     return this.minecart.getPitch();
/*    */   }
/*    */   
/*    */   public void setPitch(float pitch) {
/* 79 */     this.minecart.setPitch(pitch);
/*    */   }
/*    */   
/*    */   public float getYaw() {
/* 83 */     return this.minecart.getYaw();
/*    */   }
/*    */   
/*    */   public void setYaw(float yaw) {
/* 87 */     this.minecart.setYaw(yaw);
/*    */   }
/*    */   
/*    */   public Direction getHorizontalFacing() {
/* 91 */     return this.minecart.getHorizontalFacing();
/*    */   }
/*    */   
/*    */   public Vec3d limitSpeed(Vec3d velocity) {
/* 95 */     return velocity;
/*    */   }
/*    */   
/*    */   public abstract double getMaxSpeed(ServerWorld paramServerWorld);
/*    */   
/*    */   public abstract double getSpeedRetention();
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\vehicle\MinecartController.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
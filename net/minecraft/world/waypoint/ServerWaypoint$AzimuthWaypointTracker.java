/*    */ package net.minecraft.world.waypoint;
/*    */ 
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.s2c.play.WaypointS2CPacket;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class AzimuthWaypointTracker
/*    */   implements ServerWaypoint.WaypointTracker
/*    */ {
/*    */   private final LivingEntity source;
/*    */   private final Waypoint.Config config;
/*    */   private final ServerPlayerEntity receiver;
/*    */   private float azimuth;
/*    */   
/*    */   public AzimuthWaypointTracker(LivingEntity source, Waypoint.Config config, ServerPlayerEntity receiver) {
/* 48 */     this.source = source;
/* 49 */     this.config = config;
/* 50 */     this.receiver = receiver;
/* 51 */     Vec3d vec3d = receiver.getPos().subtract(source.getPos()).rotateYClockwise();
/* 52 */     this.azimuth = (float)MathHelper.atan2(vec3d.getZ(), vec3d.getX());
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isInvalid() {
/* 57 */     return (ServerWaypoint.cannotReceive(this.source, this.receiver) || ServerWaypoint.canReceive(this.source.getChunkPos(), this.receiver) || !ServerWaypoint.shouldUseAzimuth(this.source, this.receiver));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void track() {
/* 64 */     this.receiver.networkHandler.sendPacket((Packet)WaypointS2CPacket.trackAzimuth(this.source.getUuid(), this.config, this.azimuth));
/*    */   }
/*    */ 
/*    */   
/*    */   public void untrack() {
/* 69 */     this.receiver.networkHandler.sendPacket((Packet)WaypointS2CPacket.untrack(this.source.getUuid()));
/*    */   }
/*    */ 
/*    */   
/*    */   public void update() {
/* 74 */     Vec3d vec3d = this.receiver.getPos().subtract(this.source.getPos()).rotateYClockwise();
/* 75 */     float f = (float)MathHelper.atan2(vec3d.getZ(), vec3d.getX());
/* 76 */     if (MathHelper.abs(f - this.azimuth) > 0.008726646F) {
/* 77 */       this.receiver.networkHandler.sendPacket((Packet)WaypointS2CPacket.updateAzimuth(this.source.getUuid(), this.config, f));
/* 78 */       this.azimuth = f;
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\waypoint\ServerWaypoint$AzimuthWaypointTracker.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */
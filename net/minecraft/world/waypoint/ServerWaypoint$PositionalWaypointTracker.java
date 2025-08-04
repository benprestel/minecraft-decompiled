/*     */ package net.minecraft.world.waypoint;
/*     */ 
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.s2c.play.WaypointS2CPacket;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.util.math.BlockPos;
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
/*     */ public class PositionalWaypointTracker
/*     */   implements ServerWaypoint.ManhattanDistanceValidatedTracker
/*     */ {
/*     */   private final LivingEntity source;
/*     */   private final Waypoint.Config config;
/*     */   private final ServerPlayerEntity receiver;
/*     */   private BlockPos pos;
/*     */   
/*     */   public PositionalWaypointTracker(LivingEntity source, Waypoint.Config config, ServerPlayerEntity receiver) {
/* 153 */     this.source = source;
/* 154 */     this.receiver = receiver;
/* 155 */     this.config = config;
/* 156 */     this.pos = source.getBlockPos();
/*     */   }
/*     */ 
/*     */   
/*     */   public void track() {
/* 161 */     this.receiver.networkHandler.sendPacket((Packet)WaypointS2CPacket.trackPos(this.source.getUuid(), this.config, (Vec3i)this.pos));
/*     */   }
/*     */ 
/*     */   
/*     */   public void untrack() {
/* 166 */     this.receiver.networkHandler.sendPacket((Packet)WaypointS2CPacket.untrack(this.source.getUuid()));
/*     */   }
/*     */ 
/*     */   
/*     */   public void update() {
/* 171 */     BlockPos blockPos = this.source.getBlockPos();
/* 172 */     if (blockPos.getManhattanDistance((Vec3i)this.pos) > 0) {
/* 173 */       this.receiver.networkHandler.sendPacket((Packet)WaypointS2CPacket.updatePos(this.source.getUuid(), this.config, (Vec3i)blockPos));
/* 174 */       this.pos = blockPos;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public int getDistanceToOriginalPos() {
/* 180 */     return this.pos.getManhattanDistance((Vec3i)this.source.getBlockPos());
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isInvalid() {
/* 185 */     return (super.isInvalid() || ServerWaypoint.cannotReceive(this.source, this.receiver));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\waypoint\ServerWaypoint$PositionalWaypointTracker.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */